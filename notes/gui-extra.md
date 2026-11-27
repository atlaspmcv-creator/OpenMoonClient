# GUI / HUD / render — extra mappings (Moon Client 4.1.0)

Companion to `notes/gui.md`. Scope: previously unmapped root-package classes reached from the
named ClickGUI/HUD/render classes (`aac`, `aaf`, `mx`, `or`, `ou`, `ot`, `os`, `oq`, `ov`,
`ab*` panels/pages/tooltips/widgets, `qg`/`sg`/`sk`/`vc`/`vk`/`alx`/`aud`/`bcr`).
`src/` was not modified; `src-renamed/` was only read.

Method: descriptor graph over `features/moon.jsonl` seeded from the mapped GUI/render classes,
then source/bytecode inspection of every candidate. Names marked *(literal)* are preserved in a
string in the class itself; others are descriptive roles backed by the evidence listed.

## ClickGUI setting widgets (`aas` subclasses)

`aat.a(aak, yk, ...)` is a factory switching on `SettingType` and constructing exactly one widget
per setting class. That switch, plus each widget's constructor parameter type, is the evidence
for the whole family.

| Obf | Name | Evidence |
|---|---|---|
| `aam` | `BezierSettingWidget` | ctor `(aak, yo, ...)` = `BezierSetting`; strings `"Curve Editor"`, `"Click and drag the points to edit the curve"`. |
| `aan` | `BooleanSettingWidget` | ctor `(aak, yp, ...)` = `BooleanSetting`; toggle `adc(200L, EASE_IN_OUT_CUBIC)`; `aat` case `BOOLEAN`. |
| `aao` | `ButtonSettingWidget` | ctor `(aak, yq, ...)` = `ButtonSetting`; `aat` case `BUTTON`. |
| `aap` | `ColorSettingWidget` | ctor `(aak, yr, ...)` = `ColorSetting`; `String.format("%06X")`, eyedropper/copy icons `\ue14d \ue14f \ue5ca`. |
| `aaq` | `InventoryLayoutSettingWidget` | ctor `(aak, yw, ...)` = `InventoryLayoutSetting`; `"Edit layout"`, `"Hotbar"`, `" more in the inventory"`. |
| `aar` | `ModularListSettingWidget` | ctor `(aak, yy, ...)` = `ModularListSetting`; per-entry expand animations, `"Settings"`; `aat` case `MODULAR_LIST`. |
| `aat` | `SettingWidgetFactory` | static `aas a(aak, yk, float,float,float)`: `switch (setting.yu())` → all 13 widgets, attaches `aca` tooltip and calls `init()`. |
| `aau` | `StringSettingWidget` | ctor `(aak, za, ...)` = `StringSetting`; `a(char,int)` text input, `AD()` focus. |
| `aav` | `SettingGroupWidget` | ctor `(aak, yu, ...)` = `SettingGroup`; `implements aak`, child `List<aas>`, `init()` builds rows, expand state. |
| `aaw` | `EnumSettingWidget` | ctor `(aak, ys<?>, ...)` = `EnumSetting`; dropdown with per-row animations. |
| `aax` | `ModeSettingWidget` | ctor `(aak, yx<?>, ...)` = `ModeSetting`; `aat` case `MODE`. |
| `aay` | `MultiSelectSettingWidget` | ctor `(aak, yz<?>, ...)` = `MultiSelectSetting`; `"None selected"`, `"..."`, checkbox list. |
| `aaz` | `FloatSettingWidget` | ctor `(aak, yt, ...)` = `FloatSetting`; drag slider, `dragging` flag. |
| `aba` | `IntegerSettingWidget` | ctor `(aak, yv, ...)` = `IntegerSetting`; drag slider, `dragging` flag. |

Note: `zr` is already `EnumSettingComponent` (the ImGui settings panel, `implements zn`), so the
custom ClickGUI widgets use the `*SettingWidget` suffix instead of reusing that target.

## ClickGUI inner classes

