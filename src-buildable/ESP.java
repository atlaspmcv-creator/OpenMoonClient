import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;
import org.lwjgl.util.vector.m;

public class ESP extends Module {
   private final BitmapFont bitmapFont = MoonClient.getInstance().getBitmapFonts().getDefaultFont();
   private final MultiSelectSetting<ESP.TargetType> targets = MultiSelectSetting.builder("targets", ESP.TargetType.class)
      .defaults("Targets", ESP.TargetType.PLAYER, ESP.TargetType.SELF)
      .build();
   private final BooleanSetting twoD = BooleanSetting.builder("two-d").defaultValue("2D", true).build();
   private final BooleanSetting twoDBoxEnabled = BooleanSetting.builder("two-d-box-enabled").defaultValue("Enabled", true).build();
   private final ColorSetting twoDBoxColor = ColorSetting.builder("two-d-box-color")
      .defaultValue("Color", -1)
      .visibility(() -> this.twoDBoxEnabled.getValue())
      .build();
   private final BooleanSetting twoDBoxInfill = BooleanSetting.builder("two-d-box-infill")
      .defaultValue("Infill", false)
      .visibility(() -> this.twoDBoxEnabled.getValue())
      .build();
   private final BooleanSetting twoDBoxCornered = BooleanSetting.builder("two-d-box-cornered")
      .defaultValue("Cornered", false)
      .visibility(() -> this.twoDBoxEnabled.getValue())
      .build();
   private final FloatSetting twoDBoxCorneredCornerFactor = FloatSetting.builder("two-d-box-cornered-corner-factor")
      .range("Corner Factor", 2.0F, 2.0F, 4.0F, 0.1F)
      .visibility(() -> this.twoDBoxEnabled.getValue() && this.twoDBoxCornered.getValue())
      .build();
   private final BooleanSetting twoDBoxCorneredRelative = BooleanSetting.builder("two-d-box-cornered-relative")
      .defaultValue("Relative Corners", true)
      .visibility(() -> this.twoDBoxEnabled.getValue() && this.twoDBoxCornered.getValue())
      .build();
   private final SettingGroup twoDBox = SettingGroup.builder()
      .settings(
         "2D Box",
         this.twoDBoxEnabled,
         this.twoDBoxColor,
         this.twoDBoxInfill,
         this.twoDBoxCornered,
         this.twoDBoxCorneredCornerFactor,
         this.twoDBoxCorneredRelative
      )
      .visibility(() -> this.twoD.getValue())
      .build();
   private final BooleanSetting twoDNameEnabled = BooleanSetting.builder("two-d-name-enabled").defaultValue("Enabled", true).build();
   private final BooleanSetting twoDNameCustomColor = BooleanSetting.builder("two-d-name-custom-color")
      .defaultValue("Custom Color", false)
      .visibility(() -> this.twoDNameEnabled.getValue())
      .build();
   private final ColorSetting twoDNameColor = ColorSetting.builder("two-d-name-color")
      .defaultValue("Color", -1)
      .visibility(() -> this.twoDNameEnabled.getValue() && this.twoDNameCustomColor.getValue())
      .build();
   private final SettingGroup twoDName = SettingGroup.builder()
      .settings("2D Name", this.twoDNameEnabled, this.twoDNameCustomColor, this.twoDNameColor)
      .visibility(() -> this.twoD.getValue())
      .build();
   private final BooleanSetting twoDHealthEnabled = BooleanSetting.builder("two-d-health-enabled").defaultValue("Enabled", true).build();
   private final BooleanSetting twoDShowHealth = BooleanSetting.builder("two-d-show-health")
      .defaultValue("Show Amount", true)
      .visibility(() -> this.twoDHealthEnabled.getValue())
      .build();
   private final EnumSetting<ESP.HealthColorType> twoDHealthColorType = EnumSetting.builder("two-d-health-color-type", ESP.HealthColorType.class)
      .defaultValue("Color Mode", ESP.HealthColorType.NORMAL)
      .visibility(() -> this.twoDHealthEnabled.getValue())
      .build();
   private final ColorSetting twoDHealthColorOne = ColorSetting.builder("two-d-health-color-one")
      .defaultValue("Color", -1)
      .visibility(() -> this.twoDHealthEnabled.getValue() && this.twoDHealthColorType.getValue() != ESP.HealthColorType.NORMAL)
      .build();
   private final ColorSetting twoDHealthColorTwo = ColorSetting.builder("two-d-health-color-two")
      .defaultValue("Second Color", java.awt.Color.RED.getRGB())
      .visibility(() -> this.twoDHealthEnabled.getValue() && this.twoDHealthColorType.getValue() == ESP.HealthColorType.GRADIENT)
      .build();
   private final SettingGroup twoDHealth = SettingGroup.builder()
      .settings("2D Health", this.twoDHealthEnabled, this.twoDShowHealth, this.twoDHealthColorType, this.twoDHealthColorOne, this.twoDHealthColorTwo)
      .visibility(() -> this.twoD.getValue())
      .build();
   private final BooleanSetting twoDArmorEnabled = BooleanSetting.builder("two-d-armor-enabled").defaultValue("Enabled", true).build();
   private final EnumSetting<ESP.ArmorColorType> twoDArmorColorType = EnumSetting.builder("two-d-armor-color-type", ESP.ArmorColorType.class)
      .defaultValue("Color Mode", ESP.ArmorColorType.STATIC)
      .visibility(() -> this.twoDArmorEnabled.getValue())
      .build();
   private final ColorSetting twoDArmorColorOne = ColorSetting.builder("two-d-armor-color-one")
      .defaultValue("Color", -1)
      .visibility(() -> this.twoDArmorEnabled.getValue())
      .build();
   private final ColorSetting twoDArmorColorTwo = ColorSetting.builder("two-d-armor-color-two")
      .defaultValue("Second Color", java.awt.Color.RED.getRGB())
      .visibility(() -> this.twoDArmorEnabled.getValue() && this.twoDArmorColorType.getValue() == ESP.ArmorColorType.GRADIENT)
      .build();
   private final SettingGroup twoDArmor = SettingGroup.builder()
      .settings("2D Armor", this.twoDArmorEnabled, this.twoDArmorColorType, this.twoDArmorColorOne, this.twoDArmorColorTwo)
      .visibility(() -> this.twoD.getValue())
      .build();
   private final BooleanSetting twoDItemEnabled = BooleanSetting.builder("two-d-item-enabled").defaultValue("Enabled", true).build();
   private final BooleanSetting twoDItemName = BooleanSetting.builder("two-d-item-name")
      .defaultValue("Show Name", true)
      .visibility(() -> this.twoDItemEnabled.getValue())
      .build();
   private final BooleanSetting twoDItemTex = BooleanSetting.builder("two-d-item-tex")
      .defaultValue("Show Texture", false)
      .visibility(() -> this.twoDItemEnabled.getValue())
      .build();
   private final ColorSetting twoDItemColor = ColorSetting.builder("two-d-item-color")
      .defaultValue("Texture Color", -1)
      .visibility(() -> this.twoDItemEnabled.getValue() && this.twoDItemTex.getValue())
      .build();
   private final SettingGroup twoDHeldItem = SettingGroup.builder()
      .settings("2D Held Item", this.twoDItemEnabled, this.twoDItemName, this.twoDItemTex, this.twoDItemColor)
      .visibility(() -> this.twoD.getValue())
      .build();
   private final BooleanSetting twoDIndicatorEnabled = BooleanSetting.builder("two-d-indicator-enabled").defaultValue("Enabled", false).build();
   private final MultiSelectSetting<ESP.IndicatorType> twoDIndicatorTypes = MultiSelectSetting.builder("two-d-indicator-types", ESP.IndicatorType.class)
      .defaults("Types", ESP.IndicatorType.BLOCK)
      .visibility(() -> this.twoDIndicatorEnabled.getValue())
      .build();
   private final SettingGroup twoDIndicators = SettingGroup.builder()
      .settings("2D Indicators", this.twoDIndicatorEnabled, this.twoDIndicatorTypes)
      .visibility(() -> this.twoD.getValue())
      .build();
   private final BooleanSetting glow = BooleanSetting.builder("glow").defaultValue("Glow", false).build();
   private final IntegerSetting glowOutlineIntensity = IntegerSetting.builder("glow-outline-intensity").range("Radius", 16, 0, 100, 1).build();
   private final BezierSetting glowAlphaBezier = BezierSetting.builder("glow-alpha-bezier")
      .range("Alpha Curve", 1.0F, 0.3F)
      .points(new float[]{0.25F, 1.0F}, new float[]{0.6F, 1.0F})
      .build();
   private final EnumSetting<ESP.GlowBlurType> glowBlurType = EnumSetting.builder("glow-blur-type", ESP.GlowBlurType.class)
      .defaultValue("Blur Type", ESP.GlowBlurType.KAWASE)
      .build();
   private final IntegerSetting glowIterations = IntegerSetting.builder("glow-iterations")
      .range("Blur Iterations", 2, 1, 5, 1)
      .visibility(() -> this.glowBlurType.getValue() == ESP.GlowBlurType.KAWASE)
      .build();
   private final FloatSetting glowRadius = FloatSetting.builder("glow-radius")
      .range("Blur Offset", 3.0F, 1.0F, 10.0F, 0.1F)
      .visibility(() -> this.glowBlurType.getValue() == ESP.GlowBlurType.KAWASE)
      .build();
   private final FloatSetting glowAlpha = FloatSetting.builder("glow-alpha")
      .range("Blur Exposure", 1.0F, 1.0F, 3.0F, 0.1F)
      .visibility(() -> this.glowBlurType.getValue() == ESP.GlowBlurType.KAWASE)
      .build();
   private final IntegerSetting glowBloomLevels = IntegerSetting.builder("glow-bloom-levels")
      .range("Bloom Levels", 5, 1, 8, 1)
      .visibility(() -> this.glowBlurType.getValue() == ESP.GlowBlurType.BLOOM)
      .build();
   private final FloatSetting glowBloomSpread = FloatSetting.builder("glow-bloom-spread")
      .range("Bloom Spread", 2.0F, 1.0F, 2.5F, 0.05F)
      .visibility(() -> this.glowBlurType.getValue() == ESP.GlowBlurType.BLOOM)
      .build();
   private final FloatSetting glowBloomIntensity = FloatSetting.builder("glow-bloom-intensity")
      .range("Bloom Intensity", 1.0F, 0.1F, 5.0F, 0.1F)
      .visibility(() -> this.glowBlurType.getValue() == ESP.GlowBlurType.BLOOM)
      .build();
   private final FloatSetting glowBloomOpacity = FloatSetting.builder("glow-bloom-opacity")
      .range("Bloom Opacity", 0.3F, 0.0F, 1.0F, 0.05F)
      .visibility(() -> this.glowBlurType.getValue() == ESP.GlowBlurType.BLOOM)
      .build();
   private final BooleanSetting glowCutInside = BooleanSetting.builder("glow-cut-inside")
      .defaultValue("Cut Entity", false)
      .tooltip("Removes the blurred glow from inside the entity")
      .build();
   private final BooleanSetting glowDistanceScale = BooleanSetting.builder("glow-distance-scale")
      .defaultValue("Distance Scaling", false)
      .tooltip("Shrinks the width for entities further away from the camera")
      .build();
   private final FloatSetting glowScaleDistance = FloatSetting.builder("glow-scale-distance")
      .range("Full radius distance", 8.0F, 1.0F, 64.0F, 0.5F)
      .tooltip("Distance in blocks up to which the full radius is used")
      .visibility(this.glowDistanceScale::getValue)
      .build();
   private final IntegerSetting glowMinRadius = IntegerSetting.builder("glow-min-radius")
      .range("Min radius", 2, 0, 50, 1)
      .visibility(this.glowDistanceScale::getValue)
      .build();
   private final SettingGroup glowSettings = SettingGroup.builder()
      .settings(
         "Glow Settings",
         this.glowOutlineIntensity,
         this.glowAlphaBezier,
         this.glowDistanceScale,
         this.glowScaleDistance,
         this.glowMinRadius,
         this.glowBlurType,
         this.glowIterations,
         this.glowRadius,
         this.glowAlpha,
         this.glowBloomLevels,
         this.glowBloomSpread,
         this.glowBloomIntensity,
         this.glowBloomOpacity,
         this.glowCutInside
      )
      .visibility(this.glow::getValue)
      .build();
   private final BooleanSetting outline = BooleanSetting.builder("outline").defaultValue("Outline", false).build();
   private final IntegerSetting outlineOutlineIntensity = IntegerSetting.builder("outline-outline-intensity").range("Radius", 1, 0, 100, 1).build();
   private final FloatSetting outlineBrightness = FloatSetting.builder("outline-brightness").range("Brightness", 0.0F, 0.0F, 1.0F, 0.05F).build();
   private final FloatSetting outlineContrast = FloatSetting.builder("outline-contrast").range("Contrast", 1.0F, 0.0F, 5.0F, 0.05F).build();
   private final FloatSetting outlineSaturation = FloatSetting.builder("outline-saturation").range("Saturation", 1.0F, 0.0F, 5.0F, 0.05F).build();
   private final SettingGroup outlineSettings = SettingGroup.builder()
      .settings("Outline Settings", this.outlineOutlineIntensity, this.outlineBrightness, this.outlineContrast, this.outlineSaturation)
      .visibility(() -> this.outline.getValue())
      .build();
   private final ColorSetting glowPlayerColor = ColorSetting.builder("glow-player-color")
      .defaultValue("Player Color", -161275)
      .visibility(() -> this.targets.isSelected(ESP.TargetType.PLAYER))
      .build();
   private final ColorSetting glowAnimalColor = ColorSetting.builder("glow-animal-color")
      .defaultValue("Animal Color", -15335949)
      .visibility(() -> this.targets.isSelected(ESP.TargetType.ANIMAL))
      .build();
   private final ColorSetting glowMobsColor = ColorSetting.builder("glow-mobs-color")
      .defaultValue("Mob Color", -13697734)
      .visibility(() -> this.targets.isSelected(ESP.TargetType.MOB))
      .build();
   private final ColorSetting glowHurttimeColor = ColorSetting.builder("glow-hurttime-color")
      .defaultValue("Hurt Color", -175277)
      .tooltip("Used while the entity is taking damage")
      .build();
   private final BooleanSetting glowHurttimeFade = BooleanSetting.builder("glow-hurttime-fade").defaultValue("Fade Hurt Color", false).build();
   private final SettingGroup glowOutlineColors = SettingGroup.builder()
      .settings("Glow & Outline Colors", this.glowPlayerColor, this.glowAnimalColor, this.glowMobsColor, this.glowHurttimeColor, this.glowHurttimeFade)
      .visibility(() -> this.glow.getValue() || this.outline.getValue())
      .build();
   private final BooleanSetting box = BooleanSetting.builder("net/minecraft/inventory/InventoryLargeChest").defaultValue("3D Box", false).build();
   private final ColorSetting boxNormalColor = ColorSetting.builder("box-normal-color").defaultValue("Color", java.awt.Color.BLUE.getRGB()).build();
   private final BooleanSetting boxMarkTarget = BooleanSetting.builder("box-mark-target").defaultValue("Mark Target", true).build();
   private final ColorSetting boxTargetColor = ColorSetting.builder("box-target-color")
      .defaultValue("Target Color", java.awt.Color.RED.getRGB())
      .visibility(() -> this.boxMarkTarget.getValue())
      .build();
   private final FloatSetting boxOpacity = FloatSetting.builder("box-opacity").range("Opacity", 0.3F, 0.01F, 1.0F, 0.01F).build();
   private final BooleanSetting boxOutline = BooleanSetting.builder("box-outline").defaultValue("Outline", true).build();
   private final FloatSetting boxWidthExpansion = FloatSetting.builder("box-width-expansion").range("Width Expansion", 0.0F, 0.0F, 1.0F, 0.01F).build();
   private final FloatSetting boxHeightExpansion = FloatSetting.builder("box-height-expansion").range("Height Expansion", 0.0F, 0.0F, 1.0F, 0.01F).build();
   private final SettingGroup threeDBoxSettings = SettingGroup.builder()
      .settings(
         "3D Box Settings",
         this.boxNormalColor,
         this.boxMarkTarget,
         this.boxTargetColor,
         this.boxOpacity,
         this.boxOutline,
         this.boxWidthExpansion,
         this.boxHeightExpansion
      )
      .visibility(() -> this.box.getValue())
      .build();
   private ThePit thePit;

