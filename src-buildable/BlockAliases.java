import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class BlockAliases {
   private static BlockAlias[][] blockAliases = null;
   private static PropertiesOrdered blockLayerPropertes = null;
   private static boolean updateOnResourcesReloaded;

   public static int getBlockAliasId(int value, int value2) {
      if (blockAliases == null) {
         return value;
      }

      if (value >= 0 && value < blockAliases.length) {
         BlockAlias[] blockAliasArray = blockAliases[value];
         if (blockAliasArray != null) {
            for (BlockAlias blockAlias : blockAliasArray) {
               if (blockAlias.matches(value, value2)) {
                  return blockAlias.getBlockAliasId();
               }
            }
         }

         return value;
      } else {
         return value;
      }
   }

   public static void resourcesReloaded() {
      if (updateOnResourcesReloaded) {
         updateOnResourcesReloaded = false;
         update(Shaders.getShaderPack());
      }
   }

   public static void update(IShaderPack iShaderPack) {
      reset();
      if (iShaderPack != null) {
         ArrayList list = new ArrayList();
         String text = "/shaders/block.properties";
         InputStream inputStream = iShaderPack.getResourceAsStream(text);
         if (inputStream != null) {
            loadBlockAliases(inputStream, text, list);
         }

         if (list.size() > 0) {
            blockAliases = toArrays(list);
         }
      }
   }

   private static void loadBlockAliases(InputStream inputStream, String text, List<List<BlockAlias>> list) {
      if (inputStream != null) {
         try {
            inputStream = MacroProcessor.process(inputStream, text);
            PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
            propertiesOrdered.load(inputStream);
            inputStream.close();
            OptiFineConfig.dbg("[Shaders] Parsing block mappings: " + text);
            ConnectedParser connectedParser = new ConnectedParser("Shaders");

            for (String text2 : (Iterable<String>)(Iterable)propertiesOrdered.keySet()) {
               String text3 = propertiesOrdered.getProperty(text2);
               if (text2.startsWith("layer.")) {
                  if (blockLayerPropertes == null) {
                     blockLayerPropertes = new PropertiesOrdered();
                  }

                  blockLayerPropertes.put(text2, text3);
               } else {
                  String text4 = "block.";
                  if (!text2.startsWith(text4)) {
                     OptiFineConfig.warn("[Shaders] Invalid block ID: " + text2);
                  } else {
                     String text5 = StrUtils.removePrefix(text2, text4);
                     int value = OptiFineConfig.parseInt(text5, -1);
                     if (value < 0) {
                        OptiFineConfig.warn("[Shaders] Invalid block ID: " + text2);
                     } else {
                        MatchBlock[] matchBlockArray = connectedParser.parseMatchBlocks(text3);
                        if (matchBlockArray != null && matchBlockArray.length >= 1) {
                           BlockAlias blockAlias = new BlockAlias(value, matchBlockArray);
                           addToList(list, blockAlias);
                        } else {
                           OptiFineConfig.warn("[Shaders] Invalid block ID mapping: " + text2 + "=" + text3);
                        }
                     }
                  }
               }
            }
         } catch (IOException iOException) {
            OptiFineConfig.warn("[Shaders] Error reading: " + text);
         }
      }
   }

   private static void addToList(List<List<BlockAlias>> list, BlockAlias blockAlias) {
      int[] valueArray = blockAlias.getMatchBlockIds();

      for (int value : valueArray) {
         while (value >= list.size()) {
            list.add(null);
         }

         List list2 = (List)list.get(value);
         if (list2 == null) {
            list2 = new ArrayList();
            list.set(value, list2);
         }

         BlockAlias blockAlias2 = new BlockAlias(blockAlias.getBlockAliasId(), blockAlias.getMatchBlocks(value));
         list2.add(blockAlias2);
      }
   }

   private static BlockAlias[][] toArrays(List<List<BlockAlias>> list) {
      BlockAlias[][] blockAliasArray = new BlockAlias[list.size()][];

      for (int value = 0; value < blockAliasArray.length; value++) {
         List list2 = (List)list.get(value);
         if (list2 != null) {
            blockAliasArray[value] = (BlockAlias[])list2.toArray(new BlockAlias[0]);
         }
      }

      return blockAliasArray;
   }

   public static PropertiesOrdered getBlockLayerPropertes() {
      return blockLayerPropertes;
   }

   public static void reset() {
      blockAliases = null;
      blockLayerPropertes = null;
   }
}
