package net.minecraft.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map.Entry;

public interface IChatComponent extends Iterable<IChatComponent> {
   IChatComponent setChatStyle(ChatStyle var1);

   ChatStyle getChatStyle();

   IChatComponent appendText(String var1);

   IChatComponent appendSibling(IChatComponent var1);

   String getUnformattedTextForChat();

   String azV();

   String azW();

   List<IChatComponent> getSiblings();

   IChatComponent createCopy();

   class Serializer implements JsonDeserializer<IChatComponent>, JsonSerializer<IChatComponent> {
      private static final Gson GSON;

      public IChatComponent deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) throws JsonParseException {
         if (var1.isJsonPrimitive()) {
            return new ChatComponentText(var1.getAsString());
         }

         if (!var1.isJsonObject()) {
            if (var1.isJsonArray()) {
               JsonArray var12 = var1.getAsJsonArray();
               IChatComponent var13 = null;

               for (JsonElement var18 : var12) {
                  IChatComponent var19 = this.deserialize(var18, var18.getClass(), var3);
                  if (var13 == null) {
                     var13 = var19;
                  } else {
                     var13.appendSibling(var19);
                  }
               }

               return var13;
            } else {
               throw new JsonParseException("Don't know how to turn " + var1 + " into a Component");
            }
         } else {
            JsonObject var4 = var1.getAsJsonObject();
            ChatComponentStyle var5;
            if (var4.has("text")) {
               var5 = new ChatComponentText(var4.get("text").getAsString());
            } else if (var4.has("translate")) {
               String var6 = var4.get("translate").getAsString();
               if (var4.has("with")) {
                  JsonArray var7 = var4.getAsJsonArray("with");
                  Object[] var8 = new Object[var7.size()];

                  for (int var9 = 0; var9 < var8.length; var9++) {
                     var8[var9] = this.deserialize(var7.get(var9), var2, var3);
                     if (var8[var9] instanceof ChatComponentText var10 && var10.getChatStyle().isEmpty() && var10.getSiblings().isEmpty()) {
                        var8[var9] = var10.getChatComponentText_TextValue();
                     }
                  }

                  var5 = new ChatComponentTranslation(var6, var8);
               } else {
                  var5 = new ChatComponentTranslation(var6);
               }
            } else if (var4.has("score")) {
               JsonObject var14 = var4.getAsJsonObject("score");
               if (!var14.has("name") || !var14.has("objective")) {
                  throw new JsonParseException("A score component needs a least a name and an objective");
               }

               var5 = new ChatComponentScore(JsonUtils.getString(var14, "name"), JsonUtils.getString(var14, "objective"));
               if (var14.has("value")) {
                  ((ChatComponentScore)var5).setValue(JsonUtils.getString(var14, "value"));
               }
            } else {
               if (!var4.has("selector")) {
                  throw new JsonParseException("Don't know how to turn " + var1 + " into a Component");
               }

               var5 = new ChatComponentSelector(JsonUtils.getString(var4, "selector"));
            }

            if (var4.has("extra")) {
               JsonArray var15 = var4.getAsJsonArray("extra");
               if (var15.size() <= 0) {
                  throw new JsonParseException("Unexpected empty array of components");
               }

               for (int var17 = 0; var17 < var15.size(); var17++) {
                  var5.appendSibling(this.deserialize(var15.get(var17), var2, var3));
               }
            }

            var5.setChatStyle((ChatStyle)var3.deserialize(var1, ChatStyle.class));
            return var5;
         }
      }

      private void serializeChatStyle(ChatStyle var1, JsonObject var2, JsonSerializationContext var3) {
         JsonElement var4 = var3.serialize(var1);
         if (var4.isJsonObject()) {
            JsonObject var5 = (JsonObject)var4;

            for (Entry var7 : var5.entrySet()) {
               var2.add((String)var7.getKey(), (JsonElement)var7.getValue());
            }
         }
      }

      public JsonElement serialize(IChatComponent var1, Type var2, JsonSerializationContext var3) {
         if (var1 instanceof ChatComponentText && var1.getChatStyle().isEmpty() && var1.getSiblings().isEmpty()) {
            return new JsonPrimitive(((ChatComponentText)var1).getChatComponentText_TextValue());
         }

         JsonObject var4 = new JsonObject();
         if (!var1.getChatStyle().isEmpty()) {
            this.serializeChatStyle(var1.getChatStyle(), var4, var3);
         }

         if (!var1.getSiblings().isEmpty()) {
            JsonArray var5 = new JsonArray();

            for (IChatComponent var7 : var1.getSiblings()) {
               var5.add(this.serialize(var7, var7.getClass(), var3));
            }

            var4.add("extra", var5);
         }

         if (var1 instanceof ChatComponentText) {
            var4.addProperty("text", ((ChatComponentText)var1).getChatComponentText_TextValue());
         } else if (var1 instanceof ChatComponentTranslation var12) {
            var4.addProperty("translate", var12.getKey());
            if (var12.getFormatArgs() != null && var12.getFormatArgs().length > 0) {
               JsonArray var14 = new JsonArray();

               for (Object var11 : var12.getFormatArgs()) {
                  if (var11 instanceof IChatComponent) {
                     var14.add(this.serialize((IChatComponent)var11, var11.getClass(), var3));
                  } else {
                     var14.add(new JsonPrimitive(String.valueOf(var11)));
                  }
               }

               var4.add("with", var14);
            }
         } else if (var1 instanceof ChatComponentScore var13) {
            JsonObject var15 = new JsonObject();
            var15.addProperty("name", var13.getName());
            var15.addProperty("objective", var13.getObjective());
            var15.addProperty("value", var13.getUnformattedTextForChat());
            var4.add("score", var15);
         } else {
            if (!(var1 instanceof ChatComponentSelector var16)) {
               throw new IllegalArgumentException("Don't know how to serialize " + var1 + " as a Component");
            }

            var4.addProperty("selector", var16.getSelector());
         }

         return var4;
      }

      public static String componentToJson(IChatComponent var0) {
         return GSON.toJson(var0);
      }

      public static IChatComponent jsonToComponent(String var0) {
         return (IChatComponent)GSON.fromJson(var0, IChatComponent.class);
      }

      static {
         GsonBuilder var0 = new GsonBuilder();
         var0.registerTypeHierarchyAdapter(IChatComponent.class, new IChatComponent.Serializer());
         var0.registerTypeHierarchyAdapter(ChatStyle.class, new ChatStyle.Serializer());
         var0.registerTypeAdapterFactory(new EnumTypeAdapterFactory());
         GSON = var0.create();
      }
   }
}
