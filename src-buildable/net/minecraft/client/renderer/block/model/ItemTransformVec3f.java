package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.l;

public class ItemTransformVec3f {
   public static final ItemTransformVec3f DEFAULT = new ItemTransformVec3f(new l(), new l(), new l(1.0F, 1.0F, 1.0F));
   public final l rotation;
   public final l translation;
   public final l scale;

   public ItemTransformVec3f(l var1, l var2, l var3) {
      this.rotation = new l(var1);
      this.translation = new l(var2);
      this.scale = new l(var3);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      }

      if (this.getClass() != var1.getClass()) {
         return false;
      }

      ItemTransformVec3f var2 = (ItemTransformVec3f)var1;
      return this.rotation.equals(var2.rotation) && this.scale.equals(var2.scale) && this.translation.equals(var2.translation);
   }

   @Override
   public int hashCode() {
      int var1 = this.rotation.hashCode();
      var1 = 31 * var1 + this.translation.hashCode();
      return 31 * var1 + this.scale.hashCode();
   }

   static class Deserializer implements JsonDeserializer<ItemTransformVec3f> {
      private static final l ano = new l(0.0F, 0.0F, 0.0F);
      private static final l anp = new l(0.0F, 0.0F, 0.0F);
      private static final l anq = new l(1.0F, 1.0F, 1.0F);

      public ItemTransformVec3f deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         JsonObject var4 = var1.getAsJsonObject();
         l var5 = this.a(var4, "rotation", ano);
         l var6 = this.a(var4, "translation", anp);
         var6.fE(0.0625F);
         var6.x = MathHelper.clamp_float(var6.x, -1.5F, 1.5F);
         var6.y = MathHelper.clamp_float(var6.y, -1.5F, 1.5F);
         var6.z = MathHelper.clamp_float(var6.z, -1.5F, 1.5F);
         l var7 = this.a(var4, "scale", anq);
         var7.x = MathHelper.clamp_float(var7.x, -4.0F, 4.0F);
         var7.y = MathHelper.clamp_float(var7.y, -4.0F, 4.0F);
         var7.z = MathHelper.clamp_float(var7.z, -4.0F, 4.0F);
         return new ItemTransformVec3f(var5, var6, var7);
      }

      private l a(JsonObject var1, String var2, l var3) {
         if (!var1.has(var2)) {
            return var3;
         }

         JsonArray var4 = JsonUtils.getJsonArray(var1, var2);
         if (var4.size() != 3) {
            throw new JsonParseException("Expected 3 " + var2 + " values, found: " + var4.size());
         }

         float[] var5 = new float[3];

         for (int var6 = 0; var6 < var5.length; var6++) {
            var5[var6] = JsonUtils.getFloat(var4.get(var6), var2 + "[" + var6 + "]");
         }

         return new l(var5[0], var5[1], var5[2]);
      }
   }
}
