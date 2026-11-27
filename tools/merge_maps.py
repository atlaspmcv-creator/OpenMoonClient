#!/usr/bin/env python3
"""Merge the per-area Moon Client mapping JSON files into one mapping.

Rules:
- Reads moon-deobf/maps/*.json (flat object obf -> RealName).
- Earlier areas take precedence (modules/core/gui/commands/network before minecraft).
- Different obf names mapping to the same real name are reported; later ones are
  dropped so the jar never has duplicate class names.
- Also emits a plain `obf=Real` list for tools that prefer it.
"""
import json, pathlib, collections, re

base = pathlib.Path(__file__).resolve().parents[1]
maps_dir = base / "maps"
out_path = base / "mapping-merged.json"
txt_path = base / "mapping-merged.txt"
report_path = base / "notes" / "merge-report.txt"

order = ["corrections.json", "overrides.json", "module-inner.json", "modules.json",
         "core.json", "gui.json", "gui-extra.json", "commands.json",
         "minecraft.json", "network.json", "network-extra.json", "minecraft-auto.json"]

merged = {}
source = {}
target_owner = {}
collisions = []
target_clashes = []
invalid = []

ident = re.compile(r"^[A-Za-z_$][A-Za-z0-9_$]*(\$[A-Za-z0-9_$]+)*$")

for name in order:
    p = maps_dir / name
    if not p.is_file():
        continue
    try:
        data = json.loads(p.read_text(encoding="utf-8"))
    except Exception as e:
        collisions.append(f"{name}: JSON parse failed: {e}")
        continue
    if not isinstance(data, dict):
        collisions.append(f"{name}: not a JSON object")
        continue
    for k, v in data.items():
        if not isinstance(k, str) or not isinstance(v, str):
            continue
        k = k.strip().replace(".", "/")
        v = v.strip().replace(".", "/")
        # The audit file mixes class and member entries; member entries are
        # consumed by merge_members.py, not here.
        if "." in k or "(" in k or "/" in k:
            continue
        if not k or not v or k == v:
            continue
        # Names are expected to be simple identifiers (default package).
        if "/" not in v and not ident.match(v):
            invalid.append(f"{k} -> {v}")
            continue
        if k in merged and merged[k] != v:
            collisions.append(f"{k}: {source[k]}:{merged[k]} vs {name}:{v} (kept first)")
            continue
        if v in target_owner and target_owner[v] != k:
            target_clashes.append(f"{k} -> {v} clashes with {target_owner[v]} (dropped)")
            continue
        merged[k] = v
        source[k] = name
        target_owner[v] = k

out_path.write_text(json.dumps(merged, indent=2, sort_keys=True), encoding="utf-8")
txt_path.write_text("\n".join(f"{k}={v}" for k, v in sorted(merged.items())) + "\n", encoding="utf-8")
lines = [f"merged mappings: {len(merged)}", f"output: {out_path}", ""]
if collisions:
    lines.append("name collisions / parse issues:")
    lines += ["  " + x for x in collisions]
if target_clashes:
    lines.append("duplicate targets (dropped):")
    lines += ["  " + x for x in target_clashes]
if invalid:
    lines.append("invalid identifiers (dropped):")
    lines += ["  " + x for x in invalid]
if not (collisions or target_clashes or invalid):
    lines.append("no collisions")
report_path.write_text("\n".join(lines), encoding="utf-8")
print("\n".join(lines))
