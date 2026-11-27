import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.settings.GameSettings;

public class TooltipProviderShaderOptions extends TooltipProviderOptions {
   @Override
   public String[] getTooltipLines(GuiButton guiButton, int value) {
      if (guiButton instanceof GuiButtonShaderOption guiButtonShaderOption) {
         ShaderOption shaderOption = guiButtonShaderOption.getShaderOption();
         return this.makeTooltipLines(shaderOption, value);
      } else {
         return null;
      }
   }

   private String[] makeTooltipLines(ShaderOption shaderOption, int value) {
      String text = shaderOption.getNameText();
      String text2 = OptiFineConfig.normalize(shaderOption.getDescriptionText()).trim();
      String[] textArray = this.splitDescription(text2);
      GameSettings gameSettings = OptiFineConfig.axq();
      String text3 = null;
      if (!text.equals(shaderOption.getName()) && gameSettings.advancedItemTooltips) {
         text3 = "§8" + Lang.get("of.general.id") + ": " + shaderOption.getName();
      }

      String text4 = null;
      if (shaderOption.getPaths() != null && gameSettings.advancedItemTooltips) {
         text4 = "§8" + Lang.get("of.general.from") + ": " + OptiFineConfig.arrayToString(shaderOption.getPaths());
      }

      String text5 = null;
      if (shaderOption.getValueDefault() != null && gameSettings.advancedItemTooltips) {
         String text6 = shaderOption.isEnabled() ? shaderOption.getValueText(shaderOption.getValueDefault()) : Lang.get("of.general.ambiguous");
         text5 = "§8" + Lang.getDefault() + ": " + text6;
      }

      ArrayList list = new ArrayList();
      list.add(text);
      list.addAll(Arrays.asList(textArray));
      if (text3 != null) {
         list.add(text3);
      }

      if (text4 != null) {
         list.add(text4);
      }

      if (text5 != null) {
         list.add(text5);
      }

      return this.makeTooltipLines(value, list);
   }

   private String[] splitDescription(String text) {
      if (text.length() == 0) {
         return new String[0];
      }

      text = StrUtils.removePrefix(text, "//");
      String[] textArray = text.split("\\. ");

      for (int value = 0; value < textArray.length; value++) {
         textArray[value] = "- " + textArray[value].trim();
         textArray[value] = StrUtils.removeSuffix(textArray[value], ".");
      }

      return textArray;
   }

   private String[] makeTooltipLines(int value, List<String> list) {
      FontRenderer fontRenderer = OptiFineConfig.getMinecraft().fontRendererObj;
      ArrayList list2 = new ArrayList();

      for (String text : list) {
         if (text != null && text.length() > 0) {
            list2.addAll(fontRenderer.listFormattedStringToWidth(text, value));
         }
      }

      return (String[])list2.toArray(new String[0]);
   }
}
