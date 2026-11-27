# GUI / HUD / rendering — Moon Client 4.1.0

All names are in the default package (no package prefix). Everything below was read from
`src/` only; `src/` was not modified. Confidence is about the *identity* of the class;
descriptive names (e.g. `GameBlur`) are inferred from behaviour, not from a preserved string.

## Click GUI

| Obf | Name | Evidence |
|---|---|---|
| `aac` | `ClickGuiScreen` | `extends anp` (GuiScreen). Fields `ms QY`, `aaf QZ`, `abb Rl`, `aab QA`, `aad Qz`, `aae Qy`; 145 px category columns; search bar strings `"Search modules"`, `"Search client settings"`, `"Press a key   |   Del: unbind   |   Esc: cancel"`, `"Ctrl+F"`, `"Client settings"`; wraps whole draw in `QZ.b(() -> ...)` and applies `QA.j(alpha, blurStrength)` / `Qz.bx(alpha)`. `ms.dW()` does `new aac(); init()`. |
| `aaf` | `ClickGuiLayer` | Strings `"ClickGUI layer redraw"`, `"ClickGUI layer composite"`, `"ClickGUI layer redraws"`. Caches GUI into private `bcr RD` and replays at monitor rate (`qf.tc()`); `ti()` is read by `nn.pF()` to clamp FPS while a layer is being rendered. Sibling of `nn` (`HudLayer`). |
| `aab` | `GameBlur` | `new vc(0,0)` (KawaseBlur); samples the main framebuffer (`var3.IJ()`) and blits a blurred copy with alpha. Called only from `aac.c()` when the ClickGUI "Blur Game" setting (`ms.kP()`) is on; strength = `ms.kQ()`. |
| `aad` | `GameGrayscale` | Copies the screen (`glCopyTexSubImage2D`) and runs shader `sk.GRAYSCALE`; blends by `min(1, alpha)`. Called from `aac.c()` when "Grayscale Game" (`ms.kO()`) is on. |
| `aae` | `ClickGuiBlur` | Three passes: `Ay()` starts capturing the GUI into a depth framebuffer, `by(radius)` blurs it (`vc.a(..., radius, 2.5F)`) and composites fullscreen (used for the BLUR open/close animation, `8 * sqrt(1 - alpha)`), `a(texture, Runnable)` renders GUI shapes into a mask and calls `vc.k(texture, mask)` = "Masked blur composite". Holds `bcr Rw/Rx`. |
| `abw` | `GuiComponent` | Base: `x/y/width/height`, previous bounds `Yw..Yz`, two booleans, `nl aH()` (effects), `Dz()` → `bg.pr()` (blur enabled). Only subclass is `abv`. |
| `abv` | `Panel` | Abstract draggable header panel: icon/title (`icon()`, `title()` `@Override` from subclass), header badge record `abv.a(icon,text,bg,fg,interactive)`, 28 px header, collapse (`13.0F` radii), scroll bar, drag clamping, `"Drag to move   |   Right-click to ..."` tooltip, `bk()` = `zc.zm().zL().ci()` (accent). |
| `abu` | `CategoryPanel` | `extends abv`; ctor `(gk category, x, y, w, h)`; builds `aal` rows from `ModuleManager.a(gk)`; header badge `"enabled/total"`; "No matches" text; `bQ(query)` filters rows. |
| `abb` | `PageManager` | Owns `List<abw>` category panels + `List<abf>` pages, adds `abg` (Configs) and `abi` (Scripts) pages plus one `abj` per `zi` section; `b(abd)` opens a page, `Bl()` returns to modules, `i(w,h,top)` lays pages out in columns (pattern table `US`). |
| `abd` | `SearchResult` | `record abd(String title, String icon, abf panel, boolean carryQuery)` — returned by every `abf.bR(query)`; `carryQuery` = keep the typed query when navigating. |
| `abf` | `Page` | Abstract `extends abv`; fixed width 140; title/icon/description supplied by ctor; search helpers `bQ/bL`; `bR(String)` abstract; `Bo()`, `Bn()`, `aG(int)`. |
| `abh` | `ListPage` | Abstract `extends abf`, generic `<T>` list page: rows, per-row action buttons (`acb`), confirmation timers (3000/450 ms), empty-state strings `BJ()/BK()`, tooltips. |
| `abg` | `ConfigsPage` | `extends abh<db>`; `super(..., "Configs", "\ue2c7", "Save and load your modules, binds and theme")`; buttons Load/Overwrite/Delete/Save, `"Active config"`, `dc` = config manager. |
| `abi` | `ScriptsPage` | `extends abh<vo>`; `"Scripts"`, `"\ue86f"`, `"Load, unload and reload Lua scripts"`; `"Reload all"`, `"Drop .lua files into the folder"`. |
| `abj` | `ModuleSettingsPage` | `extends abf implements aak`; one page per `zi` (module/section): builds `aas` rows from `module.yB()`, headings/hairlines, `"Accent"` preview, reset-defaults badge (`"Reset?"`, `"Click again to restore every ... setting"`). |
| `abm` | `Overlay` | Interface `init() / C(mouseX,mouseY) / b(mouse,button) / l(mouse,button) / a(char,key)`; `aac.Re` field, `aac.a(abm)` sets/clears it. Implemented by `abn` and `abl`. |
| `abn` | `ModernOverlay` | `implements abm`; draws a 200 px centred card with title/description and closes by `ms.kL().a((abm)null)`. Built from `abo`. |
| `abo` | `ModernOverlayConfiguration` | Lombok `toString()` literally returns `"ModernOverlayConfiguration.ModernOverlayConfigurationBuilder(...)"`; builder fields `title, description, x, y, clickGuiScreen, content, buttons`. |
| `abo$a` | `ModernOverlayConfiguration$ModernOverlayConfigurationBuilder` | Same string. |
| `abp` | `ModernOverlayContent` | Abstract content widget used by `abn` (`init/C/b/l/a`, x/y/w/h, `aac` back-ref). |
| `abq` | `ModernOverlayButton` | `"Close"` button (and friends) with `abr` style + `Consumer<Void>` action. |
| `abr` | `ModernOverlayButtonStyle` | `enum abr { SUCCESS, ERROR, DEFAULT }`. |
| `abx` | `Tooltip` | Abstract tooltip: `C(mouseX,mouseY)` → static `a(title, subtitle, x, y, screenW)` draws a 4 px rounded box with title 7.25 px / subtitle 6 px; abstract `Ax()` visibility, `Aw()` subtitle. |
| `aby` | `TooltipRequest` | `record`-like holder `(abx, mouseX, mouseY)`; `zO()` finally calls `abx.C`. Queued in `aac.Rd` and drawn last so it is on top. |
| `abz` | `ModuleTooltip` | `extends abx`; text `"Right-click: settings   |   Middle-click: bind"`; visibility = module expanded. |
| `aca` | `SettingTooltip` | `extends abx`; description from `aas.AU().yx()`. |
| `aal` | `ModuleButton` | Module row: `module()`, 23 px height, per-setting `aas` list, bind string (`"..."`), toggle animation, `abz` tooltip. |
| `aas` | `SettingComponent` | Abstract base for all setting widgets (13 subclasses: `aam..aba`); holds the `yk` setting, expand arrow (`\ue887`), `aca` tooltip. |
| `acb` | `Button` | Text/icon button with enabled flag and `acb.a` style; used for Load/Overwrite/Delete/Save/Done/Reset. |
| `acb$a` | `Button$Style` | `enum { PRIMARY, SECONDARY, GHOST, DANGER }`. |
| `abe` | `GuiUtil` | Static GUI helpers: text wrapping `a(un, text, size, width, maxLines)`, `c/d` centred text, relative time, notify (`pc.SUCCESS/ERROR`), open-file thread `"Moon File Opener"`. |
| `abk` | `ItemIconRenderer` | Draws `ze` item icons from the block/item atlas (`azw`, `azs`, quads, tint); used by the inventory-layout overlay. |
| `aai` | `GuiColors` | All GUI constants (`-15066598` bg, `-870704614`, `-1`, `-6052957`, `-9539986`, `-12763843`, `419430399`, `486539263`, ...) plus `d(a,b,t)` colour lerp and `a(argb, alpha)`. |
| `aah` | `TextUtil` | Vertical text centring using MSDF glyph bounds (`ut`, `uv`, `uz`); used by `aac`, `aal`, `abv`, `abx`, `acb`. |
| `aag` | `ClickGuiState` | Static ClickGUI state: `RF` = UI scale (`ms.kg()`), `Az()/AA()` = screen size / scale, `RE` = "render without scissor", `RH` = text input focused (read by GuiMove `la`), `RI` = current search query. |
| `acx` | `StencilUtil` | `glStencilFunc/Op`, `GL_STENCIL_TEST` (2960) begin/end helpers `aB/aC/Ev`. |
| `abl` | `InventoryLayoutOverlay` | `implements abm`; editor titled `"Inventory layout"`, `"Where items get sorted to and picked from"`, Reset/Done, drags `ze` items into 36 slots. |

