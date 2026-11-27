#!/usr/bin/env python3
"""Convert maps/module-members.json (and other member maps) into members-merged.txt.

Output lines:
  F <obf-owner> <obf-field> <newName>
  M <obf-owner> <obf-method> <descriptor> <newName>

By default only fields are emitted: renaming methods without also renaming the
base class declarations can break override relationships in the source view.
Pass --methods to include them.
"""
import json, pathlib, sys, re

base = pathlib.Path(__file__).resolve().parents[1]
include_methods = "--methods" in sys.argv
files = [base / "maps" / "corrections-members.json",
         base / "maps" / "module-members.json", base / "maps" / "lifecycle-members.json",
         base / "maps" / "core-members.json", base / "maps" / "minecraft-members.json",
         base / "maps" / "manual-members.json"]


ident = re.compile(r"^[A-Za-z_$][A-Za-z0-9_$]*$")
java_keywords = {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
    "class", "const", "continue", "default", "do", "double", "else", "enum",
    "extends", "final", "finally", "float", "for", "goto", "if", "implements",
    "import", "instanceof", "int", "interface", "long", "native", "new",
    "package", "private", "protected", "public", "return", "short", "static",
    "strictfp", "super", "switch", "synchronized", "this", "throw", "throws",
    "transient", "try", "void", "volatile", "while", "true", "false", "null",
    "var", "record", "sealed", "permits", "yield",
}

def safe_name(name):
    return name + "Value" if name in java_keywords else name

fields = {}
methods = {}
seen_field = set()
seen_method = set()
dropped = []

for p in files:
    if not p.is_file():
        continue
    data = json.loads(p.read_text(encoding="utf-8"))
    for owner, section in data.items():
        for old, new in (section.get("fields") or {}).items():
            new = safe_name(new)
            if not ident.match(old) or not ident.match(new):
                dropped.append(f"field {owner}.{old} -> {new}")
                continue
            key = (owner, old)
            if key in seen_field or new in {v for (o, f), v in fields.items() if o == owner}:
                dropped.append(f"field duplicate {owner}.{old} -> {new}")
                continue
            seen_field.add(key)
            fields[key] = new
        if include_methods:
            for sig, new in (section.get("methods") or {}).items():
                # sig is name + descriptor, e.g. "dW()V"
                new = safe_name(new)
                if "(" not in sig or not ident.match(new):
                    dropped.append(f"method {owner}.{sig} -> {new}")
                    continue
                key = (owner, sig)
                if key in seen_method:
                    continue
                seen_method.add(key)
                methods[key] = new

lines = ["# Moon Client member mapping (fields" + (", methods" if include_methods else "") + ")"]
for (owner, old), new in sorted(fields.items()):
    lines.append(f"F {owner} {old} {new}")
if include_methods:
    for (owner, sig), new in sorted(methods.items()):
        name, desc = sig.split("(", 1)
        desc = "(" + desc
        lines.append(f"M {owner} {name} {desc} {new}")

(base / "members-merged.txt").write_text("\n".join(lines) + "\n", encoding="utf-8")
print(f"fields: {len(fields)}  methods: {len(methods) if include_methods else 0}  dropped: {len(dropped)}")
for d in dropped[:20]:
    print("  dropped:", d)
