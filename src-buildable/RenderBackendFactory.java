import java.util.Locale;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.Platform;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public final class RenderBackendFactory {
   public static final String rendererProperty = "moon.renderer";
   private static final TaggedLogger logger = Logger.tag("engine/backend");
   private static RenderBackend backend;

   public static RenderBackend getBackend() {
      if (backend == null) {
         backend = createBackend();
         logger.info("Using {} render backend", new Object[]{backend.name()});
      }

      return backend;
   }

   public static boolean isLegacy() {
      return getBackend() instanceof LegacyRenderBackend;
   }

   private static RenderBackend createBackend() {
      String text = System.getProperty("moon.renderer");
      if (text != null) {
         switch (text.trim().toLowerCase(Locale.ROOT)) {
            case "core":
               return new CoreRenderBackend();
            case "legacy":
               return new LegacyRenderBackend();
            default:
               logger.warn("Unknown render backend '{}' in -D{}, detecting automatically", new Object[]{text, "moon.renderer"});
         }
      }

      if (Platform.get() == Platform.MACOSX) {
         return new LegacyRenderBackend();
      } else {
         GLCapabilities gLCapabilities = GL.getCapabilities();
         if (!gLCapabilities.OpenGL33) {
            logger.warn("Context does not support OpenGL 3.3, falling back to the legacy render backend");
            return new LegacyRenderBackend();
         } else {
            return new CoreRenderBackend();
         }
      }
   }
}
