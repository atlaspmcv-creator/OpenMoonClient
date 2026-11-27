package net.minecraft.client.renderer.entity.layers;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public abstract class LayerArmorBase<T extends ModelBase> implements LayerRenderer<EntityLivingBase> {
   protected static final ResourceLocation ENCHANTED_ITEM_GLINT_RES = new ResourceLocation("textures/misc/enchanted_item_glint.png");
   protected T modelLeggings;
   protected T modelArmor;
   private final RendererLivingEntity<?> renderer;
   private final float alpha = 1.0F;
   private final float colorR = 1.0F;
   private final float colorG = 1.0F;
   private final float colorB = 1.0F;
   private boolean skipRenderGlint;
   private static final Map<String, ResourceLocation> ARMOR_TEXTURE_RES_MAP = Maps.newHashMap();
   private Glint glint;
   private static final ResourceLocation[][] apn = new ResourceLocation[ItemArmor.ArmorMaterial.values().length][4];

   public LayerArmorBase(RendererLivingEntity<?> var1) {
      this.renderer = var1;
      this.initArmor();
   }

   @Override
   public void doRenderLayer(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      fp var9 = new fp(var1);
      MoonClient.getInstance().getEventBus().publish(var9);
      if (!var9.cF()) {
         int var10 = 0;

         for (int var11 = 4; var11 >= 1; var11--) {
            if (this.a(var1, var2, var3, var4, var5, var6, var7, var8, var11)) {
               var10 |= 1 << var11;
            }
         }

         if (var10 != 0 && !ayx.p(var1)) {
            this.a(var1, var10, var2, var3, var4, var5, var6, var7, var8);
         }
      }
   }

   private T a(EntityLivingBase var1, int var2, float var3, float var4, float var5) {
      ModelBase var6 = this.getArmorModel(var2);
      var6.setModelAttributes(this.renderer.getMainModel());
      var6.setLivingAnimations(var1, var3, var4, var5);
      this.setModelPartVisible((T)var6, var2);
      return (T)var6;
   }

   private void a(EntityLivingBase var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (cak.axB()) {
         for (int var10 = 4; var10 >= 1; var10--) {
            if ((var2 & 1 << var10) != 0) {
               ItemStack var11 = this.getCurrentArmor(var1, var10);
               ModelBase var12 = this.a(var1, var10, var3, var4, var5);
               if (cnn.a(var1, var11, var12, var3, var4, var5, var6, var7, var8, var9)) {
                  var2 &= ~(1 << var10);
               }
            }
         }

         if (var2 == 0) {
            return;
         }
      }

      this.b(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @Override
   public boolean shouldCombineTextures() {
      return false;
   }

   private boolean a(EntityLivingBase var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      ItemStack var10 = this.getCurrentArmor(var1, var9);
      if (var10 != null && var10.getItem() instanceof ItemArmor var11) {
         ModelBase var18 = this.getArmorModel(var9);
         var18.setModelAttributes(this.renderer.getMainModel());
         var18.setLivingAnimations(var1, var2, var3, var4);
         this.setModelPartVisible((T)var18, var9);
         boolean var13 = this.isSlotForLeggings(var9);
         if (!cak.axB() || !cnn.a(var10, var13 ? 2 : 1, null)) {
            this.renderer.bindTexture(this.getArmorResource(var11, var13));
         }

         switch (var11.getArmorMaterial()) {
            case LEATHER:
               int var14 = var11.getColor(var10);
               float var15 = (var14 >> 16 & 0xFF) / 255.0F;
               float var16 = (var14 >> 8 & 0xFF) / 255.0F;
               float var17 = (var14 & 0xFF) / 255.0F;
               GlStateManager.color(1.0F * var15, 1.0F * var16, 1.0F * var17, 1.0F);
               var18.render(var1, var2, var3, var5, var6, var7, var8);
               if (!cak.axB() || !cnn.a(var10, var13 ? 2 : 1, "overlay")) {
                  this.renderer.bindTexture(this.getArmorResource(var11, var13, "overlay"));
               }
            case CHAIN:
            case IRON:
            case GOLD:
            case DIAMOND:
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               var18.render(var1, var2, var3, var5, var6, var7, var8);
         }

         return !this.skipRenderGlint && var10.isItemEnchanted();
      } else {
         return false;
      }
   }

   public ItemStack getCurrentArmor(EntityLivingBase var1, int var2) {
      return var1.getCurrentArmor(var2 - 1);
   }

   public T getArmorModel(int var1) {
      return this.isSlotForLeggings(var1) ? this.modelLeggings : this.modelArmor;
   }

   private boolean isSlotForLeggings(int var1) {
      return var1 == 2;
   }

   private void b(EntityLivingBase var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (Minecraft.getMinecraft().getRenderManager().Vy()) {
         if (!cak.axp() || !cwl.bhm) {
            float var10 = var1.ticksExisted + var5;
            this.renderer.bindTexture(ENCHANTED_ITEM_GLINT_RES);
            if (cak.axp()) {
               cwm.aOO();
            }

            GlStateManager.RH();
            GlStateManager.depthFunc(514);
            GlStateManager.depthMask(false);
            float var11 = 0.5F;
            GlStateManager.color(var11, var11, var11, 1.0F);
            if (this.glint == null) {
               this.glint = MoonClient.getInstance().getModuleManager().getByClass(Glint.class);
            }

            for (int var12 = 0; var12 < 2; var12++) {
               GlStateManager.disableLighting();
               GlStateManager.blendFunc(768, 1);
               if (this.glint.isEnabled()) {
                  int var13 = this.glint.color.getValue();
                  float var14 = (var13 >> 16 & 0xFF) / 255.0F;
                  float var15 = (var13 >> 8 & 0xFF) / 255.0F;
                  float var16 = (var13 & 0xFF) / 255.0F;
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  GlStateManager.color(var14, var15, var16, 1.0F);
               } else {
                  float var17 = 0.76F;
                  GlStateManager.color(0.5F * var17, 0.25F * var17, 0.8F * var17, 1.0F);
               }

               GlStateManager.matrixMode(5890);
               GlStateManager.loadIdentity();
               float var18 = 0.33333334F;
               GlStateManager.scale(var18, var18, var18);
               GlStateManager.rotate(30.0F - var12 * 60.0F, 0.0F, 0.0F, 1.0F);
               GlStateManager.translate(0.0F, var10 * (0.001F + var12 * 0.003F) * 20.0F, 0.0F);
               GlStateManager.matrixMode(5888);

               for (int var19 = 4; var19 >= 1; var19--) {
                  if ((var2 & 1 << var19) != 0) {
                     ModelBase var20 = this.a(var1, var19, var3, var4, var5);
                     var20.render(var1, var3, var4, var6, var7, var8, var9);
                  }
               }
            }

            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            GlStateManager.matrixMode(5888);
            GlStateManager.enableLighting();
            GlStateManager.depthMask(true);
            GlStateManager.depthFunc(515);
            GlStateManager.RG();
            if (cak.axp()) {
               cwm.aOP();
            }
         }
      }
   }

   private ResourceLocation getArmorResource(ItemArmor var1, boolean var2) {
      return this.getArmorResource(var1, var2, null);
   }

   private ResourceLocation getArmorResource(ItemArmor var1, boolean var2, String var3) {
      if (var3 != null && !"overlay".equals(var3)) {
         return this.b(var1, var2, var3);
      }

      ResourceLocation[] var4 = apn[var1.getArmorMaterial().ordinal()];
      int var5 = (var2 ? 1 : 0) | (var3 != null ? 2 : 0);
      ResourceLocation var6 = var4[var5];
      if (var6 == null) {
         var6 = this.b(var1, var2, var3);
         var4[var5] = var6;
      }

      return var6;
   }

   private ResourceLocation b(ItemArmor var1, boolean var2, String var3) {
      String var4 = String.format(
         "textures/models/armor/%s_layer_%d%s.png", var1.getArmorMaterial().getName(), var2 ? 2 : 1, var3 == null ? "" : String.format("_%s", var3)
      );
      ResourceLocation var5 = ARMOR_TEXTURE_RES_MAP.get(var4);
      if (var5 == null) {
         var5 = new ResourceLocation(var4);
         ARMOR_TEXTURE_RES_MAP.put(var4, var5);
      }

      return var5;
   }

   protected abstract void initArmor();

   protected abstract void setModelPartVisible(T var1, int var2);

   protected T getArmorModelHook(EntityLivingBase var1, ItemStack var2, int var3, T var4) {
      return (T)var4;
   }

   public ResourceLocation getArmorResource(Entity var1, ItemStack var2, int var3, String var4) {
      ItemArmor var5 = (ItemArmor)var2.getItem();
      String var6 = var5.getArmorMaterial().getName();
      String var7 = "minecraft";
      int var8 = var6.indexOf(58);
      if (var8 != -1) {
         var7 = var6.substring(0, var8);
         var6 = var6.substring(var8 + 1);
      }

      String var9 = String.format(
         "%s:textures/models/armor/%s_layer_%d%s.png", var7, var6, this.isSlotForLeggings(var3) ? 2 : 1, var4 == null ? "" : String.format("_%s", var4)
      );
      ResourceLocation var10 = ARMOR_TEXTURE_RES_MAP.get(var9);
      if (var10 == null) {
         var10 = new ResourceLocation(var9);
         ARMOR_TEXTURE_RES_MAP.put(var9, var10);
      }

      return var10;
   }
}