## HUD

`ag.java` lines 113-138 build the HUD: `or` is added first to `mx.tA` (HUD components) and
`mx.tz` receives `oq`; `ou`, `ot`, `os` are also `tA` components.

| Obf | Name | Evidence |
|---|---|---|
| `mx` | `HUD` | Registered `new mx("HUD", "HUD", "Draws a heads up display", gk.VISUAL)`; 62 settings; profiler sections `"HUD rebuild"`, `"HUD components"`; owns `List<ol> tz`, `List<oo> tA`, `or pA`. |
| `ol` | `DraggableComponent` | Abstract HUD element base: id + `mx` owner, x/y/w/h, JSON persistence to `<hud>/<id>.json` via `om`, abstract render passes `e/f/g/h(qg)`, `qJ()`, `qK()` (properties `on`), `qL()` (visible). |
| `on` | `DraggableComponentProperties` | Lombok `toString()` = `"DraggableComponentProperties.DraggableComponentPropertiesBuilder(disableBackground, disableTitle, title)"`. |
| `on$a` | `DraggableComponentProperties$DraggableComponentPropertiesBuilder` | Same string. |
| `om` | `DraggableComponentData` | `toString()` = `"DraggableComponentData(x=, y=)"`, `@SerializedName("x"/"y")`, used for the per-element JSON file. |
| `oo` | `HudComponent` | Interface for non-draggable HUD renderers: `e/f/g/h(qg)` + `qJ()`, default `a(index, mx, mx.e, color1, color2)` colour-mode helper. Implemented by `or`, `ou`, `ot`, `os`. |
| `op` | `HudColors` | Resolves HUD colour mode from `mx` settings (`nl/nm/nn/nk/no`): `qV()` primary, `qW()` secondary, `qX()` mode, `qY()` fade offset, `L(offset)` animated colour. |
| `or` | `HudModuleList` | Module arraylist: keeps `CopyOnWriteArrayList<gj>`, sorts by rendered width, gradient/pulsing/individual colours, sidebars (LEFT/RIGHT/OUTLINE), shadow/blur, `bottom` used by `GuiIngame`. `mx.ov()` returns it. |
| `ou` | `HudWatermark` | `cef("logo.png")` texture (68x68), modes TEXT / LOGO / INFORMATIVE; informative line built as `{"moon", hash, user, server, "<fps> fps"}` with icons `\ue86f \ue7fd \ue157 \ue8e5`. |
| `ot` | `HudPotionEffects` | `cef("textures/gui/container/inventory.png")`, reads active `byr` effects, draws icon (atlas 18x18 at y=198) + `name amplifier (duration)`. |
| `os` | `HudInfo` | Builds `"FPS§7: §f..."`, `"BPS§7: §f..."`, `"§74.1.0 - <hash> §7- <user>"`. |
| `oq` | `PitEventTracker` | id `"pit-event-tracker"`, title `"Pit Events"`, icon `\ue878`, `"LIVE"`/`"Major"` labels, event colour map (`quickmaths`, `ragepit`, `koth`, ...); modern + legacy render paths. |
| `ov` | `HudElementDragger` | `@Subscribe b(fm)`: on mouse-down over an `ol` inside `amb` starts dragging (`x - mouse`, `y - mouse`), writes back to the element and invalidates HUD shadow/blur. |

