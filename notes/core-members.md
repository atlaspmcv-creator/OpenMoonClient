# Core framework member names — Moon Client 4.1.0

Output: `maps/core-members.json` (nested `fields` / `methods` per obf class).
Scope: core framework only — `gj` Module, `yl`/`yk`/`yn` setting hierarchy and all
setting subclasses + their builders, `gm`/`gn`, `ah`, `dc`/`db`, `bt`/`bv`,
`gh`/`zl`, event bus `dg` and the core event classes.

**Counts: 48 owners — 96 fields, 329 methods.**

| Owner | Class | Fields | Methods |
|---|---|---|---|
| `gj` | Module | 10 | 23 |
| `bq` | Bindable (companion, see below) | 0 | 4 |
| `yl` | SettingContainer | 1 | 3 |
| `yk` | Setting | 7 | 18 |
| `yn` | SettingType | 0 | 0 (enum constants already real) |
| `yp`, `yt`, `yv`, `yr`, `ys`, `yx`, `yz`, `yy`, `za`, `yq`, `yo`, `yw`, `yu` | setting subclasses | 17 | 81 |
| `yp$a`, `yt$a`, `yv$a`, `yr$a`, `ys$a`, `yx$a`, `yz$a`, `yy$a`, `za$a`, `yq$a`, `yo$a`, `yw$a`, `yu$a` | setting builders | 0 | 70 |
| `gm`, `gn` | ModuleManager / ModuleRegistry | 3 | 13 |
| `ah` | MoonClient | 27 | 57 |
| `dc`, `db` | ConfigManager / Config | 3 | 24 |
| `bt`, `bv` | Command / CommandManager | 6 | 7 |
| `gh`, `zl` | FriendManager / TargetManager | 6 | 16 |
| `dg` | EventBusImpl | 2 | 1 |
| `dq`,`do`,`dr`,`fa`,`fb`,`fe`,`et`,`gf` | ModuleToggle/Hidden/Suffix, Key, Mouse, Packet, Tick, WorldRender events | 14 | 12 |

## Method used

1. Decompiled bodies in `src-renamed/` (fields keep their obf names, so every
   obf field is visible together with its role).
2. `features/moon.jsonl` for the **exact** descriptor of every method; the
   generator (`tools/gen_core_members.py`) refuses to emit a key that is not
   present verbatim in the owner's feature record.
3. Call sites in already-named code (`ModuleToggleEvent`, `Config`, `Reach`,
   `ToggleCommand`, GUI components `aav`/`aaz`/`aba`, `bp`, `HudModuleList`).
4. `@SerializedName` / JSON keys, logger tags, files on disk, `@Subscribe`
   parameter types.

Validation performed by the generator before writing:
every field/method key exists in `features/moon.jsonl`; no new name is a Java
keyword; no field-field or method-method duplicate inside an owner; no key
already present in `maps/module-members.json` or `maps/lifecycle-members.json`.
`gj.dW()V` / `gj.disable()V` are therefore **not** repeated (they remain in
`lifecycle-members.json`).

## Evidence highlights

### Module (`gj`) — `extends yl implements bq`

| Obf | Name | Evidence |
|---|---|---|
| `ec`/`ed`/`ee` | `name`/`fancyName`/`description` | `aO()` writes `"name": this.ec`; `name()`/`fancyName()` lombok getters; error string `"setting of module " + this.ed`; ctor `(name, fancyName, description, category)` |
| `cT`/`eh` | `enabled`/`hidden` | `r(Z)` compares `this.cT` and publishes `ModuleToggleEvent`; `s(Z)` publishes `ModuleHiddenEvent`; getters `cK()`/`ea()` |
| `ei`/`ej` | `inputSource`/`pressType` | types `InputSource`/`PressType`; JSON keys `"inputSource"`/`"pressType"` written as `ordinal()` |
| `ef`, `eg` | `category`, `animation` | `cP()` returns `ModuleCategory`; `new Animation(300L, LINEAR)`, used by HUD (`dZ().cw(0.0F)`) |
| `r(Z)` | `setEnabled` | `Config.d(File)` does `var6.r(false)` on every module; `ClientInitializer` `var37.r(true)` |
| `dX()` | `toggle` | `ToggleCommand` → `module.dX()`; `dX()` = `r(!cT)`; also used by `ModuleButton`/bind handler |
| `bO/bP/bQ/bR` | `getKey/getInputSource/getPressType/onTrigger` | `Bindable` interface declarations; `bp` matches key/mouse then calls `bR()` |
| `aO()`, `a(JsonObject,Z)` | `toJson`, `fromJson` | builds `name,state,hidden,key,inputSource,pressType,settings[]`; loading side reads them back and calls `setting.b(json)` |
| `q/t/u` | `setKey/setX/setY` | fluent setters returning `Module` |

