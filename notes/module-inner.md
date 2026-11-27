# Module inner classes — Moon Client 4.1.0

Recovered names for the inner types of the 64 module classes in
`maps/modules.json`. Output: `maps/module-inner.json`
(`{"obf$inner": "Outer$RealName"}`, owner keys are the original obfuscated
module classes).

## Counts

- **64** module classes; **33** of them declare inner/anonymous classes.
- **67** inner classes total (63 enums, 2 helper classes, 2 synthetic switch maps).
- **64** mappings written: **62 enums + 2 helper classes**.
- **3** skipped (1 unreferenced enum, 2 synthetic switch maps), listed below.

## Method

Every mapping needs a setting/field or a call site that fixes the role:

1. `EnumSetting<X>` / `ModeSetting<X>` / `MultiSelectSetting<X>` declarations in
   the module source name the setting id and display label, e.g.
   `EnumSetting<KillAura.f> selectionMode = EnumSetting.b("selection-mode", ...).a("Selection Mode", ...)`.
2. The constant set and its constructor payload (display name, `Predicate`,
   sorter/template object) must agree with that role.
3. Non-setting helpers are mapped only where the fields/call sites are
   unambiguous; otherwise they are left obfuscated.
4. Outer module names come from `maps/modules.json`; no outer class is changed.

"Constants" below are `NAME("Display")`; labels are the user-facing strings in
the enum constructors.

## Evidence

### HUD (`mx`)

| Obf | New | Evidence |
|---|---|---|
| `mx$a` | `HUD$FontType` | `EnumSetting<HUD.a> customFontType` — id `custom-font-type`, label `Font`; constants `ROBOTO("Roboto")`, `PRODUCT_SANS("Product Sans")`, `SF_UI("San Francisco")`, `VOLTE("Volte")`, each with a font `Supplier`. |
| `mx$b` | `HUD$SuffixStyle` | `EnumSetting<HUD.b> alSuffixType` — id `al-suffix-type`, label `Suffix Style`; `SPACE("Space")`, `DASH("Dash (-)")`, `BRACES("Braces ()")`, `NONE("None")`. |
| `mx$c` | `HUD$TextColorMode` | `EnumSetting<HUD.c> alTextColor` — id `al-text-color`, label `Color Mode`; `STATIC`, `GRADIENT`, `PULSING`, `INDIVIDUAL`, `MOON`, `ASTOLFO`. Controls the module-list text colors (`al-color-one`, `al-fade-offset`). |
| `mx$d` | `HUD$NameFormatting` | `EnumSetting<HUD.d> alModuleNameFormatting` — id `al-module-name-formatting`, label `Name Formatting`; `NORMAL("Normal")`, `LOWER("Lower")` with a `Function<String,String>` formatter. |
| `mx$e` | `HUD$ColorMode` | Shared by `EnumSetting<HUD.e> wmColor` (`wm-color`, label `Color Mode`) and `infoPrefixColor` (`info-prefix-color`, label `Prefix Color Mode`); `SYNC("Sync with Modules")`, `STATIC`, `GRADIENT`, `PULSING`. |
| `mx$f` | `HUD$PitEventTrackerStyle` | `EnumSetting<HUD.f> pitEventTrackerStyle` — id `pit-event-tracker-style`, label `Style`; `MODERN("Modern")`, `VANILLA("Vanilla")`. |
| `mx$g` | `HUD$SidebarColorMode` | `EnumSetting<HUD.g> alSidebarColor` — id `al-sidebar-color`, label `Color Mode`; `SYNC("Sync")`, `STATIC`, `GRADIENT`, `PULSING`. |
| `mx$h` | `HUD$SidebarStyle` | `EnumSetting<HUD.h> alSidebarType` — id `al-sidebar-type`, label `Style`; `RIGHT("Right")`, `LEFT("Left")`, `OUTLINE("Outline")`. |
| `mx$i` | `HUD$WatermarkMode` | `EnumSetting<HUD.i> wmMode` — id `wm-mode`, label `Mode`; `TEXT("Text")`, `LOGO("Logo")`, `INFORMATIVE("Informative")`; inside the `Watermark` setting group. |

### ClickGUI (`ms`)

