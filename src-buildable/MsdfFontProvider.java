import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.InputStream;
import java.io.InputStreamReader;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MsdfFontProvider {
   private static final TaggedLogger logger = Logger.tag("engine/font/msdf/provider");
   private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private static final String pathFormat = "/engine/font/msdf/%s";
   private GlyphProvider glyphProvider;
   private ResourceLocation texture;
   private FontData fontData;

   public void load(String text) {
      InputStream inputStream = this.getClass().getResourceAsStream(String.format("/engine/font/msdf/%s", text + ".json"));
      if (inputStream == null) {
         logger.error("Could not read msdf font file " + text + ".json");
      } else {
         try {
            this.texture = new ResourceLocation(text + ".png");
            Minecraft.getMinecraft().getTextureManager().f(this.texture);
            GL11.glTexParameterf(3553, 10241, 9729.0F);
            GL11.glTexParameterf(3553, 10240, 9729.0F);
            GlStateManager.bindTexture(0);
            this.fontData = (FontData)gson.fromJson(new InputStreamReader(inputStream), FontData.class);
            if (this.fontData == null) {
               logger.error("Could not parse font info " + text + ".json");
            }
         } catch (Exception exception) {
            logger.error("Could not parse font info " + text + ".json", new Object[]{exception});
         }

         this.glyphProvider = new GlyphProvider(this, text);
         this.glyphProvider.buildCache();
      }
   }

   @Generated
   public GlyphProvider getGlyphProvider() {
      return this.glyphProvider;
   }

   @Generated
   public ResourceLocation getTexture() {
      return this.texture;
   }

   @Generated
   public FontData getFontData() {
      return this.fontData;
   }
}