   public ESP(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
   }

   @Subscribe
   public void onEntityRender(EntityRenderEvent entityRenderEvent) {
      Entity entity = entityRenderEvent.getEntity();
      m m = entity.acw();
      if (m != null && this.isTarget(entity) && FrustumUtils.isEntityVisible(entity)) {
         if (this.twoD.getValue() && this.twoDNameEnabled.getValue()) {
            entityRenderEvent.setCancelled(true);
         }
      }
   }

   public boolean isTarget(Entity entity) {
      this.ensureThePit();
      if (entity == minecraft.thePlayer) {
         return this.targets.isSelected(ESP.TargetType.SELF) && minecraft.gameSettings.thirdPersonView != 0;
      }

      if (entity.getEntityId() == -84 || entity.getEntityId() == -42) {
         return false;
      }

      if (entity.isInvisible() && !this.targets.isSelected(ESP.TargetType.INVISIBLE)) {
         return false;
      }

      if (entity instanceof EntityMob && this.targets.isSelected(ESP.TargetType.MOB)) {
         return true;
      }

      if ((entity instanceof EntityAnimal || entity instanceof EntityVillager || entity instanceof EntitySquid) && this.targets.isSelected(ESP.TargetType.ANIMAL)) {
         return true;
      }

      if (entity instanceof EntityPlayer player && this.targets.isSelected(ESP.TargetType.PLAYER)) {
         boolean flag = this.thePit.isEnabled() && this.thePit.getHideRewoundBots().getValue();
         NetworkPlayerInfo networkPlayerInfo = minecraft.getNetHandler().getPlayerInfo(player.getUniqueID());
         if (networkPlayerInfo == null) {
            return true;
         }

         IChatComponent iChatComponent = networkPlayerInfo.getDisplayName();
         if (iChatComponent == null) {
            return true;
         }

         boolean flag2 = !networkPlayerInfo.Ql().startsWith("*");
         return !flag || !flag2;
      } else {
         return false;
      }
   }