| Obf | New | Evidence |
|---|---|---|
| `ms$a` | `ClickGUI$ModernAnimation` | `EnumSetting<ClickGUI.a> modernAnimation` — id `modern-animation`, label `Animation`; `SCALE("Scale")`, `BLUR("Blur")`. |

### ESP (`mu`)

| Obf | New | Evidence |
|---|---|---|
| `mu$a` | `ESP$ArmorColorType` | `EnumSetting<ESP.a> twoDArmorColorType` — id `two-d-armor-color-type`, label `Color Mode`; `STATIC("Static")`, `GRADIENT("Gradient")`. |
| `mu$c` | `ESP$GlowBlurType` | `EnumSetting<ESP.c> glowBlurType` — id `glow-blur-type`, label `Blur Type`; `KAWASE("Kawase")`, `BLOOM("Bloom")`. Gates the Kawase/Bloom glow settings. |
| `mu$d` | `ESP$HealthColorType` | `EnumSetting<ESP.d> twoDHealthColorType` — id `two-d-health-color-type`, label `Color Mode`; `NORMAL("Normal")`, `GRADIENT("Gradient")`, `STATIC("Static")`. |
| `mu$e` | `ESP$IndicatorType` | `MultiSelectSetting<ESP.e> twoDIndicatorTypes` — id `two-d-indicator-types`, label `Types`; `BLOCK("Block")`, `SNEAK("Sneak")`, `LOW_HP("Low HP")`. |
| `mu$f` | `ESP$TargetType` | `MultiSelectSetting<ESP.f> targets` — id `targets`, label `Targets`; `PLAYER("Players")`, `SELF("Self")`, `ANIMAL("Animals")`, `MOB("Mobs")`, `INVISIBLE("Invisibles")`. Used in `instanceof`/invisibility checks. |

### KillAura (`gt`)

| Obf | New | Evidence |
|---|---|---|
| `gt$a` | `KillAura$AutoBlockMode` | `EnumSetting<KillAura.a> autoBlockMode` — id `auto-block-mode`, label `Blocking mode`; `PRE`, `POST`, `WATCHDOG`, `FAKE`, `SPOOF`, `INVALID`, each constructed with a block `he` template (`hp/ho/hr/hj/hq/hm`); `en()` selects `autoBlockMode.ci().template()`. |
| `gt$b` | `KillAura$ClickAutoBlockMode` | `EnumSetting<KillAura.b> clickAutoBlockMode` — id `click-auto-block-mode`, label `Blocking mode`; `HURT_TIME("Hurt time")`, `ATTACK_SYNC("Attack sync")`, `OPTIMIZED("Optimized")`, `FAKE("Fake")`, `HOLD("Hold")`, each with a block template; selected by `en()` when `clickAutoBlock` is on. |
| `gt$c` | `KillAura$ClickPattern` | `EnumSetting<KillAura.c> clickPattern` — id `click-pattern`, label `Click Pattern`; `BASIC("Basic")`, `ADVANCED("Advanced")`, `LATEST("1.9+")`, `HURT_TIME("Hurt time")`. |
| `gt$d` | `KillAura$RandomizationType` | `MultiSelectSetting<KillAura.d> randomizationTypes` — id `randomization-types`, label `Randomization Types`; `NORMAL`, `ATTACK_POINT("Attack Point")`, `CIRCULAR("Circular")`; gates `randomization-amount` (NORMAL) and `circular-speed` (CIRCULAR). |
| `gt$e` | `KillAura$SortingType` | `EnumSetting<KillAura.e> sortingType` — id `sorting-type`, label `Sorting Mode`; `FOV("Field of View")`, `HEALTH("Health")`, `DISTANCE("Distance")`, each with a `hs` sorter object. |
| `gt$f` | `KillAura$SelectionMode` | `EnumSetting<KillAura.f> selectionMode` — id `selection-mode`, label `Selection Mode`; `SINGLE("Single")`, `SWITCH("Switch")`, `DYNAMIC("Dynamic")`; `switch-delay` is shown only for `SWITCH`, `sorting-type` only for `SINGLE`. |
| `gt$g` | `KillAura$TargetType` | `MultiSelectSetting<KillAura.g> targets` — id `targets`, label `Targets`; `PLAYERS`, `ANIMALS`, `MOBS`, `INVISIBLES`, with a `Predicate<Entity>` per constant (`EntityPlayer`, `EntityAnimal`/`EntitySquid`/`EntityVillager`, `EntityMob`/`EntityIronGolem`, `Entity::abU`). |