## Rendering / engine (confirmed against Minecraft 1.8.9 MCP shapes)

| Obf | Name | Evidence |
|---|---|---|
| `anp` | `GuiScreen` | fields `mc`, `itemRender`, `width/height`, `buttonList`, `fontRendererObj`; `be()/bf()/a(int,int,float)/b/l/a(char,int)/zY()`. |
| `alx` | `FontRenderer` | `charWidth[256]`, `FONT_HEIGHT`, `glyphWidth[65536]`, `unicodeFlag/bidiFlag`, `cH(String)` width, `a(String,x,y,color)` draw. |
| `axc` | `RenderItem` | `itemModelMesher`, `modelManager`, `zLevel`, glint texture `textures/misc/enchanted_item_glint.png`, `mw glint`. |
| `bcr` | `Framebuffer` | `framebufferObject/Texture`, `depthBufferTexture`, `framebufferWidth/Height`, `framebufferColor`, `aH(w,h)` resize. |
| `cbv` | `Vec3` | **Not Color** (CONTEXT.md is wrong). `extends ces` (Vec3i); ctors `(double,double,double)`, `(bhg Entity)`, `(BlockPos)`; static `aIt = (0,0,0)`; owns Vec3's packed `hashCode`. Used as a vector by particles (`bur.aDw`) and particles/render code. |
| `acm` | `Color` | `extends java.awt.Color`; helper mutators `Eb()` (darker), `cs(float)` (alpha), `ct/cu`, `aV`. This is the client's colour wrapper. |
| `adc` | `Animation` | duration + `adb` easing; `cw(target)`, `a(from,to,state)`, `EE()` value, `EB()` finished, `EH()` force-finish; switch over easing functions. |
| `adb` | `Easing` | `enum { QUINT_SIN, EASE_IN_SINE_OUT, LINEAR, EASE_OUT_CIRC, TEST, EASE_OUT_ELASTIC, EASE_OUT_BACK, EASE_OUT_EXPO, EASE_IN_BACK, EASE_IN_OUT_BACK, EASE_IN_OUT_CUBIC }`. |
| `ada` | `SmoothAnimation` | Frame-rate-normalised lerp (`d(target, speed)`, `Ey()`, `bK(value)`), `Ex()` = `60 / max(fps,60)`. |
| `auk` | `OpenGlHelper` | GL shader/VBO/FBO wrappers (`glCreateShader`, `glCreateProgram`, `glUniform*`, `glGenBuffers`, `Sx()/dl()` framebuffers) + texture-unit constants; `Sz()` = framebuffers supported. |
| `aud` | `GlStateManager` | alpha test, blend (`n(770,771,1,0)`), depth/colour masks, `df(bindTexture)`, matrix push/pop, clear helpers. |
| `qf` | `RefreshRate` | Reads the GLFW monitor video mode (`glfwGetVideoMode(...).refreshRate()`), `ta()` refresh, `tc()` nanos per frame. |
| `pr` | `RenderProfiler` | Global profiler: `av(name)` GPU section, `au(name)` CPU section, counters `aw(name)`, `H(frames)` snapshot, frame ring buffer of 240. Module `nb` = RenderProfiler. |
| `pm` | `ProfilerSection` | `(String name, boolean gpu)`; `name()`, `sq()` (gpu), `sr()` scoped start. |
| `pq` | `ProfilerCounter` | Named counter with unit enum `COUNT/PIXELS/BYTES`; `ss()`. |
| `aun` | `RenderGlobal` | `displayListEntitiesDirty`, `renderOverlayDamaged/Eyes`, `damagedBlocks`, `setTileEntities`, `destroyBlockIcons[10]`, static `moon_phases/clouds/end_sky` textures set from `ag`. |
| `qd` | `RenderTransform` | Static GUI transform stack: scale x/y/z (`e/f`), translation, alpha (`X`), reset helpers (`sI/sJ/sK/sL`); consumed by `sg`/`vg` when building uniforms. |

