import lombok.Generated;

public enum FontType {
   ROBOTO_MEDIUM(FontRenderingType.MSDF, "Roboto-Medium", 0.2F, 0.04F, -0.99F),
   INTER_MEDIUM(FontRenderingType.MSDF, "Inter-Medium", 0.35F, 0.05F, -0.97F),
   INTER_SEMI_BOLD(FontRenderingType.MSDF, "Inter-SemiBold", 0.325F, 0.05F, -0.99F),
   TAHOMA(FontRenderingType.MSDF, "Tahoma", 0.25F, 0.05F, -0.99F),
   VERDANA(FontRenderingType.MSDF, "Verdana", 0.25F, 0.05F, -0.99F),
   SF(FontRenderingType.MSDF, "SanFrancisco", 0.5F, 0.05F, -0.99F),
   SF_UI(FontRenderingType.MSDF, "SFUI", 0.25F, 0.05F, -0.98F),
   MATERIAL_ICONS(FontRenderingType.MSDF, "MaterialIcons-Regular", 0.25F, 0.03F, -0.99F),
   PRODUCT_SANS(FontRenderingType.MSDF, "ProductSans", 0.1F, 0.04F, -0.97F),
   VOLTE_SEMI_BOLD(FontRenderingType.MSDF, "Volte-SemiBold", 0.15F, 0.04F, -0.99F),
   MATERIAL_SYMBOLS_OUTLINED_REGULAR(FontRenderingType.MSDF, "MaterialSymbolsOutlined-Regular", 0.3F, 0.03F, -0.99F);

   private final FontRenderingType renderingType;
   private final String path;
   private final float smoothness;
   private final float boldModifier;
   private final float baseWeight;

   @Generated
   public FontRenderingType renderingType() {
      return this.renderingType;
   }

   @Generated
   public String path() {
      return this.path;
   }

   @Generated
   public float smoothness() {
      return this.smoothness;
   }

   @Generated
   public float boldModifier() {
      return this.boldModifier;
   }

   @Generated
   public float baseWeight() {
      return this.baseWeight;
   }

   @Generated
   FontType(FontRenderingType fontRenderingType, String text, float floatValue, float floatValue2, float floatValue3) {
      this.renderingType = fontRenderingType;
      this.path = text;
      this.smoothness = floatValue;
      this.boldModifier = floatValue2;
      this.baseWeight = floatValue3;
   }
}
