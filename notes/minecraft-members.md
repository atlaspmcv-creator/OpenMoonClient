# Minecraft member-name mappings

Second pass over the 2,017 class mappings in `maps/minecraft.json`. Class owners are
fixed; only field and method names were recovered, using the original Moon and
MCP-mapped jars plus the exported feature files.

## Output

`maps/minecraft-members.json`, nested like `module-members.json`:

```json
{ "obfOwner": { "fields": {"oldField": "newField"},
                "methods": {"obfName(originalMoonDesc)": "newName"} } }
```

- Method keys use the original Moon descriptor (obfuscated types), not the remapped
  one; e.g. `"FZ()Z"`, `"GF()Laec;"`.
- Constructors, static initialisers, synthetic/bridge methods and no-op identity
  renames are omitted.

## Counts

| Item | Count |
|---|---|
| Mapped classes (input) | 2,017 |
| Classes with >= 1 renamed member | 1,777 |
| Fields in mapped classes (non-synthetic) | 8,429 |
| ... matched to an MCP field | 7,754 |
| ... already had the MCP name (not written) | 6,110 |
| ... renamed and written | **1,635** (607 unique-descriptor, 1,028 order) |
| ... unmatched / ambiguous | 675 |
| Methods in mapped classes (non-ctor, non-synthetic) | 14,949 |
| ... matched to an MCP method | 13,863 |
| ... already had the MCP name (not written) | 1,108 |
| ... renamed and written | **12,754** (8,038 unique-descriptor, 4,716 aligned) |
| ... unmatched / ambiguous | 1,086 |

## Method

1. **Descriptor remap.** Moon member descriptors are rewritten type-by-type through
   `minecraft.json` (arrays and method arguments/returns included). A member is
   skipped if its descriptor contains a class with no mapping (client-only type).
2. **Fields.**
   - exact Moon name + remapped descriptor present in the MCP class;
   - otherwise a descriptor that is unique on both sides;
   - constants/access flags uniquely disambiguate remaining same-descriptor groups;
   - finally, equal-sized groups with identical access and constant profiles are
     aligned in declaration order.
3. **Methods.**
   - exact name + remapped descriptor;
   - otherwise a descriptor that is unique on both sides;
   - remaining same-descriptor groups are aligned with an order-preserving
     Needleman-Wunsch pass. Pair similarity is `0.62 * opcode-histogram cosine +
     0.38 * resolved-reference Jaccard`, where references are resolved through the
     already recovered field/method names (so getters/setters distinguish the field
     they touch). A pair needs cosine >= 0.80, or cosine >= 0.62 with reference
     overlap >= 0.5, or reference overlap >= 0.75.
   - Groups whose sizes differ (Forge additions or client additions) accept only
     pairs with cosine >= 0.80 or reference overlap >= 0.40.
4. **Safety filters.**
   - constructors, static initialisers, `ACC_SYNTHETIC` and `ACC_BRIDGE` skipped;
   - do not rename a member whose existing Moon name is already a plausible Java
     word (10 such proposals were dropped; e.g. Moon's client-added `modButton` was
     structurally similar to the removed `realmsButton`);
   - the class mapping is never changed.

## Validation

- 0 duplicate field names inside a class after renaming.
- 0 duplicate method name + parameter-type signatures inside a class.
- Every written field/method exists in the target MCP class with the remapped
  descriptor (checked for all 14,389 written entries).
- Override pass: 2,144 unambiguous override links between mapped classes checked,
  0 conflicting names.
- Order evidence: for 554 same-descriptor method pairs whose names survived on both
  sides, declaration order agreed 100%; for 14,915 same-descriptor field pairs with
  surviving names it agreed 98.61%.
- Spot checks (Block, Entity, Item, Minecraft, Profiler, packets, GUI, registries)
  confirmed semantics, e.g. `bvv.aoX()I` reads `this.y` and maps to `getY`;
  `ahf.c(IBlockState)I` maps to `getMetaFromState`.

## Known gaps and limitations

- Constructors and static initialisers are never renamed.
- Synthetic/bridge/lambda methods are skipped, so some compiler-generated names stay
  obfuscated.
- Forge-added MCP methods and Moon/client-added methods frequently have no
  counterpart; 1,086 methods and 675 fields were left unmatched.
- Same-descriptor overload groups with no distinguishing bytecode/reference evidence
  are left partially unmapped rather than guessed. This is most common for trivial
  getters/setters and for classes heavily modified by the client.
- Members that reference client-only types (classes with no MCP mapping) are skipped.
- Members of unmapped classes (client modules, OptiFine, removed realms/stream/rcon
  classes) are untouched.
- The client is modified, so a "closest" member may not be semantically identical;
  the meaningful-old-name filter drops the clearest cases of that.
- Names are MCP stable 1.8.9 names; some are still SRG-style (`func_*`, `field_*`).
- Field order-based names (1,028) are the lowest-confidence group. They are emitted
  only inside equal-sized, equal-access, equal-constant same-descriptor groups; the
  measured order reliability is 98.6%, so a small error rate is expected there.

Estimated accuracy: about 99.5% for written method names and 99% for written field
names, roughly 99.4% overall. Precision was preferred over covering the remaining
unmatched members.
