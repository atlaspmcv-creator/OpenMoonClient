# Member / nested-class readability pass (2026-11-27)

Goal: make the Moon 4.1.0 deobf source read like normal Java, not just the class
names. This pass renamed methods, fields and named nested classes.

## What was renamed

| Pass | Source | Methods | Fields |
|---|---|---:|---:|
| Trusted library/reference pass | `member_auto_trusted` + hierarchy propagation | 2,190 | 1,226 |
| 10 parallel member subagents | `member_names_batch_1..10` | 1,677 | 808 |
| Second residual subagent pass | `member_names2_batch_1..3` | 127 | 88 |
| Final residual subagent pass | `member_names3_batch_1` | 60 | 32 |
| Interface/abstract hook pass | `member_direct3` / `member_final_iface` | 39 | 0 |
| Nested class pass | `nested_names.json` | 30 | 16 |

Hierarchy propagation keeps overrides/interface implementations consistent. It
is restricted so the 34 classes that are overlaid into the runtime jar are never
touched. Members of mapped classes are only renamed outside the overlay.

## Verification

```text
BUILD OK: 1,572 class files, 0 javac errors
Nested types renamed: 29
Root source files: 1,174, 0 obfuscated filenames
Readability audit: 0 obf, methods 4,709; 0 obf, fields 3,352
Nested readability audit: 0 obf members, 29 named nested classes
Local/parameter renames: 71,409; remaining varN in src-buildable: 0
```

The six malformed `<unrepresentable>` fragments are moved to
`deobf/unrepresentable/` for reference; `src-buildable` is fully compilable and
contains no `varN` locals or obfuscated names.

## Files

- `deobf/member_propagated.json` — trusted/auto hierarchy-safe map
- `deobf/member_sub_propagated.json` — first 10-agent pass
- `deobf/member_sub2_propagated.json` — second residual pass
- `deobf/member_sub3_propagated.json` / `member_direct3.txt` /
  `member_final_iface.txt` — final residual + interface hooks
- `deobf/nested_names.json` / `nested_map.txt` — nested types and members
- `deobf/members-inverse.txt` — reverse map used by RemapBack
- `tools/RenameLocals.java` — type/scope-aware local/parameter renamer
- `notes/root-class-renames.md` — class pass

## Runtime note

Member/nested renames are source-only. The working runtime jar
(`Moon-Adapt-client.jar`) is still the original client plus the previously
verified 34 overlay classes, so its behavior is unchanged.
## Second member pass (all classes)

The first audit only covered the 799 class-rename targets. A second pass
audited **every** class that has a source file and found 349 classes with
residual obfuscated members (`Account.aN`, `HUD.na`, `ClickGuiScreen.zU`, ...).

- 3,199 members renamed by 12 subagent batches:
  `deobf/member_names4_batch_*.json`
- override families canonicalized with a hierarchy union-find so a
  superclass, interface and every override share one name
  (`deobf/member_names4_canon.txt`)
- generic-erasure overrides (e.g. `ListPage<T>.onRowLeftClick(T)`) aligned by
  reading the original descriptors from `client-renamed-deobf.jar`
- final map: `deobf/member_names4_final.txt` (3,199 rows)

Intentional exceptions, verified against the dependency jar:

- `MoonMinecraft.aL()` / `aM()` keep their original names because they
  override `net.minecraft.client.Minecraft.aL/aM` in
  `client-renamed-deobf.jar`, which is not member-renamed.
- `mc` fields are the conventional Minecraft instance field.
- `of(...)` static factories (`RoundedRect.of`, `GradientRect.of`,
  `StencilUniforms.of`) are real names, not obfuscation.

Result: every other top-level/named-nested method and field in
`src-buildable` is readable; build is 1,572 classes with 0 javac errors.