   public void ensureThePit() {
      if (this.thePit == null) {
         this.thePit = MoonClient.getInstance().getModuleManager().getByClass(ThePit.class);
      }
   }

   @Generated
   public BitmapFont getBitmapFont() {
      return this.bitmapFont;
   }

   @Generated
   public MultiSelectSetting<ESP.TargetType> getTargets() {
      return this.targets;
   }

   @Generated
   public BooleanSetting getTwoD() {
      return this.twoD;
   }

   @Generated
   public BooleanSetting getTwoDBoxEnabled() {
      return this.twoDBoxEnabled;
   }

   @Generated
   public ColorSetting getTwoDBoxColor() {
      return this.twoDBoxColor;
   }

   @Generated
   public BooleanSetting getTwoDBoxInfill() {
      return this.twoDBoxInfill;
   }

   @Generated
   public BooleanSetting getTwoDBoxCornered() {
      return this.twoDBoxCornered;
   }

   @Generated
   public FloatSetting getTwoDBoxCorneredCornerFactor() {
      return this.twoDBoxCorneredCornerFactor;
   }

   @Generated
   public BooleanSetting getTwoDBoxCorneredRelative() {
      return this.twoDBoxCorneredRelative;
   }

   @Generated
   public SettingGroup getTwoDBox() {
      return this.twoDBox;
   }

