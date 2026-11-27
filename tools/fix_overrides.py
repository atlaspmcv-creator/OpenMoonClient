#!/usr/bin/env python3
"""Make method renames override-consistent across the original class hierarchy.

- If a subclass method is renamed and an ancestor declares the same original
  signature, the ancestor gets the same name when the mapped MCP class proves
  that name exists.
- If the ancestor has a different mapped name, the ancestor declaration wins
  (or the child name is used when only the child's MCP class proves it).
- If neither side can be proven, the child rename is dropped rather than
  producing an inconsistent override.

Reads/writes `members-merged.txt`. Keeps a backup and writes notes/override-fixes.md.
"""
import json, pathlib, collections, shutil, sys

base = pathlib.Path(__file__).resolve().parents[1]
members_path = pathlib.Path(sys.argv[1]) if len(sys.argv) > 1 else base / "members-merged.txt"
out_path = pathlib.Path(sys.argv[2]) if len(sys.argv) > 2 else members_path
backup_path = base / ("members-merged-pre-fix.txt" if out_path.name == "members-merged.txt" else "members-expanded-pre-fix.txt")
report_path = base / "notes" / ("override-fixes.md" if out_path.name == "members-merged.txt" else "override-fixes-expanded.md")

feat = {}
for line in (base / "features" / "moon.jsonl").read_text(encoding="utf-8").splitlines():
    if line.strip():
        r = json.loads(line)
        feat[r["class"]] = r

mcp = {}
for line in (base / "features" / "mcp.jsonl").read_text(encoding="utf-8").splitlines():
    if line.strip():
        r = json.loads(line)
        mcp[r["class"]] = r

class_map = json.loads((base / "mapping-merged.json").read_text(encoding="utf-8"))

mcp_methods = collections.defaultdict(set)
for c, r in mcp.items():
    for m in r.get("methods") or []:
        mcp_methods[c].add(m.split("(", 1)[0])

fields = {}
methods = {}
for line in members_path.read_text(encoding="utf-8").splitlines():
    line = line.strip()
    if not line or line.startswith("#"):
        continue
    p = line.split()
    if p[0] == "F" and len(p) == 4:
        fields[(p[1], p[2])] = p[3]
    elif p[0] == "M" and len(p) == 5:
        methods[(p[1], p[2] + p[3])] = p[4]

def ancestors(owner):
    out, seen, q = [], set(), [owner]
    while q:
        cur = q.pop(0)
        r = feat.get(cur)
        if not r:
            continue
        for x in [r.get("super")] + list(r.get("interfaces") or []):
            if x and x in feat and x not in seen:
                seen.add(x)
                out.append(x)
                q.append(x)
    return out

def mcp_target(owner):
    t = class_map.get(owner)
    return t if t in mcp else None

def has_mcp_method(owner, name):
    t = mcp_target(owner)
    if not t:
        return False
    if name in mcp_methods[t]:
        return True
    # MCP ancestor methods count as valid declarations too
    r = mcp.get(t)
    seen, q = set(), [r.get("super")] if r else []
    while q:
        cur = q.pop(0)
        if not cur or cur in seen:
            continue
        seen.add(cur)
        rr = mcp.get(cur)
        if not rr:
            continue
        if name in mcp_methods.get(cur, ()):
            return True
        q.append(rr.get("super"))
    return False

propagated = 0
replaced = 0
dropped = 0
changes = []
changed = True
rounds = 0
while changed and rounds < 20:
    rounds += 1
    changed = False
    for (owner, sig), new in list(methods.items()):
        if sig.startswith("<"):
            continue
        for anc in ancestors(owner):
            if sig not in (feat.get(anc, {}).get("methods") or []):
                continue
            akey = (anc, sig)
            if akey in methods:
                anc_new = methods[akey]
                if anc_new == new:
                    continue
                valid_child = has_mcp_method(owner, new)
                valid_anc = has_mcp_method(anc, anc_new)
                if valid_child and not valid_anc:
                    methods[akey] = new
                    changes.append(f"{anc}.{sig}: {anc_new} -> {new} (child evidence)")
                    changed = True
                else:
                    methods[(owner, sig)] = anc_new
                    changes.append(f"{owner}.{sig}: {new} -> {anc_new} (ancestor declaration)")
                    changed = True
                break
            else:
                if has_mcp_method(anc, new):
                    methods[akey] = new
                    propagated += 1
                    changes.append(f"{anc}.{sig}: (none) -> {new} (propagated override)")
                    changed = True
                else:
                    del methods[(owner, sig)]
                    dropped += 1
                    changes.append(f"{owner}.{sig}: {new} -> (dropped; ancestor {anc} has same signature and no proof)")
                    changed = True
                break

shutil.copyfile(members_path, backup_path)

lines = ["# Moon Client member mapping (fields, methods)"]
for (owner, old), new in sorted(fields.items()):
    lines.append(f"F {owner} {old} {new}")
for (owner, sig), new in sorted(methods.items()):
    name, desc = sig.split("(", 1)
    lines.append(f"M {owner} {name} ({desc} {new}")

out_path.write_text("\n".join(lines) + "\n", encoding="utf-8")

report = [
    "# Override-consistency fixes",
    "",
    f"fields: {len(fields)}  methods: {len(methods)}",
    f"propagated: {propagated}  dropped: {dropped}  changed: {len(changes)}",
    "",
]
report += changes[:500]
report_path.write_text("\n".join(report), encoding="utf-8")
print(f"fields={len(fields)} methods={len(methods)} propagated={propagated} dropped={dropped} changed={len(changes)}")
