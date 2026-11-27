import java.util.HashMap;
import java.util.Map;

public class ShaderRegistry {
   private static final Map<ShaderType, ShaderDispatcher> dispatchers = new HashMap<>();

   public static ShaderDispatcher getDispatcher(ShaderType shaderType) {
      return dispatchers.get(shaderType);
   }

   private static void registerDefaults() {
      dispatchers.put(ShaderType.RECTANGLE, new RectangleDispatcher());
      dispatchers.put(ShaderType.ROUNDED_RECTANGLE, new RoundedRectShader());
      dispatchers.put(ShaderType.TEXTURE, new TextureShader());
      dispatchers.put(ShaderType.OUTLINE_ROUNDED_RECTANGLE, new OutlineRoundedRectangleDispatcher());
      dispatchers.put(ShaderType.STEPPED_SHAPE, new SteppedShapeShader());
      dispatchers.put(ShaderType.GRADIENT, new GradientDispatcher());
      dispatchers.put(ShaderType.WORLD, new WorldShader());
      dispatchers.put(ShaderType.KAWASE_DOWN, new KawaseDownDispatcher());
      dispatchers.put(ShaderType.KAWASE_UP, new KawaseUpDispatcher());
      dispatchers.put(ShaderType.SDF_SHADOW, new SdfShadowShader());
      dispatchers.put(ShaderType.ENTITY_OUTLINE, new EntityOutlineDispatcher());
      dispatchers.put(ShaderType.GLOW_DOWN, new GlowDownDispatcher());
      dispatchers.put(ShaderType.GLOW_UP, new GlowUpDispatcher());
      dispatchers.put(ShaderType.BLOOM_DOWN, new BloomDownDispatcher());
      dispatchers.put(ShaderType.BLOOM_UP, new BloomUpDispatcher());
      dispatchers.put(ShaderType.BLOOM_COMPOSITE, new BloomCompositeDispatcher());
      dispatchers.put(ShaderType.MSDF, new MsdfDispatcher());
      dispatchers.put(ShaderType.TEXTURE_COL, new TextureColorShader());
      dispatchers.put(ShaderType.TEXTURE_ROUND, new TextureRoundShader());
      dispatchers.put(ShaderType.TRIANGLE, new TriangleShader());
      dispatchers.put(ShaderType.JUMP_FLOOD_OUTLINE, new JumpFloodOutlineDispatcher());
      dispatchers.put(ShaderType.JUMP_FLOOD_OUTLINE_BASE, new JumpFloodOutlineBaseDispatcher());
      dispatchers.put(ShaderType.SMOOTHING, new SmoothingDispatcher());
      dispatchers.put(ShaderType.KAWASE_FOG, new KawaseFogDispatcher());
      dispatchers.put(ShaderType.KAWASE_STENCIL, new KawaseStencilDispatcher());
      dispatchers.put(ShaderType.GRAYSCALE, new GrayscaleShader());

      for (ShaderDispatcher shaderDispatcher : dispatchers.values()) {
         shaderDispatcher.initialize();
      }
   }

   static {
      registerDefaults();
   }
}
