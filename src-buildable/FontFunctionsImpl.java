import com.moon.scripting.api.enums.CustomFontType;
import com.moon.scripting.api.functions.FontFunctions;
import net.minecraft.client.Minecraft;

public class FontFunctionsImpl implements FontFunctions {
   private static final Minecraft minecraft = Minecraft.getMinecraft();

   public float minecraft_width(String text) {
      return minecraft.fontRendererObj.getStringWidth(text);
   }

   public float minecraft_height() {
      return minecraft.fontRendererObj.FONT_HEIGHT;
   }

   public float width(CustomFontType customFontType, float floatValue, String text) {
      FontType fontType = FontTypeConverter.convert(customFontType);
      return MoonClient.getInstance().getMsdfFonts().getFont(fontType).getStringWidth(text, floatValue);
   }

   public float height(CustomFontType customFontType, float floatValue, String text) {
      FontType fontType = FontTypeConverter.convert(customFontType);
      return MoonClient.getInstance().getMsdfFonts().getFont(fontType).getStringHeight(text, floatValue);
   }
}
