#!/usr/bin/env python3
"""Validate member names against the mapped MCP classes.

For each member rename whose owner maps to a net/minecraft class, the new
field/method name must exist in that MCP class (or one of its ancestors).
"""
import json, pathlib, collections, sys

base = pathlib.Path(__file__).resolve().parents[1]
member_file = pathlib.Path(sys.argv[1]) if len(sys.argv) > 1 else base / "members-merged.txt"
class_map = json.loads((base / "mapping-merged.json").read_text(encoding="utf-8"))

feat = {}
for line in (base / "features" / "mcp.jsonl").read_text(encoding="utf-8").splitlines():
    if line.strip():
        r = json.loads(line)
        feat[r["class"]] = r

fields = collections.defaultdict(set)
methods = collections.defaultdict(set)
for c, r in feat.items():
    for f in r.get("fields") or []:
        fields[c].add(f.split(":", 1)[0])
    for m in r.get("methods") or []:
        methods[c].add(m.split("(", 1)[0])

def ancestors(name):
    out, seen = [], set()
    while name and name in feat and name not in seen:
        seen.add(name)
        r = feat[name]
        for x in [r.get("super")] + list(r.get("interfaces") or []):
            if x and x in feat and x not in seen:
                out.append(x)
        name = r.get("super")
    return out

def has_field(c, name):
    return name in fields[c] or any(name in fields[a] for a in ancestors(c))

def has_method(c, name):
    return name in methods[c] or any(name in methods[a] for a in ancestors(c))

bad = []
for line in member_file.read_text(encoding="utf-8").splitlines():
    line = line.strip()
    if not line or line.startswith("#"):
        continue
    p = line.split()
    if p[0] == "F" and len(p) == 4:
        owner, new = p[1], p[3]
        target = class_map.get(owner)
        if target and target.startswith("net/minecraft/") and target in feat:
            if not has_field(target, new):
                bad.append(("field", owner, target, new))
    elif p[0] == "M" and len(p) == 5:
        owner, new = p[1], p[4]
        target = class_map.get(owner)
        if target and target.startswith("net/minecraft/") and target in feat:
            if not has_method(target, new):
                bad.append(("method", owner, target, new))

print(f"invalid member names: {len(bad)}")
for b in bad[:50]:
    print(" ", b)