   @Generated
   public BooleanSetting getTwoDNameEnabled() {
      return this.twoDNameEnabled;
   }

   @Generated
   public BooleanSetting getTwoDNameCustomColor() {
      return this.twoDNameCustomColor;
   }

   @Generated
   public ColorSetting getTwoDNameColor() {
      return this.twoDNameColor;
   }

   @Generated
   public SettingGroup getTwoDName() {
      return this.twoDName;
   }

   @Generated
   public BooleanSetting getTwoDHealthEnabled() {
      return this.twoDHealthEnabled;
   }

   @Generated
   public BooleanSetting getTwoDShowHealth() {
      return this.twoDShowHealth;
   }

   @Generated
   public EnumSetting<ESP.HealthColorType> getTwoDHealthColorType() {
      return this.twoDHealthColorType;
   }

   @Generated
   public ColorSetting getTwoDHealthColorOne() {
      return this.twoDHealthColorOne;
   }

   @Generated
   public ColorSetting getTwoDHealthColorTwo() {
      return this.twoDHealthColorTwo;
   }

   @Generated
   public SettingGroup getTwoDHealth() {
      return this.twoDHealth;
   }

   @Generated
   public BooleanSetting getTwoDArmorEnabled() {
      return this.twoDArmorEnabled;
   }

