import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumWorldBlockLayer;

public class CustomBlockLayers {
   private static EnumWorldBlockLayer[] renderLayers = null;
   public static boolean active = false;

   public static EnumWorldBlockLayer getRenderLayer(IBlockState state) {
      if (renderLayers == null) {
         return null;
      } else if (state.getBlock().isOpaqueCube()) {
         return null;
      } else if (!(state instanceof BlockStateBase blockStateBase)) {
         return null;
      } else {
         int value = blockStateBase.Id();
         return value > 0 && value < renderLayers.length ? renderLayers[value] : null;
      }
   }

   public static void update() {
      renderLayers = null;
      active = false;
      ArrayList list = new ArrayList();
      String text = "optifine/block.properties";
      Properties properties = ResUtils.readProperties(text, "CustomBlockLayers");
      if (properties != null) {
         readLayers(text, properties, list);
      }

      if (OptiFineConfig.axp()) {
         PropertiesOrdered propertiesOrdered = BlockAliases.getBlockLayerPropertes();
         if (propertiesOrdered != null) {
            String text2 = "shaders/block.properties";
            readLayers(text2, propertiesOrdered, list);
         }
      }

      if (!list.isEmpty()) {
         renderLayers = (EnumWorldBlockLayer[])list.toArray(new EnumWorldBlockLayer[0]);
         active = true;
      }
   }

   private static void readLayers(String text, Properties properties, List<EnumWorldBlockLayer> list) {
      OptiFineConfig.dbg("CustomBlockLayers: " + text);
      readLayer("solid", EnumWorldBlockLayer.SOLID, properties, list);
      readLayer("cutout", EnumWorldBlockLayer.CUTOUT, properties, list);
      readLayer("cutout_mipped", EnumWorldBlockLayer.CUTOUT_MIPPED, properties, list);
      readLayer("translucent", EnumWorldBlockLayer.TRANSLUCENT, properties, list);
   }

   private static void readLayer(String text, EnumWorldBlockLayer enumWorldBlockLayer, Properties properties, List<EnumWorldBlockLayer> list) {
      String text2 = "layer." + text;
      String text3 = properties.getProperty(text2);
      if (text3 != null) {
         ConnectedParser connectedParser = new ConnectedParser("CustomBlockLayers");
         MatchBlock[] matchBlockArray = connectedParser.parseMatchBlocks(text3);
         if (matchBlockArray != null) {
            for (MatchBlock matchBlock : matchBlockArray) {
               int value = matchBlock.getBlockId();
               if (value > 0) {
                  while (list.size() < value + 1) {
                     list.add(null);
                  }

                  if (list.get(value) != null) {
                     OptiFineConfig.warn("CustomBlockLayers: Block layer is already set, block: " + value + ", layer: " + text);
                  }

                  list.set(value, enumWorldBlockLayer);
               }
            }
         }
      }
   }

   public static boolean isActive() {
      return active;
   }
}