### Setting system (`yk`, `yl`, subclasses)

Original names are confirmed by the surviving lombok builder `toString` in
`InventoryLayoutSetting.a` (lines 273–287): `id`, `displayName`, `onChange`,
`visibility`, `tooltip`. The same roles appear in `Setting`:

| Obf | Name | Evidence |
|---|---|---|
| `OL`/`OM` | `id`/`type` | `bG()` id used for JSON `"name"` and `SettingContainer.bg` lookup; `OM` is the `SettingType` |
| `OO`/`OP`/`OQ` | `onChange`/`visibility`/`tooltip` | `d(T)` calls `OO.accept(old,new)`; `qL()` ends in `OP.get()`; `OQ` is `@Nullable` and set by `bf(String)` (builder `tooltip` in `yw$a`) |
| `OS`/`OT` | `grouped`/`group` | `SettingGroup.a` calls `child.ak(true)` + `child.a(this)`; `qL()` = `OS && !OT.qL() ? false : OP.get()`; `aav` renders children when `!yy()` or `yz()==group` |
| `d(T)` | `setValue` | fires the change listener with old/new |
| `qL()` | `isVisible` | combined visibility predicate, called by every GUI component |
| `yt()`/`b(JsonObject)` | `toJson`/`fromJson` | abstract; implemented in all 13 concrete settings (`{"name":id,"value":…}`) |
| `be/bf/c/a(listener)/a(group)` | `displayName/tooltip/visibility/onChange/group` | fluent setters assigning those exact fields |

Per-type getters/setters are all direct field accessors:
`FloatSetting` `yD/yE/yQ` = min/max/step (`aaz` slider: `(value-min)/(max-min)`,
`Reach` subtracts `yQ()` = 0.05 step), `IntegerSetting` `yV/yW/yX` = min/max/step
(`aba` slider), `MultiSelectSetting` `a(T)`/`b(T)` = `toggle`/`isSelected`
(JSON `"value"` array of enum names), `InventoryLayoutSetting` `Pk`/`Pl` = 36/9
(used as array bounds in every method), `BezierSetting` `Ey`/`EA`/`OV` =
`begin`/`end`/`points` (the exact JSON keys in `toJson`).

Builder terminal methods (`yK`, `yS`, `yY`, `yM`, `yO`, `zd`, `zi`, `zh`, `zj`,
`yL`, `yJ`, `yU`, `zc`) are all named `build`: each returns the fully configured
setting, and they are the last call of every module setting declaration
(`FloatSetting.br("min-reach").a(...).yS()`).

### Managers / persistence

- `gm.em` → `registry`; `gm.a/b/ah/f/a(gk)/ee/ef` → `add/remove/getByName/
  getByClass/getByCategory/getRegistry/getClassMap` (`gn` delegates).
- `gn.en`/`eo` → `modulesByName`/`modulesByClass` (`ScriptModule` is skipped from
  the class map); `c/d` → `register`/`remove`.
- `ah`: field list, getters `ai()..aI()` and chain setters are the lombok
  accessors for the documented services (`aJ` event bus … `bh` rewound channel).
  `aJ()` static → `getInstance`, `aK()` → `getStartTime` (`startTime` ms).
- `dc`: `X/Y/Z(String)` → `save`/`load`/`delete` (bodies call `Config.c/d/e`),
  `cB()` active config name checked against `configMap`, `ac(String)` regex
  `[A-Za-z0-9 _\-]{1,32}` → `isValidName`, `cL` → `NAME_PATTERN`.