### Backtrack (`ih`)

| Obf | New | Evidence |
|---|---|---|
| `ih$a` | `Backtrack$Mode` | `EnumSetting<Backtrack.a> mode` — id `mode`, label `Mode`; `PULSE("Pulse")`, `CONSTANT("Constant")`, `DEV("Dev")`; switch in `e(long)` handles `PULSE`/`CONSTANT`. |
| `ih$b` | `Backtrack$QueuedPacket` | Helper record in `LinkedList<Backtrack.b> hw`: fields `long` timestamp, `int` packet kind, `Packet<?>`, `Vector3d` position; constructed as `new Backtrack.b(packet, now, kind, pos)` and drained in `f(long)`. Name describes the queue entry only. |

### Blink (`ii`)

| Obf | New | Evidence |
|---|---|---|
| `ii$a` | `Blink$Mode` | `EnumSetting<Blink.a> sortingType` — id `sorting-type`, label `Mode`; `NORMAL("Normal")`, `PULSE("Pulse")`, `DELAY("Delay")`; gates smooth-increase. (The field name is legacy; the enum is the module mode.) |
| `ii$b` | `Blink$FlushAction` | `MultiSelectSetting<Blink.b> flushActions` — id `flush-actions`, label `Features`; `ATTACK_DAMAGE("Attack damage")`, `RIGHT_CLICK("Right click")`, `DIGGING("Digging")`, `EXIT_TARGET_RANGE("Exit target range")`. |

### Tickbase (`im`)

| Obf | New | Evidence |
|---|---|---|
| `im$a` | `Tickbase$Mode` | `ModeSetting<Tickbase.a> mode` — id `mode`, label `Mode`; `NORMAL("Normal")`, `REVERSE("Reversed")`, `BLINK("Past (Experimental)")`; implements `yj<Module>` (mode contract). |

### InventoryManager (`lb`)

| Obf | New | Evidence |
|---|---|---|
| `lb$a` | `InventoryManager$PotionType` | `MultiSelectSetting<InventoryManager.a> allowedPotions` — id `allowed-potions`, label `Allowed Potions`; `INSTANT_HEAL("Instant Heal")`, `RESISTANCE("Resistance")`, `REGENERATION("Regeneration")`, `SPEED("Speed")`. |
| `lb$b` | `InventoryManager$InventoryMode` | `EnumSetting<InventoryManager.b> inventoryMode` — id `inventory-mode`, label `Required Inventory State`; `NONE("None")`, `OPEN("Open Only")`, `SPOOF("Spoof")`. |
| `lb$c` | `InventoryManager$Feature` | `MultiSelectSetting<InventoryManager.c> features` — id `features`, label `Features`; `AUTO_CLEAN("Auto Clean")`, `AUTO_ARMOR("Auto Armor")`, `SORT_ITEMS("Sort Items")`, `AUTO_SOUP("Auto Soup")`, `AUTO_POTION("Auto Potion")`. |

### Flight (`iz`)

| Obf | New | Evidence |
|---|---|---|
| `iz$a` | `Flight$Mode` | `ModeSetting<Flight.a> mode` — id `mode`, label `Mode`; `VANILLA`, `VELOCITY`, `FUN_CRAFT`, `BLOCK_DROP`, `NEGATIVITY`, `COLLISION`, `VERUS`, `OLD_WATCHDOG`; `yj<Module>` mode contract. |

### Speed (`je`)

| Obf | New | Evidence |
|---|---|---|
| `je$a` | `Speed$Mode` | `ModeSetting<Speed.a> mode` — id `mode`, label `Mode`; `VANILLA`, `NCP`, `WATCHDOG`, `LEGIT`, `VULCAN`, `VERUS`, `STRAFE`, `UNIVERSO`, `OLD_NCP`; `yj<Module>` mode contract. |
| `je$b` | `Speed$VerusMode` | `EnumSetting<Speed.b> verusMode` — id `verus-mode`, label `Verus Mode`; `GROUND("Ground")`, `HOP("Hop")`. |

### Velocity (`gw`)

