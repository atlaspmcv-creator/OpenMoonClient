#!/usr/bin/env python3
"""Build a readable index of Moon Client modules from ag.java + modules.json."""
import json, pathlib, re

base = pathlib.Path(__file__).resolve().parents[1]
src = (base / "src" / "ag.java").read_text(encoding="utf-8", errors="replace")
mods = json.loads((base / "maps" / "modules.json").read_text(encoding="utf-8"))

pat = re.compile(r'new\s+([A-Za-z0-9_$]+)\("([^"]*)",\s*"([^"]*)",\s*"([^"]*)",\s*gk\.([A-Z]+)\)')
rows = []
for m in pat.finditer(src):
    obf, internal, display, desc, cat = m.groups()
    real = mods.get(obf, obf)
    rows.append((cat, display, real, obf, desc))

cats = ["COMBAT", "MOVEMENT", "PLAYER", "VISUAL", "EXPLOIT", "SCRIPTS"]
out = ["# Moon Client 4.1.0 modules", ""]
out.append(f"Recovered {len(rows)} module classes from `src/ag.java`.")
out.append("")
for cat in cats:
    group = sorted([r for r in rows if r[0] == cat], key=lambda r: r[1].lower())
    if not group:
        continue
    out.append(f"## {cat.title()} ({len(group)})")
    out.append("")
    out.append("| Class | Display name | Obf | Description |")
    out.append("|---|---|---|---|")
    for _, display, real, obf, desc in group:
        out.append(f"| `{real}` | {display} | `{obf}` | {desc} |")
    out.append("")

(base / "module-index.md").write_text("\n".join(out), encoding="utf-8")
print(f"wrote {len(rows)} modules to module-index.md")