| Obf | Name | Evidence |
|---|---|---|
| `abv$a` | `Panel$HeaderBadge` | `public record a(String icon, String text, int background, int foreground, boolean interactive)`; `abv` draws it in the 28 px header. |
| `abh$a` | `ListPage$Badge` | `public record a(String text, int background, int foreground)`; returned by `abh.k(T)`, drawn as the right-hand pill (`var7.a(sq.a(...)); abe.c(... var27.text() ...)`). Implementations: "Active config", "Error", "N modules". |
| `abh$b` | `ListPage$Row` | private row cache: `ada VS/VT/VU` (hover/status/expand), `boolean St`, `float y`, `float VV` (expanded height). |
| `abh$c` | `ListPage$RowState` | `public enum c { NONE, ON, DANGER }`; abstract `l(T)` returns it; `DANGER` selects the red tint `-1750963`. |
| `abg$a` | `ConfigsPage$RowActions` | private holder of `acb` buttons `"Load"`, `"Overwrite"`, `"Delete"`; `ConfigsPage` keeps `Map<String, abg.a>`. |
| `abj$a` | `ModuleSettingsPage$Row` | private row: `aas Wp`, label `Wq`, inherited label `Wr`, `boolean Ws`; built from `aat.a(...)`. |
| `abj$b` | `ModuleSettingsPage$Section` | `private record b(abj.c type, float y, String text)`. |
| `abj$c` | `ModuleSettingsPage$SectionType` | `private enum c { LABEL, HAIRLINE, ACCENT_PREVIEW }`; drives the section renderer. |
| `or$a` | `HudModuleList$Entry` | `record a(gj module, float x, y, width, left, top, right, bottom)`; sorted module-list row snapshot. |

## ClickGUI / general UI helpers

| Obf | Name | Evidence |
|---|---|---|
| `acc` | `TextField` | Fields `text`, placeholder, icon, max length 32, focused/cursor; `e(char,int)` handles backspace (14), paste, `cbx` filter; `q(x,y,button)` + clear icon `\ue5cd`; `aw(boolean)` grabs LWJGL keyboard. Used by `abg`, `av`, `aw`. |
| `pc` | `NotificationType` | `enum { SUCCESS("\ue876"), ERROR("\ue5cd"), INFO("\ue7f4") }` with `icon()`; `oz` (`Notification`) field `pc AD` and `abe` notify use it. |
| `ze` | `InventoryItemType` *(literal)* | Builder `toString()` = `"InventoryItemType.IconLayer.IconLayerBuilder(sprite=...)"`; enum `SWORD/BOW/.../FOOD` with `Predicate<bru>`, `displayName`, `icon`, `matches(ItemStack)`. Used by `abk` (item icons) and `abl` (inventory layout). |
| `ze$a` | `InventoryItemType$IconLayer` *(literal)* | `record a(String sprite, int tint, boolean cube)`, `minecraft:` prefix check. |
| `ze$a$a` | `InventoryItemType$IconLayer$IconLayerBuilder` *(literal)* | builder with `sprite/tint/cube`; toString literal above. |
| `abc` | `ExpandAnimation` | Per-panel open/close animation: `Vg/Vh` from/to, delay `Vi`, duration `AE`, `8.0F`/`-6.0F` overshoot (`Bw`), `sZ()` value, `Bx()` done. `abv.Dd()` exposes it; `abb` drives `a(target, delay, duration)` and `bK(snap)`; `aac` uses `Dd().Bw()/sZ()`. |
| `cvb` | `BlendState` | Fields `enabled/srcFactor/dstFactor/srcFactorAlpha/dstFactorAlpha`; `toString()` = `"enabled: ..., src: ..., dst: ..., srcAlpha: ..., dstAlpha: ..."`; `Sm/Sl` enable/disable, `e(cvb)` copy; used by `aud`, `nq`, `vk`, `se` and font/blur code. |
| `nm` | `FrameLimiter` | `C(int fps)` sleeps/yields until `1e9/fps` elapsed; two 10-sample moving averages; spawns the `"LWJGL Timer"` thread on Windows. Instances live in blur/shadow/HUD renderers and `pa`. |
| `nm$a` | `FrameLimiter$Average` | 10-slot ring buffer `long[] wa`, `h(sample)`, `pD()` average, `pE()` 0.9 decay. |
| `nk` | `EffectBackdrop` | profiler section `"Effect backdrop"`; two `bcr` caches; calls `nl.pv().pq()` (blur) / `nl.pw()` (shadow), composites with `vc.k` and `vk.xO`+`ve.a` behind the GUI. |
| `pr$a` | `RenderProfiler$Scope` | `implements AutoCloseable`, only `close()`; returned by `pm.sr()` / `pr.c(pm)` and used in try-with-resources all over the render code. |
| `pq$a` | `ProfilerCounter$Unit` | `enum { COUNT, PIXELS, BYTES }`; `ProfilerCounter` field `unit`. |
| `sh$a` | `ShaderDefinition$Builder` | Builder for `sh`: `Class<?> allowed`, vertex/fragment/program names, mode, boolean; `vg()` builds, `toString()` = `"TaskDispatcherConfiguration.TaskDispatcherConfigurationBuilder(...)"`. Existing `sh` is mapped `ShaderDefinition`, so the inner keeps that prefix for a consistent inner/outer pair. |
| `vk$a` | `SdfShadow$Pass` | `enum { NONE, ACCUMULATE, CUTOUT }`; `SdfShadow` keeps `static vk.a KA` and dispatches `a(ACCUMULATE,...)` / `a(CUTOUT,...)`. |