| Obf | New | Evidence |
|---|---|---|
| `gw$a` | `Velocity$Mode` | `ModeSetting<Velocity.a> mode` — id `mode`, label `Mode`; `NORMAL`, `DELAYED`, `JUMP`, `GRIM("Grim (2.0)")`, `WATCHDOG`; `yj<Module>` mode contract. |

### Disabler (`ij`)

| Obf | New | Evidence |
|---|---|---|
| `ij$a` | `Disabler$Mode` | `ModeSetting<Disabler.a> mode` — id `mode`, label `Mode`; `SENTINEL`, `TELEPORT`, `VULCAN`, `UNIVERSO_CRAFT("Universo")`, `DEV`; `yj<Module>` mode contract. |

### ScaffoldWalk (`lg`)

| Obf | New | Evidence |
|---|---|---|
| `lg$a` | `ScaffoldWalk$EdgeDetection` | `EnumSetting<ScaffoldWalk.a> edgeDetection` — id `edge-detection`, label `Edge detection`; `SIMPLE("Simple")`, `BOX("Box")`; `edge-box-size` shown only for `BOX`. |
| `lg$b` | `ScaffoldWalk$RotationMode` | `EnumSetting<ScaffoldWalk.b> rotationMode` — id `rotation-mode`, label `Rotation Mode`; `CALCULATED`, `BRUTEFORCE`, `BACKWARDS("Backwards (180°)")`, `STATIC`, `ECONOMIC`. The degree sign is a replacement character in the decompiled source. |
| `lg$c` | `ScaffoldWalk$SafeWalkMode` | `EnumSetting<ScaffoldWalk.c> safeWalkMode` — id `safe-walk-mode`, label `Safe-walk mode`; `NONE`, `NORMAL`, `JUMP`. |
| `lg$d` | `ScaffoldWalk$SneakFeature` | `MultiSelectSetting<ScaffoldWalk.d> sneakFeatures` — id `sneak-features`, label `Sneak methods`; `EDGE("Edge")`, `DISTANCE("Traveled distance")`, `DELAY("Delay")`; membership gates the sneak duration/distance settings. |
| `lg$e` | `ScaffoldWalk$SprintMode` | `EnumSetting<ScaffoldWalk.e> sprintMode` — id `sprint-mode`, label `Sprint mode`; `NORMAL`, `HYPIXEL`, each with an `mc` sprint helper. |
| `lg$f` | `ScaffoldWalk$TowerMode` | `EnumSetting<ScaffoldWalk.f> towerMode` — id `tower-mode`, label `Tower Mode`; `HYPIXEL`, `NCP`, each with an `mf` tower helper. |

### PingSpoof (`il`)

| Obf | New | Evidence |
|---|---|---|
| `il$a` | `PingSpoof$PacketType` | `MultiSelectSetting<PingSpoof.a> delayedPackets` — id `delayed-packets`, label `Delayed packets`; `KEEPALIVE`, `TRANSACTION`, `VELOCITY`, `TELEPORT`, `ENTITIES`, `ENTITIES_STATUS`, `CHUNK`, `GAME_STATE`; each constant is matched against packet classes in the delay predicate. |

### PacketSniffer (`ik`)

| Obf | New | Evidence |
|---|---|---|
| `ik$a` | `PacketSniffer$PacketType` | `MultiSelectSetting<PacketSniffer.a> sniffedPackets` — id `sniffed-packets`, label `Sniffed packet-types`; same eight packet categories as PingSpoof. |
| `ik$b` | `PacketSniffer$PrintMethod` | `MultiSelectSetting<PacketSniffer.b> printMethods` — id `print-methods`, label `Print method`; `GAME_CHAT("Game chat")`, `CONSOLE("Console")`. |

### NoSlowDown (`jc`)

| Obf | New | Evidence |
|---|---|---|
| `jc$a` | `NoSlowDown$Mode` | `ModeSetting<NoSlowDown.a> bypassMode` — id `bypass-mode`, label `Bypass Mode`; `VANILLA`, `NCP`, `UPDATED_NCP("Updated NCP")`, `WATCHDOG`, `SPOOF`, `INVALID`; `yj<Module>` mode contract. |
| `jc$b` | `NoSlowDown$Feature` | `MultiSelectSetting<NoSlowDown.b> features` — id `features`, label `Features`; `SWORDS`, `CONSUMABLE`, `BOW`, `SNEAKING`, `SPRINTING`, `BLOCKS`. |

