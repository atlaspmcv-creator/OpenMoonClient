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
   private static final TaggedLogger Jp = Logger.tag("engine/font/msdf/provider");
   private static final Gson Jq = new GsonBuilder().setPrettyPrinting().create();
   private static final String Jr = "/engine/font/msdf/%s";
   private GlyphProvider Js;
   private ResourceLocation Jt;
   private FontData Ju;

   public void aR(String text) {
      InputStream inputStream = this.getClass().getResourceAsStream(String.format("/engine/font/msdf/%s", text + ".json"));
      if (inputStream == null) {
         Jp.error("Could not read msdf font file " + text + ".json");
      } else {
         try {
            this.Jt = new ResourceLocation(text + ".png");
            Minecraft.getMinecraft().getTextureManager().f(this.Jt);
            GL11.glTexParameterf(3553, 10241, 9729.0F);
            GL11.glTexParameterf(3553, 10240, 9729.0F);
            GlStateManager.bindTexture(0);
            this.Ju = (FontData)Jq.fromJson(new InputStreamReader(inputStream), FontData.class);
            if (this.Ju == null) {
               Jp.error("Could not parse font info " + text + ".json");
            }
         } catch (Exception exception) {
            Jp.error("Could not parse font info " + text + ".json", new Object[]{exception});
         }

         this.Js = new GlyphProvider(this, text);
         this.Js.xq();
      }
   }

   @Generated
   public GlyphProvider xn() {
      return this.Js;
   }

   @Generated
   public ResourceLocation xo() {
      return this.Jt;
   }

   @Generated
   public FontData xp() {
      return this.Ju;
   }
}