### Shader / post-processing pipeline

| Obf | Name | Evidence |
|---|---|---|
| `qg` | `RenderTask` | logger `"engine/task"`; `render()` dispatches through `vk.e(sg)`; "Cannot render a task twice at once!". |
| `qh` | `RenderTaskBuilder` | `tf()` factory; `.b(sk).b(font).tj().tk().tl().tm()`, counter `"Render tasks built"`. |
| `sg` | `ShaderDispatcher` | logger `"engine/task/dispatcher"`, uniform `matrix.modelview/projection`, owns `vi shader`, abstract `uJ()` returns `sh`. |
| `sh` | `ShaderDefinition` | Builder (`uZ()`) of program/vertex/fragment names + `Class<? extends sj>` + mode (`aI/aJ/aK/.../vg()`). |
| `sk` | `ShaderType` | `enum { RECTANGLE, TRIANGLE, ROUNDED_RECTANGLE, OUTLINE_ROUNDED_RECTANGLE, STEPPED_SHAPE, TEXTURE, TEXTURE_COL, TEXTURE_ROUND, GRADIENT, WORLD, KAWASE_UP/DOWN/FOG/STENCIL, SDF_SHADOW, GLOW_*, BLOOM_*, ENTITY_OUTLINE, JUMP_FLOOD_OUTLINE(_BASE), MSDF, SMOOTHING, GRAYSCALE }`. |
| `si` | `ShaderRegistry` | Maps every `sk` to a dispatcher instance (`RECTANGLE → ts`, `GRAYSCALE → th`, ...). |
| `tl` | `KawaseDispatcher` | Abstract `sg` with `kawase.texture/offset/texelSize/alpha` uniforms. |
| `th` | `GrayscaleShader` | `extends tl`, builds programs `"kawase"`, `"kawase_down"`, `"grayscale"`; registered for `sk.GRAYSCALE`. |
| `vc` | `KawaseBlur` | Sections `"Kawase blur"`, `"Kawase pyramid"`, `"Masked blur composite"`; pyramid down/up over `bcr[]`. |
| `vd` | `KawasePass` | Builder for one `sk.KAWASE_DOWN/UP` pass (`as(texture).b(target).bi(offset)`), counter `"Kawase passes"`. |
| `ve` | `FramebufferBlit` | Draws a fullscreen textured quad (`a(texture, ...)` / `b(...)` with ortho matrices). |
| `vk` | `SdfShadow` | Sections `"SDF shadow"`, `"SDF accumulate"`, `"SDF cutout"`; `ACCUMULATE/CUTOUT` dispatch selection. |
| `nj` | `RenderLayer` | `abstract void pn()` (+ `pl()`); base of framebuffer layer caches. |
| `nn` | `HudLayer` | Sections `"HUD layer"`, `"HUD layer redraw"`, `"HUD layer composite"`, `"HUD direct draw"`; setting `zf.zC()`; `pF()` clamps FPS while `aaf.ti()`. |
| `ni` | `BlurRenderer` | Sections `"Blur"`, `"Blur depth copy"`, `"Blur mask"`, `"Fog blur"`, `"Blur composite"`; thread `"Moon Effect Ticking"`; uses `vc`. Backs `zf` "Blur". |
| `np` | `ShadowRenderer` | Sections `"Shadow"`, `"Shadow composite"`; radius/strength, 1 s fps counter; redraw callback publishes `dk(true)` (or calls `aac.d(dk)`). Backs `zf` "Shadow". |