### NoFall (`ld`)

| Obf | New | Evidence |
|---|---|---|
| `ld$a` | `NoFall$Mode` | `ModeSetting<NoFall.a> mode` — id `mode`, label `Mode`; `VANILLA`, `FLAG`, `VERUS`, `BLINK`, `COLLISION`, `WATCHDOG`; `yj<Module>` mode contract. |

### ThePit (`lj`)

| Obf | New | Evidence |
|---|---|---|
| `lj$a` | `ThePit$ExpressionParser` | `new ThePit.a(var8).ja()` where `var8` is the `Solve: ...` arithmetic expression from a `QUICK MATHS` chat message; recursive-descent methods for `+`, `-`, `*`, `/`, parentheses and exponent; throws `"Division by zero"`, `"Missing ')'"`, `"Unexpected end"`. |

### Animations (`mp`)

| Obf | New | Evidence |
|---|---|---|
| `mp$a` | `Animations$Mode` | `EnumSetting<Animations.a> mode` — id `mode`, label `Mode`; `V1_8("1.8")`, `V1_7("1.7")`, `SLIDE`, `XIV`, `EXHIBITION`, `OLD_EXHIBITION("Old Exhibition")`, `WINGY`. |

### AntiBot (`gp`)

| Obf | New | Evidence |
|---|---|---|
| `gp$a` | `AntiBot$PingMode` | `EnumSetting<AntiBot.a> pingMode` — id `ping-mode`, label `Ping mode`; `NORMAL("Normal")`, `INVERTED("Inverted")`; the bot check flips between them. |
| `gp$b` | `AntiBot$Verification` | `MultiSelectSetting<AntiBot.b> verifications` — id `verifications`, label `Verifications`; `PING("Ping check")`, `SOUND("Sound check")`, `SWING("Require Swing")`, `MOVEMENT("Check Movements")`, `TICKS_EXISTED("Ticks existed")`, `ARMOR("Armor")`. |

### TargetHud (`ne`)

| Obf | New | Evidence |
|---|---|---|
| `ne$a` | `TargetHud$Design` | `EnumSetting<TargetHud.a> design` — id `design`, label `Design`; `MOON("Moon")`, `BASIC("Basic")`, each with a `Low` target-hud renderer. |

### Timer (`lk`)

| Obf | New | Evidence |
|---|---|---|
| `lk$a` | `Timer$Mode` | `ModeSetting<Timer.a> mode` — id `mode`, label `Mode`; `NORMAL("Normal")`, `BALANCE("Balance")`; `yj<Module>` mode contract. |

### AntiVoid (`iy`)

| Obf | New | Evidence |
|---|---|---|
| `iy$a` | `AntiVoid$Mode` | `ModeSetting<AntiVoid.a> mode` — id `mode`, label `Mode`; `POSITION`, `PACKET`, `WATCHDOG`, `BOOST`; `yj<Module>` mode contract. |

### Pointers (`na`)

| Obf | New | Evidence |
|---|---|---|
| `na$a` | `Pointers$TargetType` | `MultiSelectSetting<Pointers.a> targets` — id `targets`, label `Targets`; `PLAYER("Players")`, `ANIMAL("Animals")`, `MOB("Mobs")`, `INVISIBLE("Invisibles")`. |

### LongJump (`ja`)

| Obf | New | Evidence |
|---|---|---|
| `ja$a` | `LongJump$Mode` | `ModeSetting<LongJump.a> mode` — id `mode`, label `Mode`; `VANILLA("Vanilla")`, `VULCAN("Vulcan")`; `yj<Module>` mode contract. |

### Spider (`jf`)

| Obf | New | Evidence |
|---|---|---|
| `jf$a` | `Spider$Mode` | `ModeSetting<Spider.a> mode` — id `mode`, label `Mode`; `VULCAN("Vulcan")`; `yj<Module>` mode contract. |

### Criticals (`gr`)

| Obf | New | Evidence |
|---|---|---|
| `gr$a` | `Criticals$Mode` | `ModeSetting<Criticals.a> mode` — id `mode`, label `Mode`; `VULCAN`, `VERUS`, `NCP`; `yj<Module>` mode contract. |