- `db`: `@SerializedName` fields `name/modules/globals` were already real;
  `cK` is set from `file.lastModified()` → `lastModified`; `c/d/e(File)` →
  `save`/`load`/`delete`; `b(JsonElement)` → `isString` (checks
  `isJsonPrimitive() && isString()`).
- `bt`: `bX/bY/bZ` → `name/aliases/arguments` (`bX()` ctor param, `bY` is the
  `String[]` alias list printed by the help formatter, `bZ` is populated by
  reflecting over `CommandArgument` fields).
- `gh`/`zl`: `f(File)`/`g(File)` → `load`/`save` (`friends.json` /
  `targets.json`; logger messages "Failed to load/save …"); `dT()/zM()` →
  `getFriends`/`getTargets`; `dU()` → `getCache` for the `EntityPlayer` cache
  cleared on the first tick after join; `c`/`i` → `isFriend`/`isTarget`.
- `dg` (EventBusImpl): `cN` → `EMPTY_SUBSCRIPTIONS` (zero-length array passed to
  `toArray`), `cO` → `subscriptionCache` (`Class → Subscription[]`, cleared on
  subscribe/unsubscribe), `e(Class)` → `getSubscriptions`.

### Event classes

`fa`/`fb` getters read from `bp`: `bO()` is the key/button, `cK()` is `pressed`;
`fe.dz()` is `false` for incoming `S0C*` packets in `AntiBot`/`AutoPlay` →
`isOutgoing`; `do.cK()/cL()` are new/previous hidden state in `HudModuleList`;
`et`/`gf` phase enums `PRE/POST`.

## Skipped / uncertain

- `gj.dW()V`, `gj.disable()V` — already in `maps/lifecycle-members.json`.
- `yk.ei()Ljava/lang/Boolean;` — present in `features/moon.jsonl` but absent from
  the decompiled `Setting.java`; no body to base a name on.
- `yk.OS`/`ak(Z)`/`yy()` → `grouped`: role is certain (group membership flag used
  by `qL()` and `aav`), but the original name could have been `advanced`. Mapped
  as `grouped`; easy to change if a better hint appears.
- `FloatSetting.Pd`/`Pf` (`yP/bs`, `yR/bu`) and `IntegerSetting.Pd` (`yP/bs`) —
  `Pd` is an unrounded float mirror of the value used only by slider drag code;
  `Pf` is only ever set to `min` by the builder and used as a drag floor. No
  string/name evidence → left obf.
- `BezierSetting.ch`/`ci` (`yD/yE`, `bn/bo`) — never serialized; semantics unclear.
- `ModularListSetting.Ps`/`Pt` (`zf/zg`, builder `d`/`e`) — both add and remove
  paths call `Pt`; `Ps` is dead. Left obf.
- `ModeSetting.a(Module,Enum,Enum)V` and `ModuleManager.a(ModuleCategory,Module)Z`
  — listed in the feature dump but not present in the decompiled source (stale or
  synthetic); skipped.
- `MultiSelectSetting` private helpers `a(String,Enum,Boolean)`,
  `a(Enum,Boolean)`, `a(JsonArray,Enum,Boolean)` — deserialization plumbing with
  no distinguishing evidence beyond `setSelected`; skipped.
- `TickEvent.dl()/dm()/do()` and field `do` — recursion/pop counter, no call sites
  outside the class → skipped.
- `bt.bS()` (`CommandExecutionResult`) is the command `execute` method, but it is
  overridden by 11 command classes that are outside this scope; renaming only the
  base declaration would break overriding, so it is left obf.
- `bq` (Bindable) and the core event classes were included **because** `gj`
  overrides/decorates them (`Module implements bq`); leaving the interface
  declarations obf while renaming `Module.bO/bP/bQ/bR` would desynchronise the
  override.
- `dg.subscribe/unsubscribe/publish` already carry their real names (they
  override `com.moon.events.EventBus`), so they are not in the map.