## HUD / notification helpers

| Obf | Name | Evidence |
|---|---|---|
| `nq` | `BlurTransition` | Static transition snapshot/caching helper: profiler sections `"Blur transition"`, `"Transition capture"`, `"Transition composite"`, counters `"Transition captures"`, `"Transition cache hits"`; `A(progress)` cubic ease, `B(alpha)` gate; `a(nq.a/ns, ...)` captures a screen region into FBOs and blurs it. Used by `ow`/`ox`/`oy` (TargetHUD) and `pa` (notifications). |
| `ow` | `TargetHudRenderer` | `abstract` base: fields `ne Af` (TargetHud), `gt gq` (KillAura), `width/height`, `nq.a Ag`; abstract `render()/E(boolean)/ry()`; `rz()` picks the target entity, `a(...)` renders the rotating player model. `TargetHud$Design` (`ne$a`, already mapped) stores `MOON("Moon", new oy())` / `BASIC("Basic", new ox())`. |
| `ox` | `BasicTargetHudRenderer` | Constructed for `TargetHud$Design.BASIC("Basic")`; overrides `render/rD/E/ry`, animation fields `adc/ada`, draws the basic target card. |
| `oy` | `MoonTargetHudRenderer` | Constructed for `TargetHud$Design.MOON("Moon")`; overrides `render/rD/F/E/ry`, extra `rE()` progress; draws the Moon-style card. |
| `pa` | `NotificationRenderer` | profiler `"Notifications"` + `"Notification upload"`; starts the `"Moon Notification Ticker"` thread calling `nm.C(refreshRate)`; owns `List<pa.a>`, `pb` (`NotificationManager`), `nq` transitions, and draws `oz` notifications via `qg` tasks. |
| `pa$a` | `NotificationRenderer$Entry` | Per-notification batch: `oz AV`, float offset, long id, six `qg` render tasks (`AY..Bd`); `rU/rV` rebuild/dispose. |

## Font engine (MSDF + bitmap glue)

