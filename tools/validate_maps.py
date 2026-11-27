#!/usr/bin/env python3
"""Validate mapping keys against the original Moon Client jar."""
import json, pathlib, zipfile, sys

base = pathlib.Path(__file__).resolve().parents[1]
jar_path = pathlib.Path(r"C:\Users\user\AppData\Roaming\.minecraft\moon\installs\4.1.0-0ea928f529b5\client.jar")
with zipfile.ZipFile(jar_path) as z:
    classes = {n[:-6] for n in z.namelist() if n.endswith(".class")}

for p in sorted((base / "maps").glob("*.json")):
    try:
        data = json.loads(p.read_text(encoding="utf-8"))
    except Exception as e:
        print(f"{p.name}: PARSE ERROR {e}")
        continue
    if not isinstance(data, dict):
        print(f"{p.name}: not an object")
        continue
    if any(isinstance(v, (dict, list)) for v in data.values()):
        print(f"{p.name}: nested/non-flat object, skipped")
        continue
    keys = list(data)
    missing = [k for k in keys if k.replace(".", "/") not in classes]
    dup_targets = {}
    for k, v in data.items():
        dup_targets.setdefault(v, []).append(k)
    dups = {v: ks for v, ks in dup_targets.items() if len(ks) > 1}
    print(f"{p.name}: entries={len(keys)} missing_keys={len(missing)} duplicate_targets={len(dups)}")
    for k in missing[:15]:
        print(f"  missing obf: {k}")
    for v, ks in list(dups.items())[:15]:
        print(f"  duplicate target {v}: {ks}")