### Theme / settings used by the GUI

| Obf | Name | Evidence |
|---|---|---|
| `zb` | `GlobalSettings` (already in `commands.json`) | Owns `zj theme`, `zf effects`, `zg general`, `zh inventory`; `sections()`/`appearanceSections()`; persists `settings.json` + `modules.json`; `zk()` save. |
| `zi` | `SettingsSection` | `extends yl` (SettingContainer); id/displayName/description/icon + defaults; each becomes an `abj` page in the ClickGUI sidebar (`abb` ctor). Name kept in sync with `commands.json`. |
| `zc` | `Settings` | Static facade: `zs()` → `zb` (`GlobalSettings`), `zm()` → `zj`, `zn()` → `zf`, `zo()` → `zg`, `zp()` → `zh`. |
| `zj` | `ThemeSection` | Section `"theme"`, `"Theme"`, `"Accent color used by menus, buttons and notifications"`; `accent` setting default `-16744453`; `zK()` = accent. |
| `zf` | `EffectsSection` | Section `"effects"`, `"Post processing used by the HUD and menus"`; blur, blur iterations/offset, shadow radius/alpha, HUD layer. |
| `zg` | `GeneralSection` | Section `"general"`, `"How configs are applied"`. |
| `zh` | `InventorySection` | Section `"inventory"`, item layout (`ze`). |
| `nl` | `EffectsManager` | `new nl(zf)`; profiler `"Effects"`, `"Pre-blur hooks"`, `"ESP"`; `pv()` BlurRenderer, `pw()` ShadowRenderer, `px()` HudLayer; publishes pre-blur `dj` and calls `aac.c(dj)` so the ClickGUI draws its background effects. |