| Obf | Name | Evidence |
|---|---|---|
| `up` | `FontManager` | `Map<uq, un>`; `a(uq)` lookup, `b(uq)` unload, `d(un)` register, `e(un)`, `a(uq,uq)` replace; held by `MoonClient`. |
| `uq` | `FontType` | enum of client fonts: `ROBOTO_MEDIUM, INTER_MEDIUM, INTER_SEMI_BOLD, TAHOMA, VERDANA, SF, SF_UI, MATERIAL_ICONS, PRODUCT_SANS, VOLTE_SEMI_BOLD, MATERIAL_SYMBOLS_OUTLINED_REGULAR`; `renderingType()`, `path()`, `smoothness()`, `boldModifier()`, `baseWeight()`. |
| `un` | `Font` | `abstract` text renderer: `a(RenderTask, String, x,y,size,color,shadow,outline,alpha)`, `wC()` upload, `a(String,float)` width, `b(...)` height, `M(float)` line height, `a(String,maxWidth,size,reverse)` trimming with `§` codes; shadow = 8 black offsets. |
| `ut` | `MsdfFont` | `extends un`; ctor loads an MSDF font by name via `va`, draws glyphs through `sk.MSDF` and `sm`, exposes `smoothness/baseWeight`; only concrete `un`. |
| `uk` | `TextMetrics` | interface `aN(String)`, `aO(String)`, `wp()` (width/height/line-height). |
| `ur` | `CachedTextMetrics` | `implements uk`; two `ConcurrentHashMap<String,Float>` caches; sums glyph advances + kerning, handles `§`; returns line height from `uz.wR()`. |
| `va` | `MsdfFontProvider` *(profile tag)* | tag `engine/font/msdf/provider`; loads `/engine/font/msdf/<name>.json` (Gson → `uw`) and `<name>.png`, sets linear filtering; builds `vb`. |
| `vb` | `GlyphProvider` *(log text)* | tag `engine/font/msdf/provider`; `"Successfully created character provider cache for ..."`; `Map<Integer,us>` glyphs, kerning lookup, random glyph fallback per size bucket (`JA`). |
| `uw` | `FontData` | Gson `@SerializedName` root: `atlas` (`uu`), `metrics` (`uz`), `glyphs` (`List<ux>`), `kerning` (`List<uy>`). |
| `us` | `Glyph` | One glyph: kerning map, `ux` data, `uz` metrics, normalized atlas coords, `advance/size/lineHeight`; `a(...)` emits a `sm` quad. |
| `ux` | `GlyphData` | serialized glyph: `unicode`, `advance`, `plane`/`atlas` `uv` bounds. |
| `uy` | `KerningPair` | serialized kerning: `glyphOne`, `glyphTwo`, `advance`. |
| `uz` | `FontMetrics` | serialized `emSize/lineHeight/ascender/descender/underlineY/underlineThickness`. |
| `uu` | `FontAtlas` | serialized `type/distanceRange/size/width/height/yOrigin`. |
| `uv` | `Bounds` | `@SerializedName("left"/"top"/"right"/"bottom")` 4-float bounds; used by `ux` and `aah`. |
| `um` | `FontRenderContext` *(literal)* | `toString()` = `"FontRenderContext.FontRenderContextBuilder(characters=...)"`; parses `"0123456789abcdefklmnor"` colour/style codes from a `char[]`, owns `ul`. |
| `um$a` | `FontRenderContext$FontRenderContextBuilder` *(literal)* | builder (`a(char[])`, `an(color)`, `ah(bold)`, `wB()`). |
| `ul` | `FontColorState` *(literal)* | `toString()` = `"FontColorState(bold=...)"`; five booleans (obfuscated/bold/strikethrough/underline/italic), `si()` reset. |
| `su` | `QuadTextureTemplate` *(literal)* | `toString()` = `"QuadTextureTemplate.QuadTextureTemplateBuilder(topLeftX=...)"`; 12 floats (four corners + UVs) + tint; `implements sj`; used by `abk` to draw item sprites. |
| `su$a` | `QuadTextureTemplate$QuadTextureTemplateBuilder` *(literal)* | 12 fluent setters + `af(int)` tint. |
| `sm` | `GlyphQuad` | 12 floats + colour; emits 4 vertices with atlas UVs; returned by `Glyph.a(...)` and the only glyph draw command used with `sk.MSDF`. |

## Shader / draw engine (used by the GUI renderer)