   @Generated
   public EnumSetting<ESP.ArmorColorType> getTwoDArmorColorType() {
      return this.twoDArmorColorType;
   }

   @Generated
   public ColorSetting getTwoDArmorColorOne() {
      return this.twoDArmorColorOne;
   }

   @Generated
   public ColorSetting getTwoDArmorColorTwo() {
      return this.twoDArmorColorTwo;
   }

   @Generated
   public SettingGroup getTwoDArmor() {
      return this.twoDArmor;
   }

   @Generated
   public BooleanSetting getTwoDItemEnabled() {
      return this.twoDItemEnabled;
   }

   @Generated
   public BooleanSetting getTwoDItemName() {
      return this.twoDItemName;
   }

   @Generated
   public BooleanSetting getTwoDItemTex() {
      return this.twoDItemTex;
   }

   @Generated
   public ColorSetting getTwoDItemColor() {
      return this.twoDItemColor;
   }

   @Generated
   public SettingGroup getTwoDHeldItem() {
      return this.twoDHeldItem;
   }

   @Generated
   public BooleanSetting getTwoDIndicatorEnabled() {
      return this.twoDIndicatorEnabled;
   }

   @Generated
   public MultiSelectSetting<ESP.IndicatorType> getTwoDIndicatorTypes() {
      return this.twoDIndicatorTypes;
   }