### WTap (`gx`)

| Obf | New | Evidence |
|---|---|---|
| `gx$a` | `WTap$TapTiming` | `EnumSetting<WTap.a> tapTiming` — id `tap-timing`, label `Tap timing`; `HURT_TIME("Hurt-time")`, `PAST_ATTACK("Past attack")`. |
| `gx$b` | `WTap$Mode` | `ModeSetting<WTap.b> mode` — id `mode`, label `Mode`; `BLATANT("Blatant")`, `LEGIT("Legit")`; `yj<Module>` mode contract. |

### Nametags (`mz`)

| Obf | New | Evidence |
|---|---|---|
| `mz$a` | `Nametags$TargetType` | `MultiSelectSetting<Nametags.a> targets` — id `targets`, label `Targets`; `PLAYER("Players")`, `SELF("Self")`, `ANIMAL("Animals")`, `MOB("Mobs")`, `INVISIBLE("Invisibles")`. |

### ModelModifier (`my`)

| Obf | New | Evidence |
|---|---|---|
| `my$a` | `ModelModifier$Modifier` | `MultiSelectSetting<ModelModifier.a> selfModifiers` (id `self-modifiers`) and `otherModifiers` (id `other-modifiers`); `BABY("Baby")`, `RIDING("Riding")`, `HIDE_ARMOR("Hide armor")`; used for `isChild`/riding/hide-armor model changes. |

### Step (`jh`)

| Obf | New | Evidence |
|---|---|---|
| `jh$a` | `Step$Mode` | `ModeSetting<Step.a> mode` — id `mode`, label `Mode`; `WATCHDOG("Watchdog")`, `NCP`; `yj<Module>` mode contract. |

### Phase (`lf`)

| Obf | New | Evidence |
|---|---|---|
| `lf$a` | `Phase$Mode` | `ModeSetting<Phase.a> mode` — id `mode`, label `Mode`; `REWOUND("Rewound")`; `yj<Module>` mode contract. |

## Skipped / uncertain

| Obf | Current | Why left obfuscated |
|---|---|---|
| `mu$b` | `ESP$b` | Enum with `NORMAL("Normal")`, `STATIC("Static")`, but no reference anywhere in `src-renamed` (`ESP.b` occurs 0 times; the only `Lmu$b;` descriptor is its own fields/methods). It is dead/unwired, so its intended role (possibly an old color type) cannot be proven. |
| `jc$1` | `NoSlowDown$1` | Synthetic `$SwitchMap` holder for an enum switch: only field `int[] jg` and `<clinit>`. No semantic name. |
| `gq$1` | `AutoClicker$1` | Same synthetic switch-map pattern: only `int[] eN` and `<clinit>`. No semantic name. |

`mapping-merged.json` still contains the mechanical names for these three
(`ESP$b`, and no entry for the `$1` classes); this map intentionally omits
them so a later merge does not invent a role.

## Modules with no inner classes (31)

`jg` Sprint, `mq` Camera, `ky` ChestStealer, `le` NoRotate, `mt`
CustomMinecraft, `la` GuiMove, `lc` MiddleClickFriends, `kz` FastPlace, `nf`
TimeChanger, `kw` AutoTool, `nc` RichPresence, `nb` RenderProfiler, `gu` Reach,
`gs` HitBox, `ji` TargetStrafe, `kt` AntiResourceExploit, `lh`
SessionInformation, `mv` FullBright, `gv` Teams, `mr` Capes, `jb` NoJumpDelay,
`jd` SafeWalk, `kv` AutoRespawn, `kr` AntiBlind, `ku` AutoPlay, `mw` Glint,
`ng` Trajectories, `li` SpeedMine, `ks` AntiFireball, `nd` StorageEsp, `kx`
BedBreaker. Their absence was checked against `features/moon.jsonl` (no
`<outer>$*` entries).

## Validation

- Every key exists in `features/moon.jsonl`.
- Every target uses the outer name from `maps/modules.json`
  (`gt$a` → `KillAura$AutoBlockMode`, etc.).
- 64 unique targets; no collision with any target already in
  `mapping-merged.json`.
- Counts re-checked from `features/moon.jsonl`: 33 modules / 67 inners, 64
  mapped + 3 skipped.
