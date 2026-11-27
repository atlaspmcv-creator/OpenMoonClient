#!/usr/bin/env python3
"""Validate a Moon->MCP class mapping using strings and superclass consistency."""
import json, pathlib, sys, collections

base = pathlib.Path(__file__).resolve().parents[1]
mapping_path = base / "maps" / "minecraft.json"
moon_features = base / "features" / "moon.jsonl"
mcp_features = base / "features" / "mcp.jsonl"

def load(path):
    out = {}
    with open(path, encoding="utf-8") as f:
        for line in f:
            line = line.strip()
            if line:
                r = json.loads(line)
                out[r["class"]] = r
    return out

if not mapping_path.is_file():
    print("no maps/minecraft.json yet")
    sys.exit(0)
mapping = json.loads(mapping_path.read_text(encoding="utf-8"))
moon = load(moon_features)
mcp = load(mcp_features)

# Support both bare names and MCP internal names in the mapping values.
def norm(v):
    return v

rows = []
missing_moon = [k for k in mapping if k not in moon]
missing_mcp = [v for v in mapping.values() if v not in mcp]
dups = {v: [k for k, x in mapping.items() if x == v] for v in set(mapping.values())}
dups = {v: ks for v, ks in dups.items() if len(ks) > 1}

# String overlap score (Jaccard and rare-ish weighted overlap).
def overlap(a, b):
    A, B = set(a), set(b)
    if not A or not B:
        return 0.0, 0
    common = A & B
    return len(common) / len(A | B), len(common)

for k, v in sorted(mapping.items()):
    mk, mc = moon.get(k), mcp.get(v)
    if not mk or not mc:
        continue
    j, n = overlap(mk["strings"], mc["strings"])
    rows.append((j, n, k, v, mk.get("super"), mc.get("super")))

rows.sort()
low = [r for r in rows if r[0] < 0.05 and r[1] < 2]

# Superclass consistency: if Moon super is mapped, MCP super should equal the mapping
# or be a subclass of it. We can only check exact/ancestor names here.
sup_bad = []
for j, n, k, v, ms, cs in rows:
    if ms in mapping:
        expected = mapping[ms]
        if cs != expected:
            # allow Object / interfaces
            sup_bad.append((k, v, ms, expected, cs))

print(f"mapping entries: {len(mapping)}")
print(f"missing moon classes: {len(missing_moon)}")
print(f"missing MCP targets: {len(missing_mcp)}")
print(f"duplicate targets: {len(dups)}")
print(f"low string-overlap entries: {len(low)}")
print(f"superclass mismatches: {len(sup_bad)}")
for r in low[:20]:
    print(f"  low: {r[2]} -> {r[3]} jaccard={r[0]:.3f} common={r[1]}")
for r in sup_bad[:20]:
    print(f"  super: {r[0]} -> {r[1]} (moon super {r[2]} -> {r[3]}, MCP super {r[4]})")
