import java.io.BufferedReader;
import java.io.InputStream;
import java.io.StringReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL20;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class ShaderProgram {
   private static final Pattern includePattern = Pattern.compile("#include <(?<path>.*)>");
   private static final TaggedLogger logger = Logger.tag("engine/shaders");
   private int programId;

   public ShaderProgram(String text, String text2, boolean flag) {
      RenderBackend renderBackend = RenderBackendFactory.getBackend();
      int value = this.compileShader(text, 35633, renderBackend.getShaderSource(35633, this.loadShaderSource(text)));
      int value2 = this.compileShader(text2, 35632, renderBackend.getShaderSource(35632, this.loadShaderSource(text2)));
      if (value != -1 && value2 != -1) {
         this.programId = GL20.glCreateProgram();
         GL20.glAttachShader(this.programId, value);
         GL20.glAttachShader(this.programId, value2);
         if (flag) {
            logger.info("Enabling optional / secondary color for " + text + " and " + text2);
         }

         renderBackend.bindShaderLocations(this.programId, flag);
         GL20.glLinkProgram(this.programId);
         if (GL20.glGetProgrami(this.programId, 35714) != 1) {
            logger.error(
               "Failed to link shaders with vertex path: {} and fragment path: {} ({}): {}",
               new Object[]{text, text2, renderBackend.name(), GL20.glGetProgramInfoLog(this.programId, 2048)}
            );
            return;
         }

         logger.info("Successfully linked shaders with vertex path: {} and fragment path: {}", new Object[]{text, text2});
      }
   }

   public void use() {
      GL20.glUseProgram(this.programId);
   }

   private int compileShader(String text, int value, String text2) {
      int value2 = GL20.glCreateShader(value);
      GL20.glShaderSource(value2, text2);
      GL20.glCompileShader(value2);
      boolean flag = GL20.glGetShaderi(value2, 35713) == 1;
      if (!flag) {
         String text3 = GL20.glGetShaderInfoLog(value2, 2048);
         logger.error("Failed to compile shader {} ({}): {}", new Object[]{text, RenderBackendFactory.getBackend().name(), text3});
         return -1;
      } else {
         return value2;
      }
   }

   private String loadShaderSource(String text) {
      try {
         InputStream inputStream = this.getClass().getResourceAsStream(String.format("/engine/shaders/%s", text));
         if (inputStream == null) {
            logger.error("Could not find input shader file {}", new Object[]{text});
            return null;
         } else {
            byte[] byteValueArray = IOUtils.toByteArray(inputStream);
            return this.resolveIncludes(new String(byteValueArray));
         }
      } catch (java.io.IOException iOException) {
         throw new RuntimeException(iOException);
      }
   }

   private String resolveIncludes(String text) {
      StringBuilder stringBuilder = new StringBuilder();

      String text2;
      try (BufferedReader bufferedReader = new BufferedReader(new StringReader(text))) {
         while ((text2 = bufferedReader.readLine()) != null) {
            stringBuilder.append(text2.startsWith("#include") ? this.resolveInclude(text2) : text2).append("\n");
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      return stringBuilder.toString();
   }

   private String resolveInclude(String text) {
      Matcher matcher = includePattern.matcher(text);
      if (!matcher.matches()) {
         logger.error("Invalid import statement: {}", new Object[]{text});
         return text;
      } else {
         String text2 = matcher.group("path");
         return this.loadShaderSource(text2);
      }
   }

   @Generated
   public int getProgramId() {
      return this.programId;
   }
}
