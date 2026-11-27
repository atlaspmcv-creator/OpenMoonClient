import java.util.HashMap;
import java.util.Map;

public class ShaderRegistry {
   private static final Map<ShaderType, ShaderDispatcher> Ev = new HashMap<>();

   public static ShaderDispatcher c(ShaderType shaderType) {
      return Ev.get(shaderType);
   }

   private static void vh() {
      Ev.put(ShaderType.RECTANGLE, new RectangleDispatcher());
      Ev.put(ShaderType.ROUNDED_RECTANGLE, new RoundedRectShader());
      Ev.put(ShaderType.TEXTURE, new TextureShader());
      Ev.put(ShaderType.OUTLINE_ROUNDED_RECTANGLE, new OutlineRoundedRectangleDispatcher());
      Ev.put(ShaderType.STEPPED_SHAPE, new SteppedShapeShader());
      Ev.put(ShaderType.GRADIENT, new GradientDispatcher());
      Ev.put(ShaderType.WORLD, new WorldShader());
      Ev.put(ShaderType.KAWASE_DOWN, new KawaseDownDispatcher());
      Ev.put(ShaderType.KAWASE_UP, new KawaseUpDispatcher());
      Ev.put(ShaderType.SDF_SHADOW, new SdfShadowShader());
      Ev.put(ShaderType.ENTITY_OUTLINE, new EntityOutlineDispatcher());
      Ev.put(ShaderType.GLOW_DOWN, new GlowDownDispatcher());
      Ev.put(ShaderType.GLOW_UP, new GlowUpDispatcher());
      Ev.put(ShaderType.BLOOM_DOWN, new BloomDownDispatcher());
      Ev.put(ShaderType.BLOOM_UP, new BloomUpDispatcher());
      Ev.put(ShaderType.BLOOM_COMPOSITE, new BloomCompositeDispatcher());
      Ev.put(ShaderType.MSDF, new MsdfDispatcher());
      Ev.put(ShaderType.TEXTURE_COL, new TextureColorShader());
      Ev.put(ShaderType.TEXTURE_ROUND, new TextureRoundShader());
      Ev.put(ShaderType.TRIANGLE, new TriangleShader());
      Ev.put(ShaderType.JUMP_FLOOD_OUTLINE, new JumpFloodOutlineDispatcher());
      Ev.put(ShaderType.JUMP_FLOOD_OUTLINE_BASE, new JumpFloodOutlineBaseDispatcher());
      Ev.put(ShaderType.SMOOTHING, new SmoothingDispatcher());
      Ev.put(ShaderType.KAWASE_FOG, new KawaseFogDispatcher());
      Ev.put(ShaderType.KAWASE_STENCIL, new KawaseStencilDispatcher());
      Ev.put(ShaderType.GRAYSCALE, new GrayscaleShader());

      for (ShaderDispatcher shaderDispatcher : Ev.values()) {
         shaderDispatcher.te();
      }
   }

   static {
      vh();
   }
}
