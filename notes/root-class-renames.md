# Root class rename pass (2026-11-27)

**Status: finished. 0 obfuscated top-level root classes remain.**

The previous pass renamed all Minecraft classes and the client's module/API
classes, but left 799 default-package internal classes as `aaa`, `cny`, `lg`,
etc. Those are now renamed as well.

| Item | Result |
|---|---|
| Previously obfuscated top-level root classes | **799** |
| Renamed top-level classes | **799** |
| Renamed inner classes (binary mappings) | **70** |
| Total classes renamed in the dependency jar | **869** |
| Classes matched from reference jars | 283 |
| Classes named by six parallel subagents | 516 |
| Manual corrections after collision review | 22 |

## Method

1. `tools/ShapeMatch.java` fingerprinted 25,038 readable classes from the
   OptiFine 1.8.9 HD U M5, Forge 1.8.9, ViaVersion/ViaBackwards/ViaRewind and
   Moon API/library jars by ordered field/method descriptors, then ranked
   matches with string-literal overlap.
2. `tools/FingerprintClasses.java` was used for the initial bytecode pass; the
   ordered-descriptor shape pass (`ShapeMatch`) was the reliable one because
   the client was optimised after merging.
3. Six subagents each received ~90 residual classes plus candidate matches.
   They read the real source, checked call sites/strings/reference jars, and
   wrote `deobf/names_batch_1..6.json`.
4. Collision resolution reserved every existing source class name, every
   readable class already in `client-renamed.jar`, all imported simple names,
   Java keywords and `java.lang` names. Colliding proposals received an
   `OptiFine`/`Forge`/`Via`/`Discord`/`Moon` prefix.
5. `tools/RenameRootClasses.java` renamed declarations and type references via
   javac attribution (so fields/locals with the same short name were not
   touched), renamed files and constructors.
6. `tools/RenameJar.java` produced `client-renamed-deobf.jar`, a dependency jar
   with the same root renames, so the renamed source compiles against matching
   types. The runtime jar is still built from the untouched original and only
   the 34 overlay classes.

## Verification

```text
BUILD OK: 1572 class files          (0 javac errors)
Renamed dependency jar: 3934 classes, 869 renamed, 16 stale Adapt-scaffold classes skipped
RemapBack: 1572 classes, unresolved refs 19162 (member-mapping gaps, same order as before)
Overlay check: 34/34 classes byte-identical to the pre-rename build
VerifyRuntime: overlay classes=34, PROBLEMS=0
Runtime jar: 8083 entries, 0 changed class CRCs vs pre-rename
Live launch: 45 s stable, no new crash report
Root source tree: 1180 files, 0 lowercase/obfuscated filenames
```

Remaining short identifiers are member names and nested-class simple names
(e.g. `Module$a`), not top-level root classes. The six Vineflower
`<unrepresentable>` files are renamed but still excluded from compilation.
One pre-existing mapped-outer inner class (`bgb$2`, referenced by
`CreativeTabs`/`ShaderProgramData`) remains obf because the original class map
did not rename that inner class; it is kept because the runtime jar references
it.

## Full mapping

`deobf/final_mapping.json` contains all 799 entries with name, evidence and
confidence source. `deobf/class_rename_map.json` also contains the 70 inner-class
binary mappings. `mapping-inverse.json` now maps every new name back to its
original obf name for RemapBack.

## Samples

| Obf | New | Evidence |
|---|---|---|
| `aaa` | `ProtocolVersionSlider` | ClickGUI protocol slider; calls `adr` protocol versions |
| `aaj` | `ClickGuiElement` | Base ClickGUI element with x/y/width/height |
| `acl` | `MathUtil` | angle/vector/random numeric helpers |
| `acp` | `PngDecoder`-class | PNG chunk reader (kept compatible name) |
| `adx` | `ViaBackwardsPlatformImpl` | implements ViaBackwards platform API |
| `cak` | `OptiFineConfig` | OptiFine `Config` (version/GL/settings) |
| `cnj` | `CustomColors` | OptiFine custom colours |
| `cvy` | `ProgramType` | shader program type enum (shadow/gbuffers/deferred/composite) |
| `lg` | `ScaffoldWalk` | already mapped from the earlier pass |
| `lt` | `ScaffoldRotationController` | scaffold rotation helper |
| `mj` | `PitItemContext` | record of pit item type, slot and stack |
| `zp` | `BooleanSettingImGuiComponent` | ImGui checkbox for BooleanSetting |
| `zz` | `ZonecraftScaffoldTower`-adjacent | see final mapping for the full table |
