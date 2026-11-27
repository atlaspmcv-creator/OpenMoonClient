#!/usr/bin/env python3
"""Expand inherited member mappings down the hierarchy.

- Custom client classes: expand through superclasses and interfaces.
- Minecraft classes: expand through superclasses only, and only when the target
  MCP class (or an MCP superclass) actually has the new method/field name.
"""
import json, pathlib, collections

base = pathlib.Path(__file__).resolve().parents[1]
members_path = base / "members-merged.txt"
out_path = base / "members-expanded.txt"

class_map = json.loads((base / "mapping-merged.json").read_text(encoding="utf-8"))

feat = {}
children = collections.defaultdict(set)       # all edges (custom expansion)
super_children = collections.defaultdict(set)  # superclass edges (MC expansion)
parents = collections.defaultdict(set)
for line in (base / "features" / "moon.jsonl").read_text(encoding="utf-8").splitlines():
    if not line.strip():
        continue
    r = json.loads(line)
    feat[r["class"]] = r
    sup = r.get("super")
    if sup:
        super_children[sup].add(r["class"])
        parents[r["class"]].add(sup)
    for parent in list(r.get("interfaces") or []):
        children[parent].add(r["class"])
        parents[r["class"]].add(parent)
    if sup:
        children[sup].add(r["class"])

mcp = {}
for line in (base / "features" / "mcp.jsonl").read_text(encoding="utf-8").splitlines():
    if not line.strip():
        continue
    r = json.loads(line)
    mcp[r["class"]] = r
mcp_fields = collections.defaultdict(set)
mcp_methods = collections.defaultdict(set)
for c, r in mcp.items():
    for f in r.get("fields") or []:
        mcp_fields[c].add(f.split(":", 1)[0])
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

def is_mc(owner):
    return class_map.get(owner, "").startswith("net/minecraft/")

def mcp_target(owner):
    return class_map.get(owner)

def mcp_has_field(owner, name):
    cur = mcp_target(owner)
    seen = set()
    while cur and cur in mcp and cur not in seen:
        seen.add(cur)
        if name in mcp_fields[cur]:
            return True
        cur = mcp[cur].get("super")
    return False

def mcp_has_method(owner, name):
    cur = mcp_target(owner)
    seen = set()
    while cur and cur in mcp and cur not in seen:
        seen.add(cur)
        if name in mcp_methods[cur]:
            return True
        cur = mcp[cur].get("super")
    return False

def ancestors(owner):
    out, seen, q = [], set(), [owner]
    while q:
        cur = q.pop(0)
        for p in parents.get(cur, ()):
            if p not in seen:
                seen.add(p)
                out.append(p)
                q.append(p)
    return out

def descendants(owner, table):
    out, seen, q = [], {owner}, [owner]
    while q:
        cur = q.pop(0)
        for c in table.get(cur, ()):
            if c not in seen:
                seen.add(c)
                out.append(c)
                q.append(c)
    return out

added_f = added_m = 0
claimed_fields = collections.defaultdict(set)
for (owner, old), new in fields.items():
    claimed_fields[owner].add(new)

for (owner, fname), new in list(fields.items()):
    table = super_children if is_mc(owner) else children
    for d in descendants(owner, table):
        declared = {x.split(":", 1)[0] for x in (feat.get(d, {}).get("fields") or [])}
        if fname in declared:
            continue
        if new in claimed_fields[d]:
            continue
        if is_mc(owner) and not mcp_has_field(d, new):
            continue
        key = (d, fname)
        if key not in fields:
            fields[key] = new
            claimed_fields[d].add(new)
            added_f += 1

for (owner, sig), new in list(methods.items()):
    table = super_children if is_mc(owner) else children
    for d in descendants(owner, table):
        if sig in (feat.get(d, {}).get("methods") or []):
            continue
        conflict = False
        for a in ancestors(d):
            if sig in (feat.get(a, {}).get("methods") or []):
                an = methods.get((a, sig))
                if an is not None and an != new:
                    conflict = True
                    break
        if conflict:
            continue
        if is_mc(owner) and not mcp_has_method(d, new):
            continue
        key = (d, sig)
        if key not in methods:
            methods[key] = new
            added_m += 1

lines = ["# Moon Client member mapping (hierarchy expansion)"]
for (owner, old), new in sorted(fields.items()):
    lines.append(f"F {owner} {old} {new}")
for (owner, sig), new in sorted(methods.items()):
    name, desc = sig.split("(", 1)
    lines.append(f"M {owner} {name} ({desc} {new}")
out_path.write_text("\n".join(lines) + "\n", encoding="utf-8")
print(f"expanded fields={len(fields)} (+{added_f}) methods={len(methods)} (+{added_m})")