## Uncertain / deliberately excluded

- **`acw`** — listed in scope but is **not GUI**. `acw.a(adg from, adg to)` snaps a point to the
  mouse-sensitivity grid (`acg.DR()` = `(sens*0.6+0.2)^3*8`, 0.15 steps). Only caller is `lv`, a
  rotation-smoothing holder (`oP/oQ/oR`, "move toward target with max delta") that is never
  instantiated in `src/`. Likely `SensitivityFix`/GCD helper; no evidence for the real name → excluded.
- `aab`/`aad`/`aae`: semantics are certain (blur game / grayscale game / masked+transition GUI
  blur) but the names are descriptive. `aaf`'s strings are the only literal names in this cluster.
- `aag`, `aai`, `aah`, `abe`, `abk`: behaviour is certain (GUI state, colours, text metrics,
  GUI utils, item icon draw) but names are inferred.
- `zb`/`zc` could be named differently in the original; `zb` is kept as `GlobalSettings`
  (existing `commands.json`) and `zc` is named `Settings` for its role (static accessor).
- `zj`/`zf`/`zg`/`zh`/`zi` are named to match the existing `commands.json`
  (`ThemeSection`, `EffectsSection`, `GeneralSection`, `InventorySection`, `SettingsSection`);
  `zb` is already `GlobalSettings` there. `zc` is only a static accessor facade.
- `th`: registered for `sk.GRAYSCALE` but also loads the kawase programs; `GrayscaleShader` is
  the closest fit.
- `abw` vs `aaj`: two unrelated component bases exist. `abw` (x/y/w/h + prev bounds + `nl`) is the
  panel base used by `abv`; `aaj` (x/y/w/h + `ms`) is the row base for `aal`/`aas` and was left
  unmapped to avoid a guessed duplicate name.
- `amb` (used by `ov`, `os`, `ot`) is **GuiChat** (`inputField`, `historyBuffer`, `sentHistoryCursor`,
  `foundPlayerNames`, chat `.` command preview), so the HUD dragger is active while chat is open.
  Worth double-checking against the real HUD-edit entry point.
- `abc` (`ExpandAnimation`-like: from/to/delay/duration/`8.0F` under/overshoot) left unmapped.
- `se` is a second framebuffer implementation (format param, `Eb/Ec` textures) distinct from
  `bcr`; probably `RenderTarget`/`SimpleFramebuffer` — left unmapped.
- `acv` (`ScaledResolution` holder, `Eu()`), `aon` (`ScaledResolution`), `aly` (`Gui`),
  `alz` (`GuiButton`), `amq` (`GuiIngame`) left for the Minecraft-core pass.
