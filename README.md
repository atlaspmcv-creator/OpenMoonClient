# OpenMoonClient

Fully readable, buildable **Moon Client 4.1.0** source (Minecraft 1.8.9-style, Java 27), published as an **unpacked folder** — `src-buildable/`, no zip.

## Contents

| Path | What it is |
|---|---|
| `src-buildable/` | 1,180 readable, compilable root source files |
| `unrepresentable/` | 6 malformed anonymous-inner decompiler fragments, reference only |
| `client-renamed-deobf.jar` | Rename-aware dependency jar used by the build |
| `mappings/` | Class, member, nested-class and reverse rename maps |
| `notes/` | Analysis, audit and rename notes |
| `tools/` | Build and rename tools |
| `module-index.md` | Module list |
| `resources/` | Moon's bundled font files (`*.ttf` and `engine/font/msdf/*.json`) |

## Readability

| Metric | Result |
|---|---|
| Root classes renamed | **799 / 799** |
| Named nested classes renamed | **29 / 29** |
| Top-level obfuscated methods / fields | **0 / 0** (3,199 residual members renamed) |
| Named-nested obfuscated members | **0** |
| Intentional obf exceptions | **5 methods / 6 fields** (`aL`/`aM` Minecraft overrides, `mc`, `of`) |
| `varN` locals/parameters in `src-buildable` | **0** (71,409 renamed) |
| Obfuscated source filenames | **0** |
| Root source files compiling | **1,180 / 1,180** |
| javac errors | **0** |
| Compiled class files | **1,593** |

Methods, fields and nested classes were named from trusted library references, hierarchy propagation and 27 subagent batches. Locals and parameters were renamed with a type- and scope-aware AST pass. `src-buildable/` contains no `varN` and no obfuscated identifiers.

## Moon x Adapt changes

This tree is not a pure decompile; it includes the in-game changes made while testing:

- **Scaffold Walk** — Adapt Advanced rotation/motion core, `Stable` and `Hypixel` rotation modes,
  ground/air/speed motion settings, Adapt placement controls (multi-place, place chance, stop-at-blocks,
  place delay, disable-on-setback), tower priority over Same-Y when space is held, and glass/piston support.
- **Same-Y / Keep-Y** — background auto-jump, flat bridge level lock, and tower override.
- **Inventory Manager** — background sorting/equipping after pickups and chest looting, without opening
  the inventory.
- **Jesus** — vanilla hover bypass and NCP 3.15.3 real-block water mode.
- **Flight** — `Rewound` mode ported from Adjust v99 (self-damage glide, drop, hover/pearl/fireball
  disabler paths, timer, bobbing).
- **Phase / Rewound Blocks** — existing ports kept.

## Fonts

The client ships its own fonts inside `client.jar`. They are extracted into `resources/` in this repo:

- `resources/*.ttf` — bitmap/ImGui fonts used by the client: `Inter-Bold`, `Inter-Medium`, `Inter-Regular`, `Roboto-Bold`, `Roboto-Medium`, `Roboto-Regular`, `Tahoma`, `Verdana`, `SmallPixel`, `debugger`
- `resources/engine/font/msdf/*.json` — MSDF font atlases: `Inter-Medium`, `Inter-SemiBold`, `MaterialIcons-Regular`, `MaterialSymbolsOutlined-Regular`, `ProductSans`, `Roboto-Medium`, `SFUI`, `SanFrancisco`, `Tahoma`, `Verdana`, `Volte-SemiBold`

They are loaded by `MsdfFontProvider` / `GlyphProvider` (MSDF) and `ImGuiClickGuiScreen` (`/Tahoma.ttf`).

## Build

Requirements: JDK 27 and the Moon Client 1.8.9 libraries at:

```text
%APPDATA%\.minecraft\moon\installs\4.1.0-0ea928f529b5\libraries
```

Run:

```powershell
powershell -ExecutionPolicy Bypass -File tools\build-client.ps1 -Clean
```

The script compiles `src-buildable/` against `client-renamed-deobf.jar` (it also accepts `-ClientJar`). There are **no excluded source files**.

`unrepresentable/` is kept for reference because those six anonymous-inner fragments contain Vineflower's `<unrepresentable>` marker and decompiler damage; they are not valid Java and are not part of the build.

## Rename maps

- `mappings/root-class-renames.json` — 799 class renames with evidence
- `mappings/nested-classes.json` — 29 nested class renames
- `mappings/member-auto.json`, `member-subagent-1..3.json`, `member-direct.txt`, `member-final-interfaces.txt` — member maps
- `mappings/members-inverse.txt`, `mapping-inverse.json` — reverse maps used by RemapBack
- `notes/root-class-renames.md`, `notes/member-renames.md` — methodology and verification

## Runtime note

Renames are source-level. The shipped runtime jar remains the original client plus the previously verified 34 overlay classes; recompiling the source is for readability/analysis and is not guaranteed to reproduce runtime behavior byte-for-byte.

## Credits

- Decompiler: Vineflower 1.12.0
- Remapper: ASM 9.10.1
- Model: **DeepSeek V4.1 Flash 1017**
- Subagents used: **259** across class naming, member naming, nested-class naming, mapping, audit and port work.

## Legal

This is reverse-engineered/decompiled code and is **not affiliated with Moon Client**. Do not redistribute it unless you own the client or have explicit permission from its authors. Use at your own risk.
