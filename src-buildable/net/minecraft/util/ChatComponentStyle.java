package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;

public abstract class ChatComponentStyle implements IChatComponent {
   protected List<IChatComponent> siblings = Lists.newArrayList();
   private ChatStyle style;

   @Override
   public IChatComponent appendSibling(IChatComponent var1) {
      var1.getChatStyle().setParentStyle(this.getChatStyle());
      this.siblings.add(var1);
      return this;
   }

   @Override
   public List<IChatComponent> getSiblings() {
      return this.siblings;
   }

   @Override
   public IChatComponent appendText(String var1) {
      return this.appendSibling(new ChatComponentText(var1));
   }

   @Override
   public IChatComponent setChatStyle(ChatStyle var1) {
      this.style = var1;

      for (IChatComponent var3 : this.siblings) {
         var3.getChatStyle().setParentStyle(this.getChatStyle());
      }

      return this;
   }

   @Override
   public ChatStyle getChatStyle() {
      if (this.style == null) {
         this.style = new ChatStyle();

         for (IChatComponent var2 : this.siblings) {
            var2.getChatStyle().setParentStyle(this.style);
         }
      }

      return this.style;
   }

   @Override
   public Iterator<IChatComponent> iterator() {
      return Iterators.concat(Iterators.forArray(new ChatComponentStyle[]{this}), createDeepCopyIterator(this.siblings));
   }

   @Override
   public final String azV() {
      StringBuilder var1 = new StringBuilder();
      this.a(var1, false);
      return var1.toString();
   }

   @Override
   public final String azW() {
      StringBuilder var1 = new StringBuilder();
      this.a(var1, true);
      return var1.toString();
   }

   protected void a(StringBuilder var1, boolean var2) {
      a(var1, this, var2);
      a(var1, this.siblings, var2);
   }

   protected static void a(StringBuilder var0, List<IChatComponent> var1, boolean var2) {
      int var3 = 0;

      for (int var4 = var1.size(); var3 < var4; var3++) {
         IChatComponent var5 = (IChatComponent)var1.get(var3);
         if (var5 instanceof ChatComponentStyle var6) {
            var6.a(var0, var2);
         } else {
            for (IChatComponent var8 : var5) {
               a(var0, var8, var2);
            }
         }
      }
   }

   private static void a(StringBuilder var0, IChatComponent var1, boolean var2) {
      if (var2) {
         var0.append(var1.getChatStyle().getFormattingCode());
         var0.append(var1.getUnformattedTextForChat());
         var0.append(EnumChatFormatting.RESET);
      } else {
         var0.append(var1.getUnformattedTextForChat());
      }
   }

   public static Iterator<IChatComponent> createDeepCopyIterator(Iterable<IChatComponent> var0) {
      Iterator var1 = Iterators.concat(Iterators.transform(var0.iterator(), Iterable::iterator));
      return Iterators.transform(var1, var0x -> {
         IChatComponent var1x = var0x.createCopy();
         var1x.setChatStyle(var1x.getChatStyle().createDeepCopy());
         return var1x;
      });
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof ChatComponentStyle var2) ? false : this.siblings.equals(var2.siblings) && this.getChatStyle().equals(var2.getChatStyle());
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.style.hashCode() + this.siblings.hashCode();
   }

   @Override
   public String toString() {
      return "BaseComponent{style=" + this.style + ", siblings=" + this.siblings + "}";
   }
}