   @Generated
   public SettingGroup getTwoDIndicators() {
      return this.twoDIndicators;
   }

   @Generated
   public BooleanSetting getGlow() {
      return this.glow;
   }

   @Generated
   public IntegerSetting getGlowOutlineIntensity() {
      return this.glowOutlineIntensity;
   }

   @Generated
   public BezierSetting getGlowAlphaBezier() {
      return this.glowAlphaBezier;
   }

   @Generated
   public EnumSetting<ESP.GlowBlurType> getGlowBlurType() {
      return this.glowBlurType;
   }

   @Generated
   public IntegerSetting getGlowIterations() {
      return this.glowIterations;
   }

   @Generated
   public FloatSetting getGlowRadius() {
      return this.glowRadius;
   }

   @Generated
   public FloatSetting getGlowAlpha() {
      return this.glowAlpha;
   }

   @Generated
   public IntegerSetting getGlowBloomLevels() {
      return this.glowBloomLevels;
   }

   @Generated
   public FloatSetting getGlowBloomSpread() {
      return this.glowBloomSpread;
   }

   @Generated
   public FloatSetting getGlowBloomIntensity() {
      return this.glowBloomIntensity;
   }

   @Generated
   public FloatSetting getGlowBloomOpacity() {
      return this.glowBloomOpacity;
   }

   @Generated
   public BooleanSetting getGlowCutInside() {
      return this.glowCutInside;
   }

   @Generated
   public BooleanSetting getGlowDistanceScale() {
      return this.glowDistanceScale;
   }

