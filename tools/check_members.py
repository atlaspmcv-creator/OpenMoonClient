#!/usr/bin/env python3
"""Sanity-check members-merged.txt against the original class features.

Flags:
- Java keyword names
- duplicate field names per class
- duplicate method name+descriptor
- renaming an override differently from its superclass/interface declaration
"""
import json, pathlib, collections, re, sys

base = pathlib.Path(__file__).resolve().parents[1]
member_file = pathlib.Path(sys.argv[1]) if len(sys.argv) > 1 else base / "members-merged.txt"
feat = {}
for line in (base / "features" / "moon.jsonl").read_text(encoding="utf-8").splitlines():
    if line.strip():
        r = json.loads(line)
        feat[r["class"]] = r

fields = {}
methods = {}
for line in member_file.read_text(encoding="utf-8").splitlines():
    line = line.strip()
    if not line or line.startswith("#"):
        continue
    p = line.split()
    if p[0] == "F" and len(p) == 4:
        fields[(p[1], p[2])] = p[3]
    elif p[0] == "M" and len(p) == 5:
        methods[(p[1], p[2] + p[3])] = p[4]

kw = {"abstract","assert","boolean","break","byte","case","catch","char","class","const",
      "continue","default","do","double","else","enum","extends","final","finally","float",
      "for","goto","if","implements","import","instanceof","int","interface","long","native",
      "new","package","private","protected","public","return","short","static","strictfp",
      "super","switch","synchronized","this","throw","throws","transient","try","void",
      "volatile","while","true","false","null","var","record","sealed","permits","yield"}

problems = []
for (owner, old), new in fields.items():
    if new in kw:
        problems.append(("keyword field", owner, old, new))
for (owner, sig), new in methods.items():
    if new in kw:
        problems.append(("keyword method", owner, sig, new))

by_owner_field = collections.defaultdict(list)
for (owner, old), new in fields.items():
    by_owner_field[owner].append((old, new))
for owner, xs in by_owner_field.items():
    names = [n for _, n in xs]
    for n, c in collections.Counter(names).items():
        if c > 1:
            problems.append(("duplicate field name", owner, n, c))

by_owner_method = collections.defaultdict(list)
for (owner, sig), new in methods.items():
    by_owner_method[owner].append((sig, new))
for owner, xs in by_owner_method.items():
    seen = {}
    for sig, new in xs:
        if sig in seen:
            problems.append(("duplicate method signature", owner, sig))
        seen[sig] = new

# Override consistency using original descriptors and original hierarchy.
def ancestors(owner):
    out = []
    seen = set()
    while owner and owner in feat and owner not in seen:
        seen.add(owner)
        r = feat[owner]
        for x in [r.get("super")] + list(r.get("interfaces") or []):
            if x and x in feat and x not in seen:
                out.append(x)
                # breadth-first-ish; include full super chain too
        owner = r.get("super")
    return out

conflicts = []
for (owner, sig), new in methods.items():
    if sig.startswith("<"):
        continue
    for parent in ancestors(owner):
        key = (parent, sig)
        if key in methods and methods[key] != new:
            conflicts.append((owner, sig, new, parent, methods[key]))
        elif key not in methods:
            # parent declares the same method but it is not renamed; subclass rename breaks override
            if sig in (feat.get(parent, {}).get("methods") or []):
                conflicts.append((owner, sig, new, parent, "(not renamed)"))

print(f"fields={len(fields)} methods={len(methods)} problems={len(problems)} override_conflicts={len(conflicts)}")
for p in problems[:30]:
    print(" problem", p)
for c in conflicts[:40]:
    print(" override", c)