| Obf | Name | Evidence |
|---|---|---|
| `vi` | `ShaderProgram` | GL program: compiles vertex+fragment, resolves `#include <path>` from `/engine/shaders/%s`, logs `"Successfully linked shaders..."`, stores program id `Ko`. |
| `vj` | `Uniform` *(literal)* | `toString()` = `"Uniform.UniformBuilder(name=...)"`; caches `glGetUniformLocation`, wrappers for `glUniform1f/2f/4f/1i/1fv/Matrix4fv`. |
| `vj$a` | `Uniform$UniformBuilder` *(literal)* | builder `aV(name)`, `b(Supplier<ShaderProgram>)`, `av(location)`, `xL()`. |
| `vf` | `UniformBinder` | abstract; field `vi shader`; `j(width,height)` binds, `xz()` restores; instances are attached to `RenderTaskState`. |
| `vg` | `GradientUniforms` | uniform names `gradient.color1/color2/factor/alpha/rainbow/required/time`. |
| `vh` | `StencilUniforms` | uniform names `stencil.area`, `stencil.required`; `d(x,y,w,h)` factory; used by `ListPage` scissor rows. |
| `qo` | `AttributeSet` *(literal)* | `toString()` = `"AttributeSet.AttributeSetBuilder(...)"`; loads `attributes/link`, owns the parsed `Attribute` list. |
| `qo$a` | `AttributeSet$AttributeSetBuilder` *(literal)* | builder `data/shader/path`. |
| `qk` | `Attribute` *(literal)* | `toString()` = `"Attribute.AttributeBuilder(size=...)"`; links attribute location, `glVertexAttribPointer` (`attributes/specify`), stride/pointer/type. |
| `qk$a` | `Attribute$AttributeBuilder` *(literal)* | builder for the above. |
| `ql` | `AttributeData` *(literal)* | `toString()` = `"AttributeData(path=...)"`; `String path` + `AttributeDataPart[] data`. |
| `qm` | `AttributeDataPart` *(literal)* | `toString()` = `"AttributeDataPart(_name=...)"`; `_name`, `size`, `AttributeType`. |
| `qn` | `AttributeType` | enum `BYTE/UNSIGNED_BYTE/SHORT/UNSIGNED_SHORT/INT/UNSIGNED_INT/FLOAT/DOUBLE` with `glType` and `bytes`. |
| `sj` | `DrawCommand` | interface `int a(VertexWriter, w, h)`, `int vi()` = vertex byte size, constant `4`; implemented by `Rect`, `RoundedRect`, `GradientRect`, `SteppedShapeTemplate`, `QuadTextureTemplate`, `GlyphQuad`. |
| `sf` | `VertexWriter` | native float buffer (`MemoryUtil.nmemAlloc/Realloc`), `al(float)`, `h(...)`, `aa(argb)` (applies `RenderTransform` alpha), grow/free. |
| `qi` | `RenderTaskState` | logger `engine/task/state`; holds vertex buffer `sf`, `List<sj>` draws, `List<vf>` uniform binders, font `un`, VBO `vm`, framebuffer `se`; `tr()` sums `vi()` and writes vertices; `qg` (`RenderTask`) owns one. |
| `vm` | `VertexBuffer` | `glGenBuffers/glBindBuffer/glBufferData/nglBufferSubData/glDeleteBuffers`. |
| `sp` | `Rect` | 4 floats (x,y,w,h) + colour; 4 vertices, 96 bytes; `sp.b(...)`. |
| `so` | `RoundedOutline` | 6 floats (x,y,w,h,radius,thickness) + colour; feeds `sk.OUTLINE_ROUNDED_RECTANGLE` (used by `acc` and panel borders). |
| `sn` | `GradientRect` | x,y,w,h + colour1/colour2 + vertical flag; feeds `sk.GRADIENT`. |
| `sq` | `RoundedRect` | x,y,w,h,radius,colour + four per-corner flags; feeds `sk.ROUNDED_RECTANGLE`. |
| `sr` | `SteppedShapeTemplate` *(literal)* | `toString()` = `"SteppedShapeTemplate.SteppedShapeTemplateBuilder(left=...)"`; 16 floats (bounds, four corner radii, border, colours) + flags + colour; 4 vertices, 384 bytes; built by `or` (`sr.vj()`) for module-list rows. |
| `sr$a` | `SteppedShapeTemplate$SteppedShapeTemplateBuilder` *(literal)* | fluent `left/top/right/bottom`, radii, booleans, colours. |

## Events used by the GUI/HUD

