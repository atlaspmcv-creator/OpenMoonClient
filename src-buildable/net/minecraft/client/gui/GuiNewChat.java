package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiNewChat extends Gui {
   private static final Logger logger = LogManager.getLogger();
   private final Minecraft mc;
   private final List<String> sentMessages = Lists.newArrayList();
   private final List<ChatLine> chatLines = Lists.newArrayList();
   private final List<ChatLine> drawnChatLines = Lists.newArrayList();
   private int scrollPos;
   private boolean isScrolled;
   private CustomMinecraft customMinecraft;

   public GuiNewChat(Minecraft var1) {
      this.mc = var1;
   }

   public void drawChat(int var1) {
      if (this.mc.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN) {
         int var2 = this.getLineCount();
         boolean var3 = false;
         int var4 = 0;
         int var5 = this.drawnChatLines.size();
         float var6 = this.mc.gameSettings.chatOpacity * 0.9F + 0.1F;
         if (var5 > 0) {
            if (this.getChatOpen()) {
               var3 = true;
            }

            float var7 = this.getChatScale();
            int var8 = MathHelper.ceiling_float_int(this.getChatWidth() / var7);
            GlStateManager.pushMatrix();
            GlStateManager.translate(2.0F, 20.0F, 0.0F);
            GlStateManager.scale(var7, var7, 1.0F);

            for (int var9 = 0; var9 + this.scrollPos < this.drawnChatLines.size() && var9 < var2; var9++) {
               ChatLine var10 = this.drawnChatLines.get(var9 + this.scrollPos);
               if (var10 != null) {
                  int var11 = var1 - var10.getUpdatedCounter();
                  if (var11 < 200 || var3) {
                     double var12 = var11 / 200.0;
                     var12 = 1.0 - var12;
                     var12 *= 10.0;
                     var12 = MathHelper.P(var12, 0.0, 1.0);
                     var12 *= var12;
                     int var14 = (int)(255.0 * var12);
                     if (var3) {
                        var14 = 255;
                     }

                     var14 = (int)(var14 * var6);
                     var4++;
                     if (var14 > 3) {
                        byte var15 = 0;
                        int var16 = -var9 * 9;
                        drawRect(var15, var16 - 9, var15 + var8 + 4, var16, var14 / 2 << 24);
                        String var17 = var10.getChatComponent().azW();
                        GlStateManager.RH();
                        this.mc.fontRendererObj.drawStringWithShadow(var17, var15, var16 - 8, 16777215 + (var14 << 24));
                        GlStateManager.Rz();
                        GlStateManager.RG();
                     }
                  }
               }
            }

            if (var3) {
               int var18 = this.mc.fontRendererObj.FONT_HEIGHT;
               GlStateManager.translate(-3.0F, 0.0F, 0.0F);
               int var19 = var5 * var18 + var5;
               int var20 = var4 * var18 + var4;
               int var25 = this.scrollPos * var20 / var5;
               int var13 = var20 * var20 / var19;
               if (var19 != var20) {
                  int var27 = var25 > 0 ? 170 : 96;
                  int var28 = this.isScrolled ? 13382451 : 3355562;
                  drawRect(0, -var25, 2, -var25 - var13, var28 + (var27 << 24));
                  drawRect(2, -var25, 1, -var25 - var13, 13421772 + (var27 << 24));
               }
            }

            GlStateManager.popMatrix();
         }
      }
   }

   public void clearChatMessages() {
      this.drawnChatLines.clear();
      this.chatLines.clear();
      this.sentMessages.clear();
   }

   public void printChatMessage(IChatComponent var1) {
      this.printChatMessageWithOptionalDeletion(var1, 0);
   }

   public void printChatMessageWithOptionalDeletion(IChatComponent var1, int var2) {
      this.setChatLine(var1, var2, this.mc.ingameGUI.getUpdateCounter(), false);
      logger.info("[CHAT] " + var1.azV());
   }

   private void setChatLine(IChatComponent var1, int var2, int var3, boolean var4) {
      if (this.customMinecraft == null) {
         this.customMinecraft = MoonClient.getInstance().getModuleManager().getByClass(CustomMinecraft.class);
      }

      if (var2 != 0) {
         this.deleteChatLine(var2);
      }

      int var5 = MathHelper.floor_float(this.getChatWidth() / this.getChatScale());
      List var6 = GuiUtilRenderComponents.a(
         var1,
         var5,
         this.mc.fontRendererObj,
         false,
         false,
         this.customMinecraft.isEnabled() && this.customMinecraft.chat.getValue(),
         MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM)
      );
      boolean var7 = this.getChatOpen();

      for (IChatComponent var9 : var6) {
         if (var7 && this.scrollPos > 0) {
            this.isScrolled = true;
            this.scroll(1);
         }

         this.drawnChatLines.add(0, new ChatLine(var3, var9, var2));
      }

      while (this.drawnChatLines.size() > 100) {
         this.drawnChatLines.remove(this.drawnChatLines.size() - 1);
      }

      if (!var4) {
         this.chatLines.add(0, new ChatLine(var3, var1, var2));

         while (this.chatLines.size() > 100) {
            this.chatLines.remove(this.chatLines.size() - 1);
         }
      }
   }

   public void refreshChat() {
      this.drawnChatLines.clear();
      this.resetScroll();

      for (int var1 = this.chatLines.size() - 1; var1 >= 0; var1--) {
         ChatLine var2 = this.chatLines.get(var1);
         this.setChatLine(var2.getChatComponent(), var2.getChatLineID(), var2.getUpdatedCounter(), true);
      }
   }

   public List<String> getSentMessages() {
      return this.sentMessages;
   }

   public void addToSentMessages(String var1) {
      if (this.sentMessages.isEmpty() || !this.sentMessages.get(this.sentMessages.size() - 1).equals(var1)) {
         this.sentMessages.add(var1);
      }
   }

   public void resetScroll() {
      this.scrollPos = 0;
      this.isScrolled = false;
   }

   public void scroll(int var1) {
      this.scrollPos += var1;
      int var2 = this.drawnChatLines.size();
      if (this.scrollPos > var2 - this.getLineCount()) {
         this.scrollPos = var2 - this.getLineCount();
      }

      if (this.scrollPos <= 0) {
         this.scrollPos = 0;
         this.isScrolled = false;
      }
   }

   public IChatComponent getChatComponent(int var1, int var2) {
      if (!this.getChatOpen()) {
         return null;
      }

      if (this.customMinecraft == null) {
         this.customMinecraft = MoonClient.getInstance().getModuleManager().getByClass(CustomMinecraft.class);
      }

      byte var3 = 9;
      boolean var4 = this.customMinecraft.chat.getValue() && this.customMinecraft.isEnabled();
      Font var5 = MoonClient.getInstance().getMsdfFonts().a(FontType.INTER_MEDIUM);
      ScaledResolution var6 = new ScaledResolution(this.mc);
      int var7 = var6.getScaleFactor();
      float var8 = this.getChatScale();
      int var9 = var1 / var7 - 3;
      int var10 = var2 / var7 - 27;
      var9 = MathHelper.floor_float(var9 / var8);
      var10 = MathHelper.floor_float(var10 / var8);
      if (var9 >= 0 && var10 >= 0) {
         int var11 = Math.min(this.getLineCount(), this.drawnChatLines.size());
         float var12 = var4 ? Math.round(var5.M(var3)) : this.mc.fontRendererObj.FONT_HEIGHT;
         if (var9 <= MathHelper.floor_float(this.getChatWidth() / this.getChatScale()) && var10 < var12 * var11 + var11) {
            int var13 = (int)(var10 / var12 + this.scrollPos);
            if (var13 >= 0 && var13 < this.drawnChatLines.size()) {
               ChatLine var14 = this.drawnChatLines.get(var13);
               int var15 = 0;

               for (IChatComponent var17 : var14.getChatComponent()) {
                  if (var17 instanceof ChatComponentText) {
                     var15 = (int)(
                        var15
                           + (
                              var4
                                 ? var5.a(GuiUtilRenderComponents.func_178909_a(((ChatComponentText)var17).getChatComponentText_TextValue(), false), var3)
                                 : this.mc
                                    .fontRendererObj
                                    .getStringWidth(GuiUtilRenderComponents.func_178909_a(((ChatComponentText)var17).getChatComponentText_TextValue(), false))
                           )
                     );
                     if (var15 > var9) {
                        return var17;
                     }
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public boolean getChatOpen() {
      return this.mc.currentScreen instanceof GuiChat;
   }

   public void deleteChatLine(int var1) {
      Iterator var2 = this.drawnChatLines.iterator();

      while (var2.hasNext()) {
         ChatLine var3 = (ChatLine)var2.next();
         if (var3.getChatLineID() == var1) {
            var2.remove();
         }
      }

      var2 = this.chatLines.iterator();

      while (var2.hasNext()) {
         ChatLine var5 = (ChatLine)var2.next();
         if (var5.getChatLineID() == var1) {
            var2.remove();
            break;
         }
      }
   }

   public int getChatWidth() {
      return calculateChatboxWidth(this.mc.gameSettings.chatWidth);
   }

   public int getChatHeight() {
      return calculateChatboxHeight(this.getChatOpen() ? this.mc.gameSettings.chatHeightFocused : this.mc.gameSettings.chatHeightUnfocused);
   }

   public float getChatScale() {
      return this.mc.gameSettings.chatScale;
   }

   public static int calculateChatboxWidth(float var0) {
      short var1 = 320;
      byte var2 = 40;
      return MathHelper.floor_float(var0 * (var1 - var2) + var2);
   }

   public static int calculateChatboxHeight(float var0) {
      short var1 = 180;
      byte var2 = 20;
      return MathHelper.floor_float(var0 * (var1 - var2) + var2);
   }

   public int getLineCount() {
      return this.getChatHeight() / 9;
   }

   @Generated
   public Minecraft MK() {
      return this.mc;
   }

   @Generated
   public List<String> ML() {
      return this.sentMessages;
   }

   @Generated
   public List<ChatLine> MM() {
      return this.chatLines;
   }

   @Generated
   public List<ChatLine> MN() {
      return this.drawnChatLines;
   }

   @Generated
   public int MO() {
      return this.scrollPos;
   }

   @Generated
   public boolean MP() {
      return this.isScrolled;
   }

   @Generated
   public CustomMinecraft MQ() {
      return this.customMinecraft;
   }
}
