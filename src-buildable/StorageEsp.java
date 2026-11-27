import lombok.Generated;

public class StorageEsp extends Module {
   private final BooleanSetting twoD = BooleanSetting.builder("two-d").defaultValue("2D", true).build();
   private final BooleanSetting twoDBoxEnabled = BooleanSetting.builder("two-d-box-enabled").defaultValue("Enabled", true).build();
   private final BooleanSetting twoDBoxCornered = BooleanSetting.builder("two-d-box-cornered")
      .defaultValue("Cornered", false)
      .visibility(this.twoDBoxEnabled::getValue)
      .build();
   private final BooleanSetting twoDBoxCorneredRelative = BooleanSetting.builder("two-d-box-cornered-relative")
      .defaultValue("Relative Corners", true)
      .visibility(() -> this.twoDBoxEnabled.getValue() && this.twoDBoxCornered.getValue())
      .build();
   private final FloatSetting twoDBoxCorneredCornerFactor = FloatSetting.builder("two-d-box-cornered-corner-factor")
      .range("Corner Factor", 2.0F, 2.0F, 4.0F, 0.1F)
      .visibility(() -> this.twoDBoxEnabled.getValue() && this.twoDBoxCornered.getValue())
      .build();
   private final BooleanSetting twoDBoxInfill = BooleanSetting.builder("two-d-box-infill")
      .defaultValue("Infill", false)
      .visibility(this.twoDBoxEnabled::getValue)
      .build();
   private final ColorSetting twoDBoxNormColor = ColorSetting.builder("two-d-box-norm-color")
      .defaultValue("Normal Color", -1)
      .visibility(this.twoDBoxEnabled::getValue)
      .build();
   private final ColorSetting twoDBoxRedColor = ColorSetting.builder("two-d-box-red-color")
      .defaultValue("Redstone Color", java.awt.Color.RED.getRGB())
      .visibility(this.twoDBoxEnabled::getValue)
      .build();
   private final ColorSetting twoDBoxEndColor = ColorSetting.builder("two-d-box-end-color")
      .defaultValue("Ender Color", java.awt.Color.PINK.getRGB())
      .visibility(this.twoDBoxEnabled::getValue)
      .build();
   private final SettingGroup boxSettings = SettingGroup.builder()
      .settings(
         "Box Settings",
         this.twoDBoxEnabled,
         this.twoDBoxCornered,
         this.twoDBoxCorneredRelative,
         this.twoDBoxCorneredCornerFactor,
         this.twoDBoxInfill,
         this.twoDBoxNormColor,
         this.twoDBoxRedColor,
         this.twoDBoxEndColor
      )
      .build();
   private final BooleanSetting glow = BooleanSetting.builder("glow")
      .defaultValue("Glow", false)
      .tooltip("Glow properties have to be configured inside ESP")
      .build();
   private final ColorSetting glowNormColor = ColorSetting.builder("glow-norm-color").defaultValue("Normal Color", java.awt.Color.BLUE.getRGB()).build();
   private final ColorSetting glowRedColor = ColorSetting.builder("glow-red-color").defaultValue("Redstone Color", java.awt.Color.RED.getRGB()).build();
   private final ColorSetting glowEndColor = ColorSetting.builder("glow-end-color").defaultValue("Ender Color", java.awt.Color.PINK.getRGB()).build();
   private final BooleanSetting outline = BooleanSetting.builder("outline")
      .defaultValue("Outline", false)
      .tooltip("Outline properties have to be configured inside ESP")
      .build();
   private final SettingGroup colorSettings = SettingGroup.builder()
      .settings("Color Settings", this.glowNormColor, this.glowRedColor, this.glowEndColor)
      .build();
   private final BooleanSetting box = BooleanSetting.builder("net/minecraft/inventory/InventoryLargeChest").defaultValue("Box", false).build();
   private final BooleanSetting boxOutline = BooleanSetting.builder("box-outline").defaultValue("Outline", true).build();
   private final FloatSetting boxOpacity = FloatSetting.builder("box-opacity").range("Opacity", 0.3F, 0.01F, 1.0F, 0.01F).build();
   private final SettingGroup boxSettings2 = SettingGroup.builder().settings("Box Settings", this.boxOutline, this.boxOpacity).build();
   private final ColorSetting boxNormColor = ColorSetting.builder("box-norm-color").defaultValue("Normal Color", java.awt.Color.BLUE.getRGB()).build();
   private final ColorSetting boxRedColor = ColorSetting.builder("box-red-color").defaultValue("Redstone Color", java.awt.Color.RED.getRGB()).build();
   private final ColorSetting boxEndColor = ColorSetting.builder("box-end-color").defaultValue("Ender Color", java.awt.Color.PINK.getRGB()).build();
   private final SettingGroup colorSettings2 = SettingGroup.builder().settings("Color Settings", this.boxNormColor, this.boxRedColor, this.boxEndColor).build();

   public StorageEsp(String text, String text2, String text3, ModuleCategory moduleCategory) {
      super(text, text2, text3, moduleCategory);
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
   public BooleanSetting getTwoDBoxCornered() {
      return this.twoDBoxCornered;
   }

   @Generated
   public BooleanSetting getTwoDBoxCorneredRelative() {
      return this.twoDBoxCorneredRelative;
   }

   @Generated
   public FloatSetting getTwoDBoxCorneredCornerFactor() {
      return this.twoDBoxCorneredCornerFactor;
   }

   @Generated
   public BooleanSetting getTwoDBoxInfill() {
      return this.twoDBoxInfill;
   }

   @Generated
   public ColorSetting getTwoDBoxNormColor() {
      return this.twoDBoxNormColor;
   }

   @Generated
   public ColorSetting getTwoDBoxRedColor() {
      return this.twoDBoxRedColor;
   }

   @Generated
   public ColorSetting getTwoDBoxEndColor() {
      return this.twoDBoxEndColor;
   }

   @Generated
   public SettingGroup getBoxSettings() {
      return this.boxSettings;
   }

   @Generated
   public BooleanSetting getGlow() {
      return this.glow;
   }

   @Generated
   public ColorSetting getGlowNormColor() {
      return this.glowNormColor;
   }

   @Generated
   public ColorSetting getGlowRedColor() {
      return this.glowRedColor;
   }

   @Generated
   public ColorSetting getGlowEndColor() {
      return this.glowEndColor;
   }

   @Generated
   public BooleanSetting getOutline() {
      return this.outline;
   }

   @Generated
   public SettingGroup getColorSettings() {
      return this.colorSettings;
   }

   @Generated
   public BooleanSetting getBox() {
      return this.box;
   }

   @Generated
   public BooleanSetting getBoxOutline() {
      return this.boxOutline;
   }

   @Generated
   public FloatSetting getBoxOpacity() {
      return this.boxOpacity;
   }

   @Generated
   public SettingGroup getBoxSettings2() {
      return this.boxSettings2;
   }

   @Generated
   public ColorSetting getBoxNormColor() {
      return this.boxNormColor;
   }

   @Generated
   public ColorSetting getBoxRedColor() {
      return this.boxRedColor;
   }

   @Generated
   public ColorSetting getBoxEndColor() {
      return this.boxEndColor;
   }

   @Generated
   public SettingGroup getColorSettings2() {
      return this.colorSettings2;
   }
}
