import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import org.apache.commons.io.IOUtils;

public class SimpleShaderTexture extends AbstractTexture {
   private final String texturePath;
   private static final IMetadataSerializer METADATA_SERIALIZER = makeMetadataSerializer();

   public SimpleShaderTexture(String text) {
      this.texturePath = text;
   }

   public void loadTexture(IResourceManager iResourceManager) throws IOException {
      this.deleteGlTexture();
      InputStream inputStream = Shaders.getShaderPackResourceStream(this.texturePath);
      if (inputStream == null) {
         throw new FileNotFoundException("Shader texture not found: " + this.texturePath);
      }

      try {
         BufferedImage bufferedImage = TextureUtil.readBufferedImage(inputStream);
         TextureMetadataSection textureMetadataSection = loadTextureMetadataSection(this.texturePath, new TextureMetadataSection(false, false, new ArrayList<>()));
         TextureUtil.uploadTextureImageAllocate(this.getGlTextureId(), bufferedImage, textureMetadataSection.getTextureBlur(), textureMetadataSection.getTextureClamp());
      } finally {
         IOUtils.closeQuietly(inputStream);
      }
   }

   public static TextureMetadataSection loadTextureMetadataSection(String text, TextureMetadataSection textureMetadataSection) {
      String text2 = text + ".mcmeta";
      String text3 = "texture";
      InputStream inputStream = Shaders.getShaderPackResourceStream(text2);
      if (inputStream != null) {
         BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

         TextureMetadataSection textureMetadataSection2;
         try {
            JsonObject jsonObject = JsonParser.parseReader(bufferedReader).getAsJsonObject();
            TextureMetadataSection textureMetadataSection3 = METADATA_SERIALIZER.parseMetadataSection(text3, jsonObject);
            if (textureMetadataSection3 == null) {
               return textureMetadataSection;
            }

            textureMetadataSection2 = textureMetadataSection3;
         } catch (RuntimeException runtimeException) {
            SMCLog.warning("Error reading metadata: " + text2);
            SMCLog.warning(runtimeException.getClass().getName() + ": " + runtimeException.getMessage());
            return textureMetadataSection;
         } finally {
            IOUtils.closeQuietly(bufferedReader);
            IOUtils.closeQuietly(inputStream);
         }

         return textureMetadataSection2;
      } else {
         return textureMetadataSection;
      }
   }

   private static IMetadataSerializer makeMetadataSerializer() {
      IMetadataSerializer iMetadataSerializer = new IMetadataSerializer();
      iMetadataSerializer.registerMetadataSectionType(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
      iMetadataSerializer.registerMetadataSectionType(new FontMetadataSectionSerializer(), FontMetadataSection.class);
      iMetadataSerializer.registerMetadataSectionType(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
      iMetadataSerializer.registerMetadataSectionType(new PackMetadataSectionSerializer(), PackMetadataSection.class);
      iMetadataSerializer.registerMetadataSectionType(new LanguageMetadataSectionSerializer(), LanguageMetadataSection.class);
      return iMetadataSerializer;
   }
}