| Obf | Name | Evidence |
|---|---|---|
| `fm` | `OverlayRenderEvent` | Published by `GuiIngame.cZ(float)` as `new fm(fm.a.PRE)` before and `POST` after the 2D overlay; consumed by HUD, TargetHUD, ESP, nametags, effects. Authenticated scripting (`wu`, `ScriptModule`) exposes it as `on_overlay_render` with key `"pre"`. |
| `fm$a` | `OverlayRenderEvent$Phase` | `enum { PRE, POST }`; checked via `dE()`. |
| `fl` | `HudRenderEvent` | Published by `HudLayer.pI()` inside the HUD pass; subscribers `mx` (HUD components), `ne` (TargetHud), `lh` (SessionInformation) draw HUD content. |
| `dk` | `EffectRenderEvent` | Carries one boolean (`cG()`) identifying the effect source: `BlurRenderer` sends `false`, `ShadowRenderer` sends `true`; `ClickGuiScreen.d(dk)` and cached overlays re-composite. Scripting exposes it as `on_effect_render` with `blur = !cG()`. |

## Deliberately skipped / uncertain

| Obf | Why not mapped |
|---|---|
| `aak` | One-method `boolean AF()` interface implemented by `aas`, `aap` (expanded) and `abj` ("not searching"). Role is an expand/visibility predicate but the exact concept (Expandable vs Predicate) is ambiguous. |
| `se` | Second framebuffer implementation (`framebufferObject/Texture`, incomplete-attachment strings) distinct from `bcr`; name could be `RenderTarget`, `SimpleFramebuffer` or a duplicate `Framebuffer`. Role clear, name not. |
| `ns`, `ns$a`, `nq$a`, `nr` | Blur-transition state / region records used by `nq`; plausible names (`BlurTransitionState`, `ScreenRegion`, ...) are descriptive guesses only. |
| `sl` | Plain corner rect with explicit UV `(-1,-1)` for the MSDF shader; overlaps `Rect`/`TextRect`, no distinguishing string. |
| `dj`, `fn`, `du`, `dp`, `el` | Bare event payloads: `dj`/`fn`/`el` are empty; `du` carries `(ModuleCategory, boolean)`, `dp` is an empty "list settings changed" notification with one subscriber each. Names would be invented. |
| `y$a` | Pit-event packet record (`id/name/startTime/endTime`) inside the network packet `y`; only read by `oq`, not a GUI type. |
| `uc`, `ub`, `ud`, `ue`, `uf` | Bitmap-font scaling wrappers (`Map<Integer,ub>` per GUI scale, `enum BITMAP`, `"skeet"` registry). Roles are only partly clear; names (`ScaledFont`/`BitmapFont`) are guesses. |
| `qp`, `qr` | Attribute-file converter and generic JSON deserializer; no GUI-specific role. |
| `vl` | Renderer-backend interface (`rx.uy().ut()`), not a GUI helper. |
| `cva`, `cvc`, `cmz`, `cuf`, `cuz` | GL/vector wrapper classes; outside the GUI/HUD set. |
| `zr` | Already mapped to `EnumSettingComponent` (ImGui settings widget, `implements zn`); not re-mapped. |

## Notes on existing mappings

- `aw` = `AccountManagerScreen` and `av` = `AccountDialog` / `av$a` = `AccountDialog$Mode`
  already exist in `mapping-merged.json`; re-reading them confirmed the roles (account list +
  login/add dialog), so they are not repeated here.
- `sh` is already mapped `ShaderDefinition`, but its builder's preserved `toString()` says
  `TaskDispatcherConfiguration.TaskDispatcherConfigurationBuilder`. The inner class is mapped as
  `ShaderDefinition$Builder` to keep the outer/inner pair consistent; `sh` itself may deserve a
  rename to `TaskDispatcherConfiguration` in a later pass.
- `se`'s fields are a byte-for-byte copy of Minecraft's `Framebuffer` (`framebufferTextureWidth`,
  `framebufferObject`, `Ed` filter, `Ee` depth-format flag), reinforcing that it is a second
  framebuffer but not giving a preserved name.
