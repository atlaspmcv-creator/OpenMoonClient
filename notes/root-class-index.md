# Remaining obfuscated root classes

**0 remaining (2026-11-27).**

All 799 previously obfuscated top-level root classes have been renamed. The
full table with evidence is in `notes/root-class-renames.md` and
`deobf/final_mapping.json`.

Previously this file listed 797 classes whose names "cannot be proven from the
jar". Six parallel subagents plus three structural fingerprint passes
(`tools/ShapeMatch.java`, `tools/FingerprintClasses.java`, and the merged
`deobf/match_candidates.json`) supplied evidence for every one:

- 283 classes matched OptiFine/Forge/Via/Moon-API/library classes by ordered
  member layout and string literals.
- 516 classes were named by the six subagents from source strings, call sites,
  superclasses and reference jars.
- 22 names were corrected manually after import/duplicate collision review.

Remaining short identifiers are member names and nested-class simple names
(e.g. `Module$a`), not top-level root classes. Six `<unrepresentable>` files are
renamed but still excluded from the build.
