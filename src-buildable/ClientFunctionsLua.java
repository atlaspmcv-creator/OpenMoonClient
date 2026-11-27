import com.moon.scripting.api.functions.ClientFunctions;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.d;
import org.lwjgl.input.e;

public class ClientFunctionsLua implements ClientFunctions {
   private static final Minecraft minecraft = Minecraft.getMinecraft();
   private static final Map<String, String> colorReplacements = new HashMap<>();
   private KillAura killAura;
   private EffectsManager effectsManager;

   public void print(String text) {
      for (String text2 : colorReplacements.keySet()) {
         String text3 = colorReplacements.get(text2);
         text = text.replaceAll(text2, text3);
      }

      ChatUtils.sendMessage(text);
   }

   public void message(String text) {
      if (minecraft.thePlayer != null) {
         minecraft.thePlayer.cD(text);
      }
   }

   public void set_timer_speed(double doubleValue) {
      Minecraft.getMinecraft().timer.timerSpeed = (float)doubleValue;
   }

   public void force_effects_redraw() {
      if (this.effectsManager == null) {
         this.effectsManager = MoonClient.getInstance().getEffectsManager();
      }

      this.effectsManager.getShadowRenderer().invalidate();
      this.effectsManager.getBlurRenderer().y(true);
   }

   public boolean is_key_down(int value) {
      return d.kR(value);
   }

   public boolean is_mouse_down(int value) {
      return e.kU(value);
   }

   public int fps() {
      return Minecraft.IC();
   }

   public long time() {
      return System.currentTimeMillis();
   }

   public int current_kill_aura_target() {
      if (this.killAura == null) {
         this.killAura = MoonClient.getInstance().getModuleManager().getByClass(KillAura.class);
      }

      return this.killAura.getTargetSelector().getTarget() == null ? -1 : this.killAura.getTargetSelector().getTarget().getEntityId();
   }

   public float get_scaled_width() {
      return ScaledResolutionManager.getScaledResolution().getScaledWidth();
   }

   public float get_scaled_height() {
      return ScaledResolutionManager.getScaledResolution().getScaledHeight();
   }

   public float get_width() {
      return minecraft.displayWidth;
   }

   public float get_height() {
      return minecraft.displayHeight;
   }

   static {
      colorReplacements.put("§0", "<black>");
      colorReplacements.put("§1", "<dark_blue>");
      colorReplacements.put("§2", "<dark_green>");
      colorReplacements.put("§3", "<dark_aqua>");
      colorReplacements.put("§4", "<dark_red>");
      colorReplacements.put("§5", "<dark_purple>");
      colorReplacements.put("§6", "<gold>");
      colorReplacements.put("§7", "<gray>");
      colorReplacements.put("§8", "<dark_gray>");
      colorReplacements.put("§9", "<blue>");
      colorReplacements.put("§a", "<green>");
      colorReplacements.put("§b", "<aqua>");
      colorReplacements.put("§c", "<red>");
      colorReplacements.put("§d", "<light_purple>");
      colorReplacements.put("§e", "<yellow>");
      colorReplacements.put("§f", "<white>");
      colorReplacements.put("§k", "<obfuscated>");
      colorReplacements.put("§l", "<bold>");
      colorReplacements.put("§m", "<strikethrough>");
      colorReplacements.put("§n", "<underline>");
      colorReplacements.put("§o", "<italic>");
      colorReplacements.put("§r", "<reset>");
   }
}
