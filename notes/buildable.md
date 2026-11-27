# Moon Client 4.1.0 — buildable root source

## Result

| Item | Value |
|---|---|
| Root source compiled | **1174 / 1174 files** |
| Excluded | **0** |
| **javac errors** | **0** |
| Class files produced | **1572** |
| Output directory | `moon-deobf/build/client-classes/` |
| Build script | `moon-deobf/tools/build-client.ps1` |

All 1,174 root sources compile. The six malformed anonymous-inner fragments
containing `<unrepresentable>` are kept under `deobf/unrepresentable/` for
reference only, outside the buildable tree.

The build automatically prefers `client-renamed-deobf.jar` (the rename-aware
dependency jar) when it exists, so the renamed source compiles out of the box.
`client-renamed.jar` remains the pre-rename reference for RemapBack.

`src-renamed/` was not modified. `src-buildable/` is a copy of it with the
source fixes below.

Compiler notes only (not errors): deprecated API and unchecked/unsafe
operations.

## Exact command

```powershell
cd <extracted-folder>
powershell -ExecutionPolicy Bypass -File tools\build-client.ps1 -Clean
```

The script writes a flat `javac` argument file (javac `@file` expansion is not
recursive) and invokes:

```text
"C:\Program Files\Java\jdk-27\bin\javac.exe" @build\client-classes\javac-args.txt
```

Equivalent classpath/options:

```text
javac -proc:none -Xmaxerrs 10000 -encoding UTF-8 \
  -cp "client-renamed.jar;<all 97 jars under ...\installs\4.1.0-0ea928f529b5\libraries>" \
  -d build/client-classes <1170 root .java files>
```

Only the default-package root sources are compiled. `net/minecraft`,
`org/lwjgl` and `paulscode` sources are supplied by `client-renamed.jar` and
the libraries, so those trees were not compiled.

## Excluded files

**None.** The six anonymous-inner sources that contained Vineflower's
`<unrepresentable>` marker (`BlockPosRangeIterator`, `LegacyServerPingHandler`,
`MutableBlockPosRangeIterator`, `PotionDispenseBehavior`,
`ResourcePackUrlConnection`, `ViaPipelineNames`) are kept under
`deobf/unrepresentable/` for reference only. They are not part of
`src-buildable` and no longer appear in the build's excluded list.

## What was fixed

All fixes are source-level, preserve the original obfuscated names unless the
real inherited/interface name was established from the renamed jar or the
matching MCP source, and do not change runtime logic.

### Raw collections and generic inference

- Added explicit generic arguments to raw collections where the element type
  was already present in the source, e.g.
  `List<AxisAlignedBB>`, `Collection<Module>`, `List<EntityLivingBase>`,
  `Tuple<Module, Integer>`, `ArrayList<pn.b>`, `Map<String, AccountSessionData>`.
- Added targeted casts for decompiler-erased `for` loops:
  `for (T x : (Iterable<T>)expr)`.
- Added array casts for raw `toArray(new T[0])` calls, including ternary
  expressions and `Subscription[]`.
- Used `(Iterable<String>)(Iterable)` for `Properties.keySet()` (raw
  `Hashtable<Object,Object>` keys).
- Replaced `Setting<Object>` with the raw setting type where the generic bound
  is `T extends Enum<T>` (`EnumSetting`, `ModeSetting`, `MultiSelectSetting`).
- `ModuleManager.getByClass` keeps its public signature; the registry result is
  cast to `T`.
- `CustomMinecraft` scoreboard: `getSortedScores` returns `Collection<Score>`,
  so the local is now `Collection<Score>`; the `Lists.newArrayList` result is
  `ArrayList<Score>`.
- `cxd`: disambiguated `cak.a(Object[], String)` (returns `String`) from the
  append overload with `(Object)var6`.

### Inherited/interface method names restored

Calls that still used obfuscated names were changed to the real inherited or
interface name already present in `client-renamed.jar` / the MCP source:

| Obfuscated | Real name | Evidence |
|---|---|---|
| `GuiScreen.Nx()` | `isCtrlKeyDown()` | original `anp` method order; MCP `GuiScreen` |
| `GuiScreen.Ny()` | `isShiftKeyDown()` | original `anp` method order |
| `GuiScreen.Nw()` | `drawDefaultBackground()` | original `anp` |
| `super.bf()` | `super.onGuiClosed()` | `anp` ↔ MCP `GuiScreen` order/descriptor |
| `super.bh()` / `GuiSlot.bh()` | `handleMouseInput()` | same |
| `super.LL()` | `super.updateScreen()` | same |
| `super.a(int,int,float)` | `super.drawScreen(...)` | same |
| `f(Minecraft,int,int)` | `setWorldAndResolution(...)` | same |
| `a(FontRenderer,String,int,int,int)` at `width/2` | `drawCenteredString(...)` | argument layout |
| `b(FontRenderer,String,int,int,int)` at left | `drawString(...)` | argument layout |
| `GuiSlot.af(int,int)` | `registerScrollButtons(...)` | OptiFine shader-screen source |
| `GuiSlot.a(int,int,float)` | `drawScreen(...)` | `GuiSlot` |
| `GuiSlot.a(GuiButton)` | `actionPerformed(...)` | `GuiSlot` |
| `GuiSlot.ca(int)` | `scrollBy(int)` | `GuiSlot` |
| `TextureManager.f(ResourceLocation)` | **kept `f(...)`** | the renamed jar still names it `f`; `bindTexture` does not exist |
| `TextureManager` slot drawing `this.a(x,y,...6)` | `drawTexturedModalRect(...)` | `Gui`/`GuiButton` |
| `IInventory.GU()` | `hasCustomName()` | `IWorldNameable` |
| `IInventory.GV()` | `getDisplayName()` | `IWorldNameable` |
| `BlockStateBase.He()` | `getBlock()` | `IBlockState` |
| `Framebuffer.Zc()` | `deleteFramebuffer()` | `Framebuffer` |
| `cxr.LK()` | `getButtonWidth()` | `GuiButton`; used as width argument |

### Override / interface implementation mismatches

- `AbstractTexture` implementations (`cvl`, `cwp`, anonymous in `czy`):
  `a(IResourceManager)` → `loadTexture`; `VK()` → `deleteGlTexture()`;
  `Tm()` → `getGlTextureId()`; other `ITextureObject` methods renamed to
  `tick`, `setBlurMipmap`, `restoreLastBlurMipmap`.
- `Packet` implementations `qb`/`qc`: `a`/`b`/`a` → `readPacketData`,
  `writePacketData`, `processPacket`.
- `PacketTranslator` subclasses (`wx`…`xx`): the packet→LuaTable method is now
  `j(T)`; `xg` used `b`, `xi`/`xj`/`xk` used qualified inner-class types.
- `IBlockAccess` (`cuj`): `a/r/aCO/aq/j/q/aoF/ar` → `getCombinedLight`,
  `getBlockState`, `extendedLevelsInChunkCache`, `getBiomeGenForCoords`,
  `getStrongPower`, `getTileEntity`, `getWorldType`, `isAirBlock`.
- `Iterator` (`cvs`, `cvt`, `cvu`): `aMa`/`aMc` → `next()`.
- `Comparator` (`cna`): `a(...)` → `compare(...)`.
- `LayerRenderer` (`cuv`): 8-arg `b(...)` → `doRenderLayer`, `VI()` →
  `shouldCombineTextures`.
- `Supplier` (`dd`, `IndividualModuleColorPredicate`): → `get()`.
  `SettingChangeListener` (`IndividualModuleColorResetListener`): `b(...)` →
  `accept(Integer,Integer)`.
- `yc` template renderers (`yd`–`yh`): `a(T)` → `b(T)`.
- `GuiSlot` subclass `cxv`: `a(int,boolean,int,int)` → `elementClicked`,
  `bG(int)` → `isSelected`, `LT()` → `drawBackground`, `c(6 args)` →
  `drawSlot`.
- `ViaPlatform` (`adz`): `c`/`d` → `runAsync`/`runSync`; interface default
  calls use `ViaPlatform.super.isProxy()/disconnect()/getUnsupportedSoftwareClasses()`.
- `PlatformTask` (`adu`): `FX()` → `getObject()`.
- `rv<T>` implementations (`rs`, `rt`, `ru`): `aE`/`aG`/`aH` → `aF`.
- `ListPage` subclasses (`ConfigsPage`, `ScriptsPage`): re-aligned overrides to
  the abstract names actually declared by `ListPage` (`m`, `l`, `k`, `j`, `f`,
  `e`, `h`, `i`). Two private ConfigsPage helpers were renamed to avoid
  collisions with those abstract names: `j(Config)` → `load(Config)` and
  `k(Config)` → `rowActions(Config)` (private only, no API impact).

### Invalid source constructs / other decompiler damage

- `czk<T>` had `iterator()` but did not declare `implements Iterable`; the
  declaration now implements `Iterable<czk.a<T>>` (required by its own
  for-each and by `hasNext()/next()`).
- `ClickGuiScreen.Ab()` returns either `List<Page>` or `List<GuiComponent>`;
  return type widened to `List<? extends GuiComponent>` (read-only use).
- Two decompiler `catch (Throwable t) { throw t; }` blocks (in
  `ShaderProgram` and `MicrosoftAuthGateway`) rethrew checked `IOException`
  from methods with no `throws` clause. They now catch `IOException` and wrap
  it in `RuntimeException`, preserving propagation on error while compiling.
- `cxt`/`cxs` GUI calls were updated together with the method-name fixes.

## Remaining errors

**0.** The build script exits with javac status 0.

Only warnings remain: deprecated API use and unchecked/unsafe operations
(inherent to the original raw-collection bytecode).
