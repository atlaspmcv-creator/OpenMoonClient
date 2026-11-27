package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;

public class ServerListEntryLanScan implements GuiListExtended.IGuiListEntry {
   private final Minecraft mc = Minecraft.getMinecraft();

   @Override
   public void drawEntry(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      int var9 = var3 + var5 / 2 - this.mc.fontRendererObj.FONT_HEIGHT / 2;
      this.mc
         .fontRendererObj
         .b(
            I18n.format("lanServer.scanning"),
            this.mc.currentScreen.width / 2 - this.mc.fontRendererObj.getStringWidth(I18n.format("lanServer.scanning")) / 2,
            var9,
            16777215
         );

      String var10 = switch ((int)(Minecraft.getSystemTime() / 300L % 4L)) {
         default -> "O o o";
         case 1, 3 -> "o O o";
         case 2 -> "o o O";
      };
      this.mc
         .fontRendererObj
         .b(var10, this.mc.currentScreen.width / 2 - this.mc.fontRendererObj.getStringWidth(var10) / 2, var9 + this.mc.fontRendererObj.FONT_HEIGHT, 8421504);
   }

   @Override
   public void setSelected(int var1, int var2, int var3) {
   }

   @Override
   public boolean mousePressed(int var1, int var2, int var3, int var4, int var5, int var6) {
      return false;
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3, int var4, int var5, int var6) {
   }
}
