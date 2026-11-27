#!/usr/bin/env python3
"""Detect duplicate output class names after applying a mapping (including auto inner classes)."""
import json, pathlib, zipfile, collections

base = pathlib.Path(__file__).resolve().parents[1]
jar = pathlib.Path(r"C:\Users\user\AppData\Roaming\.minecraft\moon\installs\4.1.0-0ea928f529b5\client.jar")
m = json.loads((base / "mapping-merged.json").read_text(encoding="utf-8"))

reserved = set(m.values())

def mapped(name):
    if name in m:
        return m[name]
    i = name.rfind("$")
    if i > 0:
        outer = name[:i]
        om = m.get(outer)
        if om:
            target = om + name[i:]
            if target not in reserved:
                reserved.add(target)
                return target
    return name

with zipfile.ZipFile(jar) as z:
    classes = [n[:-6] for n in z.namelist() if n.endswith(".class")]

out = collections.defaultdict(list)
for c in classes:
    out[mapped(c)].append(c)

dups = {k: v for k, v in out.items() if len(v) > 1}
print(f"classes={len(classes)} outputs={len(out)} duplicate_targets={len(dups)}")
for target, sources in sorted(dups.items()):
    explicit = [s for s in sources if s in m]
    auto = [s for s in sources if s not in m]
    print(f"{target}: sources={sources} explicit={explicit} auto={auto}")
