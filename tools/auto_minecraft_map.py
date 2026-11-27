#!/usr/bin/env python3
"""Conservative string/structure matcher for Moon -> Minecraft MCP class names.

Writes moon-deobf/maps/minecraft-auto.json and a review file. This is a
supplement/fallback for the dedicated Minecraft matching agent.
"""
import json, math, collections, pathlib

base = pathlib.Path(__file__).resolve().parents[1]

def load(path):
    d = {}
    with open(path, encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if line:
                r = json.loads(line)
                d[r["class"]] = r
    return d

moon = load(base / "features" / "moon.jsonl")
mcp = load(base / "features" / "mcp.jsonl")
current = json.loads((base / "mapping-merged.json").read_text(encoding="utf-8"))

# Build IDF over MCP class strings.
df = collections.Counter()
inv = collections.defaultdict(list)
for c in mcp.values():
    for s in set(c["strings"]):
        df[s] += 1
        inv[s].append(c["class"])
N = len(mcp)
idf = {s: math.log((N + 1) / (v + 1)) for s, v in df.items()}
used = set(current.values())

results = {}
evidence = {}
rejected = []

for name, mc in moon.items():
    if name in current:
        continue
    strs = set(mc.get("strings") or [])
    if len(strs) < 3:
        continue
    score = collections.defaultdict(float)
    common = collections.Counter()
    for s in strs:
        if df.get(s, 0) > 200:  # too common to identify a class
            continue
        w = idf.get(s, 0.0)
        if w <= 0:
            continue
        for target in inv.get(s, ()):
            score[target] += w
            common[target] += 1
    if not score:
        continue
    ranked = sorted(score.items(), key=lambda kv: (-kv[1], -common[kv[0]]))
    best, best_score = ranked[0]
    best_common = common[best]
    second = ranked[1][1] if len(ranked) > 1 else 0.0
    separation = best_score - second

    high = (best_score >= 150 and best_common >= 10)
    medium = (best_score >= 60 and best_common >= 5 and separation >= 0.25 * best_score)
    if not (high or medium):
        continue

    # Superclass consistency when both sides are mapped.
    ms = mc.get("super")
    expected_super = current.get(ms) if ms else None
    actual_super = mcp[best].get("super")
    if expected_super and actual_super != expected_super:
        rejected.append((name, best, "super", expected_super, actual_super, best_score))
        continue

    # Interface consistency for mapped Minecraft interfaces.
    mi = set(mc.get("interfaces") or [])
    expected_ifaces = {current.get(x, x) for x in mi}
    expected_ifaces = {x for x in expected_ifaces if x in mcp}
    actual_ifaces = set(mcp[best].get("interfaces") or [])
    if expected_ifaces and not expected_ifaces.issubset(actual_ifaces):
        rejected.append((name, best, "interfaces", sorted(expected_ifaces), sorted(actual_ifaces), best_score))
        continue

    if best in used and best != current.get(name):
        rejected.append((name, best, "duplicate-target", None, None, best_score))
        continue

    results[name] = best
    used.add(best)
    evidence[name] = {
        "target": best,
        "score": round(best_score, 2),
        "common_strings": best_common,
        "runner_up": ranked[1][0] if len(ranked) > 1 else None,
        "runner_up_score": round(second, 2),
        "sample_strings": sorted(strs & set(mcp[best]["strings"]))[:8],
    }

(base / "maps" / "minecraft-auto.json").write_text(
    json.dumps(results, indent=2, sort_keys=True), encoding="utf-8")
(base / "maps" / "minecraft-auto-evidence.json").write_text(
    json.dumps(evidence, indent=2, sort_keys=True), encoding="utf-8")

print(f"auto mappings: {len(results)}  rejected: {len(rejected)}")
for name in sorted(results)[:40]:
    e = evidence[name]
    print(f"  {name} -> {e['target']}  score={e['score']} common={e['common_strings']}")
print("rejections (first 20):")
for r in rejected[:20]:
    print("  ", r)