   @Generated
   public FloatSetting getGlowScaleDistance() {
      return this.glowScaleDistance;
   }

   @Generated
   public IntegerSetting getGlowMinRadius() {
      return this.glowMinRadius;
   }

   @Generated
   public SettingGroup getGlowSettings() {
      return this.glowSettings;
   }

   @Generated
   public BooleanSetting getOutline() {
      return this.outline;
   }

   @Generated
   public IntegerSetting getOutlineOutlineIntensity() {
      return this.outlineOutlineIntensity;
   }

   @Generated
   public FloatSetting getOutlineBrightness() {
      return this.outlineBrightness;
   }

   @Generated
   public FloatSetting getOutlineContrast() {
      return this.outlineContrast;
   }

   @Generated
   public FloatSetting getOutlineSaturation() {
      return this.outlineSaturation;
   }

   @Generated
   public SettingGroup getOutlineSettings() {
      return this.outlineSettings;
   }

   @Generated
   public ColorSetting getGlowPlayerColor() {
      return this.glowPlayerColor;
   }

   @Generated
   public ColorSetting getGlowAnimalColor() {
      return this.glowAnimalColor;
   }

   @Generated
   public ColorSetting getGlowMobsColor() {
      return this.glowMobsColor;
   }

   @Generated
   public ColorSetting getGlowHurttimeColor() {
      return this.glowHurttimeColor;
   }

   @Generated
   public BooleanSetting getGlowHurttimeFade() {
      return this.glowHurttimeFade;
   }

   @Generated
   public SettingGroup getGlowOutlineColors() {
      return this.glowOutlineColors;
   }

   @Generated
   public BooleanSetting getBox() {
      return this.box;
   }

   @Generated
   public ColorSetting getBoxNormalColor() {
      return this.boxNormalColor;
   }

   @Generated
   public BooleanSetting getBoxMarkTarget() {
      return this.boxMarkTarget;
   }

   @Generated
   public ColorSetting getBoxTargetColor() {
      return this.boxTargetColor;
   }

   @Generated
   public FloatSetting getBoxOpacity() {
      return this.boxOpacity;
   }

   @Generated
   public BooleanSetting getBoxOutline() {
      return this.boxOutline;
   }

   @Generated
   public FloatSetting getBoxWidthExpansion() {
      return this.boxWidthExpansion;
   }

   @Generated
   public FloatSetting getBoxHeightExpansion() {
      return this.boxHeightExpansion;
   }

   @Generated
   public SettingGroup getThreeDBoxSettings() {
      return this.threeDBoxSettings;
   }

   @Generated
   public ThePit getThePit() {
      return this.thePit;
   }

   public enum ArmorColorType implements DisplayNameProvider {
      STATIC("Static"),
      GRADIENT("Gradient");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      ArmorColorType(String text) {
         this.displayName = text;
      }
   }

   public enum GlowBlurType implements DisplayNameProvider {
      KAWASE("Kawase"),
      BLOOM("Bloom");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      GlowBlurType(String text) {
         this.displayName = text;
      }
   }

   public enum HealthColorType implements DisplayNameProvider {
      NORMAL("Normal"),
      GRADIENT("Gradient"),
      STATIC("Static");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      HealthColorType(String text) {
         this.displayName = text;
      }
   }

   public enum IndicatorType implements DisplayNameProvider {
      BLOCK("Block"),
      SNEAK("Sneak"),
      LOW_HP("Low HP");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      IndicatorType(String text) {
         this.displayName = text;
      }
   }

   public enum TargetType implements DisplayNameProvider {
      PLAYER("Players"),
      SELF("Self"),
      ANIMAL("Animals"),
      MOB("Mobs"),
      INVISIBLE("Invisibles");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      TargetType(String text) {
         this.displayName = text;
      }
   }

   public enum b implements DisplayNameProvider {
      NORMAL("Normal"),
      STATIC("Static");

      private final String displayName;

      @Override
      public String displayName() {
         return this.displayName;
      }

      @Generated
      b(String text) {
         this.displayName = text;
      }
   }
}
