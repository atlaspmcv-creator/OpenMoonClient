import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;

public class ConnectedTextures {
   private static Map[] spriteQuadMaps = null;
   private static Map[] spriteQuadFullMaps = null;
   private static Map[][] spriteQuadCompactMaps = null;
   private static ConnectedProperties[][] blockProperties = null;
   private static ConnectedProperties[][] tileProperties = null;
   private static boolean multipass = false;
   protected static final int UNKNOWN = -1;
   protected static final int Y_NEG_DOWN = 0;
   protected static final int Y_POS_UP = 1;
   protected static final int Z_NEG_NORTH = 2;
   protected static final int Z_POS_SOUTH = 3;
   protected static final int X_NEG_WEST = 4;
   protected static final int X_POS_EAST = 5;
   private static final int Y_AXIS = 0;
   private static final int Z_AXIS = 1;
   private static final int X_AXIS = 2;
   public static final IBlockState AIR_DEFAULT_STATE = Blocks.air.getDefaultState();
   private static TextureAtlasSprite emptySprite = null;
   private static final BlockDir[] SIDES_Y_NEG_DOWN = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.NORTH, BlockDir.SOUTH};
   private static final BlockDir[] SIDES_Y_POS_UP = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.SOUTH, BlockDir.NORTH};
   private static final BlockDir[] SIDES_Z_NEG_NORTH = new BlockDir[]{BlockDir.EAST, BlockDir.WEST, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_Z_POS_SOUTH = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_X_NEG_WEST = new BlockDir[]{BlockDir.NORTH, BlockDir.SOUTH, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_X_POS_EAST = new BlockDir[]{BlockDir.SOUTH, BlockDir.NORTH, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.UP, BlockDir.DOWN};
   private static final BlockDir[] SIDES_X_POS_EAST_X_AXIS = new BlockDir[]{BlockDir.NORTH, BlockDir.SOUTH, BlockDir.UP, BlockDir.DOWN};
   private static final BlockDir[] EDGES_Y_NEG_DOWN = new BlockDir[]{BlockDir.NORTH_EAST, BlockDir.NORTH_WEST, BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST};
   private static final BlockDir[] EDGES_Y_POS_UP = new BlockDir[]{BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST, BlockDir.NORTH_EAST, BlockDir.NORTH_WEST};
   private static final BlockDir[] EDGES_Z_NEG_NORTH = new BlockDir[]{BlockDir.DOWN_WEST, BlockDir.DOWN_EAST, BlockDir.UP_WEST, BlockDir.UP_EAST};
   private static final BlockDir[] EDGES_Z_POS_SOUTH = new BlockDir[]{BlockDir.DOWN_EAST, BlockDir.DOWN_WEST, BlockDir.UP_EAST, BlockDir.UP_WEST};
   private static final BlockDir[] EDGES_X_NEG_WEST = new BlockDir[]{BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH, BlockDir.UP_SOUTH, BlockDir.UP_NORTH};
   private static final BlockDir[] EDGES_X_POS_EAST = new BlockDir[]{BlockDir.DOWN_NORTH, BlockDir.DOWN_SOUTH, BlockDir.UP_NORTH, BlockDir.UP_SOUTH};
   private static final BlockDir[] EDGES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{BlockDir.UP_EAST, BlockDir.UP_WEST, BlockDir.DOWN_EAST, BlockDir.DOWN_WEST};
   private static final BlockDir[] EDGES_X_POS_EAST_X_AXIS = new BlockDir[]{BlockDir.UP_SOUTH, BlockDir.UP_NORTH, BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH};
   public static final TextureAtlasSprite SPRITE_DEFAULT = new TextureAtlasSprite("<default>");

   public static BakedQuad[] getConnectedTexture(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, BakedQuad bakedQuad, RenderEnv renderEnv) {
      TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
      if (textureAtlasSprite == null) {
         return renderEnv.getArrayQuadsCtm(bakedQuad);
      } else {
         Block block = state.getBlock();
         if (skipConnectedTexture(iBlockAccess, state, pos, bakedQuad, renderEnv)) {
            bakedQuad = getQuad(emptySprite, bakedQuad);
            return renderEnv.getArrayQuadsCtm(bakedQuad);
         } else {
            EnumFacing facing = bakedQuad.getFace();
            return getConnectedTextureMultiPass(iBlockAccess, state, pos, facing, bakedQuad, renderEnv);
         }
      }
   }

   private static boolean skipConnectedTexture(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, BakedQuad bakedQuad, RenderEnv renderEnv) {
      Block block = state.getBlock();
      if (block instanceof BlockPane) {
         TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
         if (textureAtlasSprite.getIconName().startsWith("minecraft:blocks/glass_pane_top")) {
            IBlockState state2 = iBlockAccess.getBlockState(pos.offset(bakedQuad.getFace()));
            return state2 == state;
         }
      }

      if (block instanceof BlockPane) {
         EnumFacing facing = bakedQuad.getFace();
         if (facing != EnumFacing.UP && facing != EnumFacing.DOWN) {
            return false;
         } else if (!bakedQuad.Ua()) {
            return false;
         } else {
            BlockPos pos2 = pos.offset(bakedQuad.getFace());
            IBlockState state3 = iBlockAccess.getBlockState(pos2);
            if (state3.getBlock() != block) {
               return false;
            } else if (block == Blocks.stained_glass_pane && state3.getValue(BlockStainedGlassPane.COLOR) != state.getValue(BlockStainedGlassPane.COLOR)) {
               return false;
            } else {
               state3 = state3.getBlock().getActualState(state3, iBlockAccess, pos2);
               double doubleValue = bakedQuad.TX();
               if (doubleValue < 0.4) {
                  return state3.getValue(BlockPane.WEST);
               } else if (doubleValue > 0.6) {
                  return state3.getValue(BlockPane.EAST);
               } else {
                  double doubleValue2 = bakedQuad.TZ();
                  if (doubleValue2 < 0.4) {
                     return state3.getValue(BlockPane.NORTH);
                  } else {
                     return doubleValue2 <= 0.6 ? true : state3.getValue(BlockPane.SOUTH);
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   protected static BakedQuad[] getQuads(TextureAtlasSprite textureAtlasSprite, BakedQuad bakedQuad, RenderEnv renderEnv) {
      if (textureAtlasSprite == null) {
         return null;
      }

      if (textureAtlasSprite == SPRITE_DEFAULT) {
         return renderEnv.getArrayQuadsCtm(bakedQuad);
      }

      BakedQuad bakedQuad2 = getQuad(textureAtlasSprite, bakedQuad);
      return renderEnv.getArrayQuadsCtm(bakedQuad2);
   }

   private static synchronized BakedQuad getQuad(TextureAtlasSprite textureAtlasSprite, BakedQuad bakedQuad) {
      if (spriteQuadMaps == null) {
         return bakedQuad;
      }

      int value = textureAtlasSprite.Wl();
      if (value >= 0 && value < spriteQuadMaps.length) {
         Map map = spriteQuadMaps[value];
         if (map == null) {
            map = new IdentityHashMap(1);
            spriteQuadMaps[value] = map;
         }

         BakedQuad bakedQuad2 = (BakedQuad)map.get(bakedQuad);
         if (bakedQuad2 == null) {
            bakedQuad2 = remapQuad(bakedQuad, textureAtlasSprite);
            map.put(bakedQuad, bakedQuad2);
         }

         return bakedQuad2;
      } else {
         return bakedQuad;
      }
   }

   private static synchronized BakedQuad getQuadFull(TextureAtlasSprite textureAtlasSprite, BakedQuad bakedQuad, int value) {
      if (spriteQuadFullMaps == null) {
         return null;
      }

      if (textureAtlasSprite == null) {
         return null;
      }

      int value2 = textureAtlasSprite.Wl();
      if (value2 >= 0 && value2 < spriteQuadFullMaps.length) {
         Map map = spriteQuadFullMaps[value2];
         if (map == null) {
            map = new EnumMap<>(EnumFacing.class);
            spriteQuadFullMaps[value2] = map;
         }

         EnumFacing facing = bakedQuad.getFace();
         BakedQuad bakedQuad2 = (BakedQuad)map.get(facing);
         if (bakedQuad2 == null) {
            bakedQuad2 = BlockModelUtils.makeBakedQuad(facing, textureAtlasSprite, value);
            map.put(facing, bakedQuad2);
         }

         return bakedQuad2;
      } else {
         return null;
      }
   }

   private static BakedQuad remapQuad(BakedQuad bakedQuad, TextureAtlasSprite textureAtlasSprite) {
      int[] valueArray = (int[])bakedQuad.getVertexData().clone();
      TextureAtlasSprite textureAtlasSprite2 = bakedQuad.TP();

      for (int value = 0; value < 4; value++) {
         fixVertex(valueArray, value, textureAtlasSprite2, textureAtlasSprite);
      }

      return new BakedQuad(valueArray, bakedQuad.getTintIndex(), bakedQuad.getFace(), textureAtlasSprite);
   }

   private static void fixVertex(int[] valueArray, int value, TextureAtlasSprite textureAtlasSprite, TextureAtlasSprite textureAtlasSprite2) {
      int value2 = valueArray.length / 4;
      int value3 = value2 * value;
      float floatValue = Float.intBitsToFloat(valueArray[value3 + 4]);
      float floatValue2 = Float.intBitsToFloat(valueArray[value3 + 4 + 1]);
      double doubleValue = textureAtlasSprite.dK(floatValue);
      double doubleValue2 = textureAtlasSprite.dL(floatValue2);
      valueArray[value3 + 4] = Float.floatToRawIntBits(textureAtlasSprite2.getInterpolatedU(doubleValue));
      valueArray[value3 + 4 + 1] = Float.floatToRawIntBits(textureAtlasSprite2.getInterpolatedV(doubleValue2));
   }

   private static BakedQuad[] getConnectedTextureMultiPass(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, BakedQuad bakedQuad, RenderEnv renderEnv) {
      BakedQuad[] bakedQuadArray = getConnectedTextureSingle(iBlockAccess, state, pos, facing, bakedQuad, true, 0, renderEnv);
      if (!multipass) {
         return bakedQuadArray;
      }

      if (bakedQuadArray.length == 1 && bakedQuadArray[0] == bakedQuad) {
         return bakedQuadArray;
      }

      List list = renderEnv.getListQuadsCtmMultipass(bakedQuadArray);

      for (int value = 0; value < list.size(); value++) {
         BakedQuad bakedQuad2 = (BakedQuad)list.get(value);

         for (int value2 = 0; value2 < 3; value2++) {
            BakedQuad[] bakedQuadArray2 = getConnectedTextureSingle(iBlockAccess, state, pos, facing, bakedQuad2, false, value2 + 1, renderEnv);
            if (bakedQuadArray2.length != 1 || bakedQuadArray2[0] == bakedQuad2) {
               break;
            }

            bakedQuad2 = bakedQuadArray2[0];
         }

         list.set(value, bakedQuad2);
      }

      for (int value3 = 0; value3 < bakedQuadArray.length; value3++) {
         bakedQuadArray[value3] = (BakedQuad)list.get(value3);
      }

      return bakedQuadArray;
   }

   public static BakedQuad[] getConnectedTextureSingle(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, BakedQuad bakedQuad, boolean flag, int value, RenderEnv renderEnv) {
      Block block = state.getBlock();
      if (!(state instanceof BlockStateBase blockStateBase)) {
         return renderEnv.getArrayQuadsCtm(bakedQuad);
      } else {
         TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
         if (tileProperties != null) {
            int value2 = textureAtlasSprite.Wl();
            if (value2 >= 0 && value2 < tileProperties.length) {
               ConnectedProperties[] connectedPropertiesArray = tileProperties[value2];
               if (connectedPropertiesArray != null) {
                  int value3 = getSide(facing);

                  for (ConnectedProperties connectedProperties : connectedPropertiesArray) {
                     if (connectedProperties != null && connectedProperties.matchesBlockId(blockStateBase.Id())) {
                        BakedQuad[] bakedQuadArray = getConnectedTexture(connectedProperties, iBlockAccess, blockStateBase, pos, value3, bakedQuad, value, renderEnv);
                        if (bakedQuadArray != null) {
                           return bakedQuadArray;
                        }
                     }
                  }
               }
            }
         }

         if (blockProperties != null && flag) {
            int value4 = renderEnv.getBlockId();
            if (value4 >= 0 && value4 < blockProperties.length) {
               ConnectedProperties[] connectedPropertiesArray2 = blockProperties[value4];
               if (connectedPropertiesArray2 != null) {
                  int value5 = getSide(facing);

                  for (ConnectedProperties connectedProperties2 : connectedPropertiesArray2) {
                     if (connectedProperties2 != null && connectedProperties2.matchesIcon(textureAtlasSprite)) {
                        BakedQuad[] bakedQuadArray2 = getConnectedTexture(connectedProperties2, iBlockAccess, blockStateBase, pos, value5, bakedQuad, value, renderEnv);
                        if (bakedQuadArray2 != null) {
                           return bakedQuadArray2;
                        }
                     }
                  }
               }
            }
         }

         return renderEnv.getArrayQuadsCtm(bakedQuad);
      }
   }

   public static int getSide(EnumFacing facing) {
      if (facing == null) {
         return -1;
      }

      switch (facing) {
         case DOWN:
            return 0;
         case UP:
            return 1;
         case EAST:
            return 5;
         case WEST:
            return 4;
         case NORTH:
            return 2;
         case SOUTH:
            return 3;
         default:
            return -1;
      }
   }

   private static EnumFacing getFacing(int value) {
      switch (value) {
         case 0:
            return EnumFacing.DOWN;
         case 1:
         default:
            return EnumFacing.UP;
         case 2:
            return EnumFacing.NORTH;
         case 3:
            return EnumFacing.SOUTH;
         case 4:
            return EnumFacing.WEST;
         case 5:
            return EnumFacing.EAST;
      }
   }

   private static BakedQuad[] getConnectedTexture(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, BlockStateBase blockStateBase, BlockPos pos, int value, BakedQuad bakedQuad, int value2, RenderEnv renderEnv) {
      int value3 = 0;
      int value4 = blockStateBase.getMetadata();
      int value5 = value4;
      Block block = blockStateBase.getBlock();
      if (block instanceof BlockRotatedPillar) {
         value3 = getWoodAxis(value, value4);
         if (connectedProperties.getMetadataMax() <= 3) {
            value5 = value4 & 3;
         }
      }

      if (block instanceof BlockQuartz) {
         value3 = getQuartzAxis(value, value4);
         if (connectedProperties.getMetadataMax() <= 2 && value5 > 2) {
            value5 = 2;
         }
      }

      if (!connectedProperties.matchesBlock(blockStateBase.Id(), value5)) {
         return null;
      }

      if (value >= 0 && connectedProperties.faces != 63) {
         int value6 = value;
         if (value3 != 0) {
            value6 = fixSideByAxis(value, value3);
         }

         if ((1 << value6 & connectedProperties.faces) == 0) {
            return null;
         }
      }

      int value7 = pos.getY();
      if (connectedProperties.heights != null && !connectedProperties.heights.isInRange(value7)) {
         return null;
      }

      if (connectedProperties.biomes != null) {
         BiomeGenBase biomeGenBase = iBlockAccess.getBiomeGenForCoords(pos);
         if (!connectedProperties.matchesBiome(biomeGenBase)) {
            return null;
         }
      }

      if (connectedProperties.nbtName != null) {
         String text = TileEntityUtils.getTileEntityName(iBlockAccess, pos);
         if (!connectedProperties.nbtName.matchesValue(text)) {
            return null;
         }
      }

      TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
      switch (connectedProperties.method) {
         case 1:
            return getQuads(getConnectedTextureCtm(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, textureAtlasSprite, value4, renderEnv), bakedQuad, renderEnv);
         case 2:
            return getQuads(getConnectedTextureHorizontal(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, textureAtlasSprite, value4), bakedQuad, renderEnv);
         case 3:
            return getQuads(getConnectedTextureTop(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, textureAtlasSprite, value4), bakedQuad, renderEnv);
         case 4:
            return getQuads(getConnectedTextureRandom(connectedProperties, iBlockAccess, blockStateBase, pos, value), bakedQuad, renderEnv);
         case 5:
            return getQuads(getPatternTile(connectedProperties, pos, value), bakedQuad, renderEnv);
         case 6:
            return getQuads(getConnectedTextureVertical(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, textureAtlasSprite, value4), bakedQuad, renderEnv);
         case 7:
            return getQuads(getConnectedTextureFixed(connectedProperties), bakedQuad, renderEnv);
         case 8:
            return getQuads(getConnectedTextureHorizontalVertical(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, textureAtlasSprite, value4), bakedQuad, renderEnv);
         case 9:
            return getQuads(getConnectedTextureVerticalHorizontal(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, textureAtlasSprite, value4), bakedQuad, renderEnv);
         case 10:
            if (value2 == 0) {
               return getConnectedTextureCtmCompact(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, bakedQuad, value4, renderEnv);
            }
         default:
            return null;
         case 11:
            return getConnectedTextureOverlay(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, bakedQuad, value4, renderEnv);
         case 12:
            return applyFixedOverlay(connectedProperties, bakedQuad, renderEnv);
         case 13:
            return getConnectedTextureOverlayRandom(connectedProperties, iBlockAccess, blockStateBase, pos, value, bakedQuad, renderEnv);
         case 14:
            return getConnectedTextureOverlayRepeat(connectedProperties, pos, value, bakedQuad, renderEnv);
         case 15:
            return getConnectedTextureOverlayCtm(connectedProperties, iBlockAccess, blockStateBase, pos, value3, value, bakedQuad, value4, renderEnv);
      }
   }

   private static int fixSideByAxis(int value, int value2) {
      switch (value2) {
         case 1:
            switch (value) {
               case 0:
                  return 2;
               case 1:
                  return 3;
               case 2:
                  return 1;
               case 3:
                  return 0;
               default:
                  return value;
            }
         case 2:
            switch (value) {
               case 0:
                  return 4;
               case 1:
                  return 5;
               case 2:
               case 3:
               default:
                  return value;
               case 4:
                  return 1;
               case 5:
                  return 0;
            }
         default:
            return value;
      }
   }

   private static int getWoodAxis(int value, int value2) {
      int value3 = (value2 & 12) >> 2;
      switch (value3) {
         case 1:
            return 2;
         case 2:
            return 1;
         default:
            return 0;
      }
   }

   private static int getQuartzAxis(int value, int value2) {
      switch (value2) {
         case 3:
            return 2;
         case 4:
            return 1;
         default:
            return 0;
      }
   }

   private static TextureAtlasSprite getConnectedTextureRandom(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, BlockStateBase blockStateBase, BlockPos pos, int value) {
      if (connectedProperties.tileIcons.length == 1) {
         return connectedProperties.tileIcons[0];
      }

      int value2 = value / connectedProperties.symmetry * connectedProperties.symmetry;
      if (connectedProperties.linked) {
         BlockPos pos2 = pos.down();

         for (IBlockState state = iBlockAccess.getBlockState(pos2); state.getBlock() == blockStateBase.getBlock(); state = iBlockAccess.getBlockState(pos2)) {
            pos = pos2;
            pos2 = pos2.down();
            if (pos2.getY() < 0) {
               break;
            }
         }
      }

      int value3 = OptiFineConfig.getRandom(pos, value2) & 2147483647;

      for (int value4 = 0; value4 < connectedProperties.randomLoops; value4++) {
         value3 = OptiFineConfig.intHash(value3);
      }

      int value5 = 0;
      if (connectedProperties.weights == null) {
         value5 = value3 % connectedProperties.tileIcons.length;
      } else {
         int value6 = value3 % connectedProperties.sumAllWeights;
         int[] valueArray = connectedProperties.sumWeights;

         for (int value7 = 0; value7 < valueArray.length; value7++) {
            if (value6 < valueArray[value7]) {
               value5 = value7;
               break;
            }
         }
      }

      return connectedProperties.tileIcons[value5];
   }

   private static TextureAtlasSprite getConnectedTextureFixed(ConnectedProperties connectedProperties) {
      return connectedProperties.tileIcons[0];
   }

   private static TextureAtlasSprite getPatternTile(ConnectedProperties connectedProperties, BlockPos pos, int value) {
      if (connectedProperties.tileIcons.length == 1) {
         return connectedProperties.tileIcons[0];
      }

      int value2 = pos.getX();
      int value3 = pos.getY();
      int value4 = pos.getZ();
      int value5 = 0;
      int value6 = 0;
      switch (value) {
         case 0:
            value5 = value2;
            value6 = -value4 - 1;
            break;
         case 1:
            value5 = value2;
            value6 = value4;
            break;
         case 2:
            value5 = -value2 - 1;
            value6 = -value3;
            break;
         case 3:
            value5 = value2;
            value6 = -value3;
            break;
         case 4:
            value5 = value4;
            value6 = -value3;
            break;
         case 5:
            value5 = -value4 - 1;
            value6 = -value3;
      }

      value5 %= connectedProperties.width;
      value6 %= connectedProperties.height;
      if (value5 < 0) {
         value5 += connectedProperties.width;
      }

      if (value6 < 0) {
         value6 += connectedProperties.height;
      }

      int value7 = value6 * connectedProperties.width + value5;
      return connectedProperties.tileIcons[value7];
   }

   private static TextureAtlasSprite getConnectedTextureCtm(
      ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, TextureAtlasSprite textureAtlasSprite, int value3, RenderEnv renderEnv
   ) {
      int value4 = getConnectedTextureCtmIndex(connectedProperties, iBlockAccess, state, pos, value, value2, textureAtlasSprite, value3, renderEnv);
      return connectedProperties.tileIcons[value4];
   }

   private static synchronized BakedQuad[] getConnectedTextureCtmCompact(
      ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, BakedQuad bakedQuad, int value3, RenderEnv renderEnv
   ) {
      TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
      int value4 = getConnectedTextureCtmIndex(connectedProperties, iBlockAccess, state, pos, value, value2, textureAtlasSprite, value3, renderEnv);
      return ConnectedTexturesCompact.getConnectedTextureCtmCompact(value4, connectedProperties, value2, bakedQuad, renderEnv);
   }

   private static BakedQuad[] getConnectedTextureOverlay(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, BakedQuad bakedQuad, int value3, RenderEnv renderEnv) {
      if (!bakedQuad.Ub()) {
         return null;
      }

      TextureAtlasSprite textureAtlasSprite = bakedQuad.TP();
      BlockDir[] blockDirArray = getSideDirections(value2, value);
      boolean[] flagArray = renderEnv.getBorderFlags();

      for (int value4 = 0; value4 < 4; value4++) {
         flagArray[value4] = isNeighbourOverlay(connectedProperties, iBlockAccess, state, blockDirArray[value4].offset(pos), value2, textureAtlasSprite, value3);
      }

      ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(connectedProperties.layer);

      Object object;
      try {
         if (!flagArray[0] || !flagArray[1] || !flagArray[2] || !flagArray[3]) {
            if (flagArray[0] && flagArray[1] && flagArray[2]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[5], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               object = null;
               return (BakedQuad[])object;
            }

            if (flagArray[0] && flagArray[2] && flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[6], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               object = null;
               return (BakedQuad[])object;
            }

            if (flagArray[1] && flagArray[2] && flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[12], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               object = null;
               return (BakedQuad[])object;
            }

            if (flagArray[0] && flagArray[1] && flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[13], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               object = null;
               return (BakedQuad[])object;
            }

            BlockDir[] blockDirArray2 = getEdgeDirections(value2, value);
            boolean[] flagArray2 = renderEnv.getBorderFlags2();

            for (int value5 = 0; value5 < 4; value5++) {
               flagArray2[value5] = isNeighbourOverlay(connectedProperties, iBlockAccess, state, blockDirArray2[value5].offset(pos), value2, textureAtlasSprite, value3);
            }

            if (flagArray[1] && flagArray[2]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[3], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               if (flagArray2[3]) {
                  listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[16], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               }

               Object object2 = null;
               return (BakedQuad[])object2;
            }

            if (flagArray[0] && flagArray[2]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[4], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               if (flagArray2[2]) {
                  listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[14], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               }

               Object object3 = null;
               return (BakedQuad[])object3;
            }

            if (flagArray[1] && flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[10], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               if (flagArray2[1]) {
                  listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[2], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               }

               Object object4 = null;
               return (BakedQuad[])object4;
            }

            if (flagArray[0] && flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[11], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               if (flagArray2[0]) {
                  listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[0], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
               }

               Object object5 = null;
               return (BakedQuad[])object5;
            }

            boolean[] flagArray3 = renderEnv.getBorderFlags3();

            for (int value6 = 0; value6 < 4; value6++) {
               flagArray3[value6] = isNeighbourMatching(connectedProperties, iBlockAccess, state, blockDirArray[value6].offset(pos), value2, textureAtlasSprite, value3);
            }

            if (flagArray[0]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[9], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            if (flagArray[1]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[7], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            if (flagArray[2]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[1], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            if (flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[15], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            if (flagArray2[0] && (flagArray3[1] || flagArray3[2]) && !flagArray[1] && !flagArray[2]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[0], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            if (flagArray2[1] && (flagArray3[0] || flagArray3[2]) && !flagArray[0] && !flagArray[2]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[2], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            if (flagArray2[2] && (flagArray3[1] || flagArray3[3]) && !flagArray[1] && !flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[14], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            if (flagArray2[3] && (flagArray3[0] || flagArray3[3]) && !flagArray[0] && !flagArray[3]) {
               listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[16], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
            }

            Object object6 = null;
            return (BakedQuad[])object6;
         }

         listQuadsOverlay.addQuad(getQuadFull(connectedProperties.tileIcons[8], bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
         object = null;
      } finally {
         if (listQuadsOverlay.size() > 0) {
            renderEnv.setOverlaysRendered(true);
         }
      }

      return (BakedQuad[])object;
   }

   private static BakedQuad[] applyFixedOverlay(ConnectedProperties connectedProperties, BakedQuad bakedQuad, RenderEnv renderEnv) {
      if (!bakedQuad.Ub()) {
         return null;
      }

      ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(connectedProperties.layer);

      Object object;
      try {
         TextureAtlasSprite textureAtlasSprite = getConnectedTextureFixed(connectedProperties);
         if (textureAtlasSprite != null) {
            listQuadsOverlay.addQuad(getQuadFull(textureAtlasSprite, bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
         }

         object = null;
      } finally {
         if (listQuadsOverlay.size() > 0) {
            renderEnv.setOverlaysRendered(true);
         }
      }

      return (BakedQuad[])object;
   }

   private static BakedQuad[] getConnectedTextureOverlayRandom(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, BlockStateBase blockStateBase, BlockPos pos, int value, BakedQuad bakedQuad, RenderEnv renderEnv) {
      if (!bakedQuad.Ub()) {
         return null;
      }

      ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(connectedProperties.layer);

      Object object;
      try {
         TextureAtlasSprite textureAtlasSprite = getConnectedTextureRandom(connectedProperties, iBlockAccess, blockStateBase, pos, value);
         if (textureAtlasSprite != null) {
            listQuadsOverlay.addQuad(getQuadFull(textureAtlasSprite, bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
         }

         object = null;
      } finally {
         if (listQuadsOverlay.size() > 0) {
            renderEnv.setOverlaysRendered(true);
         }
      }

      return (BakedQuad[])object;
   }

   private static BakedQuad[] getConnectedTextureOverlayRepeat(ConnectedProperties connectedProperties, BlockPos pos, int value, BakedQuad bakedQuad, RenderEnv renderEnv) {
      if (!bakedQuad.Ub()) {
         return null;
      }

      ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(connectedProperties.layer);

      Object object;
      try {
         TextureAtlasSprite textureAtlasSprite = getPatternTile(connectedProperties, pos, value);
         if (textureAtlasSprite != null) {
            listQuadsOverlay.addQuad(getQuadFull(textureAtlasSprite, bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
         }

         object = null;
      } finally {
         if (listQuadsOverlay.size() > 0) {
            renderEnv.setOverlaysRendered(true);
         }
      }

      return (BakedQuad[])object;
   }

   private static BakedQuad[] getConnectedTextureOverlayCtm(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, BakedQuad bakedQuad, int value3, RenderEnv renderEnv) {
      if (!bakedQuad.Ub()) {
         return null;
      }

      ListQuadsOverlay listQuadsOverlay = renderEnv.getListQuadsOverlay(connectedProperties.layer);

      Object object;
      try {
         TextureAtlasSprite textureAtlasSprite = getConnectedTextureCtm(connectedProperties, iBlockAccess, state, pos, value, value2, bakedQuad.TP(), value3, renderEnv);
         if (textureAtlasSprite != null) {
            listQuadsOverlay.addQuad(getQuadFull(textureAtlasSprite, bakedQuad, connectedProperties.tintIndex), connectedProperties.tintBlockState);
         }

         object = null;
      } finally {
         if (listQuadsOverlay.size() > 0) {
            renderEnv.setOverlaysRendered(true);
         }
      }

      return (BakedQuad[])object;
   }

   private static BlockDir[] getSideDirections(int value, int value2) {
      switch (value) {
         case 0:
            return SIDES_Y_NEG_DOWN;
         case 1:
            return SIDES_Y_POS_UP;
         case 2:
            if (value2 == 1) {
               return SIDES_Z_NEG_NORTH_Z_AXIS;
            }

            return SIDES_Z_NEG_NORTH;
         case 3:
            return SIDES_Z_POS_SOUTH;
         case 4:
            return SIDES_X_NEG_WEST;
         case 5:
            if (value2 == 2) {
               return SIDES_X_POS_EAST_X_AXIS;
            }

            return SIDES_X_POS_EAST;
         default:
            throw new IllegalArgumentException("Unknown side: " + value);
      }
   }

   private static BlockDir[] getEdgeDirections(int value, int value2) {
      switch (value) {
         case 0:
            return EDGES_Y_NEG_DOWN;
         case 1:
            return EDGES_Y_POS_UP;
         case 2:
            if (value2 == 1) {
               return EDGES_Z_NEG_NORTH_Z_AXIS;
            }

            return EDGES_Z_NEG_NORTH;
         case 3:
            return EDGES_Z_POS_SOUTH;
         case 4:
            return EDGES_X_NEG_WEST;
         case 5:
            if (value2 == 2) {
               return EDGES_X_POS_EAST_X_AXIS;
            }

            return EDGES_X_POS_EAST;
         default:
            throw new IllegalArgumentException("Unknown side: " + value);
      }
   }

   protected static Map[][] getSpriteQuadCompactMaps() {
      return spriteQuadCompactMaps;
   }

   private static int getConnectedTextureCtmIndex(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, TextureAtlasSprite textureAtlasSprite, int value3, RenderEnv renderEnv) {
      boolean[] flagArray = renderEnv.getBorderFlags();
      switch (value2) {
         case 0:
            flagArray[0] = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
            flagArray[1] = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
            flagArray[2] = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
            flagArray[3] = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos2 = pos.down();
               flagArray[0] = flagArray[0] && !isNeighbour(connectedProperties, iBlockAccess, state, pos2.west(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] && !isNeighbour(connectedProperties, iBlockAccess, state, pos2.east(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] && !isNeighbour(connectedProperties, iBlockAccess, state, pos2.north(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] && !isNeighbour(connectedProperties, iBlockAccess, state, pos2.south(), value2, textureAtlasSprite, value3);
            }
            break;
         case 1:
            flagArray[0] = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
            flagArray[1] = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
            flagArray[2] = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
            flagArray[3] = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos3 = pos.up();
               flagArray[0] = flagArray[0] && !isNeighbour(connectedProperties, iBlockAccess, state, pos3.west(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] && !isNeighbour(connectedProperties, iBlockAccess, state, pos3.east(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] && !isNeighbour(connectedProperties, iBlockAccess, state, pos3.south(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] && !isNeighbour(connectedProperties, iBlockAccess, state, pos3.north(), value2, textureAtlasSprite, value3);
            }
            break;
         case 2:
            flagArray[0] = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
            flagArray[1] = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
            flagArray[2] = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
            flagArray[3] = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos4 = pos.north();
               flagArray[0] = flagArray[0] && !isNeighbour(connectedProperties, iBlockAccess, state, pos4.east(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] && !isNeighbour(connectedProperties, iBlockAccess, state, pos4.west(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] && !isNeighbour(connectedProperties, iBlockAccess, state, pos4.down(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] && !isNeighbour(connectedProperties, iBlockAccess, state, pos4.up(), value2, textureAtlasSprite, value3);
            }

            if (value == 1) {
               switchValues(0, 1, flagArray);
               switchValues(2, 3, flagArray);
            }
            break;
         case 3:
            flagArray[0] = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
            flagArray[1] = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
            flagArray[2] = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
            flagArray[3] = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos5 = pos.south();
               flagArray[0] = flagArray[0] && !isNeighbour(connectedProperties, iBlockAccess, state, pos5.west(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] && !isNeighbour(connectedProperties, iBlockAccess, state, pos5.east(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] && !isNeighbour(connectedProperties, iBlockAccess, state, pos5.down(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] && !isNeighbour(connectedProperties, iBlockAccess, state, pos5.up(), value2, textureAtlasSprite, value3);
            }
            break;
         case 4:
            flagArray[0] = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
            flagArray[1] = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
            flagArray[2] = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
            flagArray[3] = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos6 = pos.west();
               flagArray[0] = flagArray[0] && !isNeighbour(connectedProperties, iBlockAccess, state, pos6.north(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] && !isNeighbour(connectedProperties, iBlockAccess, state, pos6.south(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] && !isNeighbour(connectedProperties, iBlockAccess, state, pos6.down(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] && !isNeighbour(connectedProperties, iBlockAccess, state, pos6.up(), value2, textureAtlasSprite, value3);
            }
            break;
         case 5:
            flagArray[0] = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
            flagArray[1] = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
            flagArray[2] = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
            flagArray[3] = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos7 = pos.east();
               flagArray[0] = flagArray[0] && !isNeighbour(connectedProperties, iBlockAccess, state, pos7.south(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] && !isNeighbour(connectedProperties, iBlockAccess, state, pos7.north(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] && !isNeighbour(connectedProperties, iBlockAccess, state, pos7.down(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] && !isNeighbour(connectedProperties, iBlockAccess, state, pos7.up(), value2, textureAtlasSprite, value3);
            }

            if (value == 2) {
               switchValues(0, 1, flagArray);
               switchValues(2, 3, flagArray);
            }
      }

      byte byteValue = 0;
      if (flagArray[0] & !flagArray[1] & !flagArray[2] & !flagArray[3]) {
         byteValue = 3;
      } else if (!flagArray[0] & flagArray[1] & !flagArray[2] & !flagArray[3]) {
         byteValue = 1;
      } else if (!flagArray[0] & !flagArray[1] & flagArray[2] & !flagArray[3]) {
         byteValue = 12;
      } else if (!flagArray[0] & !flagArray[1] & !flagArray[2] & flagArray[3]) {
         byteValue = 36;
      } else if (flagArray[0] & flagArray[1] & !flagArray[2] & !flagArray[3]) {
         byteValue = 2;
      } else if (!flagArray[0] & !flagArray[1] & flagArray[2] & flagArray[3]) {
         byteValue = 24;
      } else if (flagArray[0] & !flagArray[1] & flagArray[2] & !flagArray[3]) {
         byteValue = 15;
      } else if (flagArray[0] & !flagArray[1] & !flagArray[2] & flagArray[3]) {
         byteValue = 39;
      } else if (!flagArray[0] & flagArray[1] & flagArray[2] & !flagArray[3]) {
         byteValue = 13;
      } else if (!flagArray[0] & flagArray[1] & !flagArray[2] & flagArray[3]) {
         byteValue = 37;
      } else if (!flagArray[0] & flagArray[1] & flagArray[2] & flagArray[3]) {
         byteValue = 25;
      } else if (flagArray[0] & !flagArray[1] & flagArray[2] & flagArray[3]) {
         byteValue = 27;
      } else if (flagArray[0] & flagArray[1] & !flagArray[2] & flagArray[3]) {
         byteValue = 38;
      } else if (flagArray[0] & flagArray[1] & flagArray[2] & !flagArray[3]) {
         byteValue = 14;
      } else if (flagArray[0] & flagArray[1] & flagArray[2] & flagArray[3]) {
         byteValue = 26;
      }

      if (byteValue == 0) {
         return byteValue;
      }

      if (!OptiFineConfig.axn()) {
         return byteValue;
      }

      switch (value2) {
         case 0:
            flagArray[0] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().north(), value2, textureAtlasSprite, value3);
            flagArray[1] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().north(), value2, textureAtlasSprite, value3);
            flagArray[2] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().south(), value2, textureAtlasSprite, value3);
            flagArray[3] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().south(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos8 = pos.down();
               flagArray[0] = flagArray[0] || isNeighbour(connectedProperties, iBlockAccess, state, pos8.east().north(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] || isNeighbour(connectedProperties, iBlockAccess, state, pos8.west().north(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] || isNeighbour(connectedProperties, iBlockAccess, state, pos8.east().south(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] || isNeighbour(connectedProperties, iBlockAccess, state, pos8.west().south(), value2, textureAtlasSprite, value3);
            }
            break;
         case 1:
            flagArray[0] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().south(), value2, textureAtlasSprite, value3);
            flagArray[1] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().south(), value2, textureAtlasSprite, value3);
            flagArray[2] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().north(), value2, textureAtlasSprite, value3);
            flagArray[3] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().north(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos9 = pos.up();
               flagArray[0] = flagArray[0] || isNeighbour(connectedProperties, iBlockAccess, state, pos9.east().south(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] || isNeighbour(connectedProperties, iBlockAccess, state, pos9.west().south(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] || isNeighbour(connectedProperties, iBlockAccess, state, pos9.east().north(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] || isNeighbour(connectedProperties, iBlockAccess, state, pos9.west().north(), value2, textureAtlasSprite, value3);
            }
            break;
         case 2:
            flagArray[0] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().down(), value2, textureAtlasSprite, value3);
            flagArray[1] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().down(), value2, textureAtlasSprite, value3);
            flagArray[2] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().up(), value2, textureAtlasSprite, value3);
            flagArray[3] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().up(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos10 = pos.north();
               flagArray[0] = flagArray[0] || isNeighbour(connectedProperties, iBlockAccess, state, pos10.west().down(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] || isNeighbour(connectedProperties, iBlockAccess, state, pos10.east().down(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] || isNeighbour(connectedProperties, iBlockAccess, state, pos10.west().up(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] || isNeighbour(connectedProperties, iBlockAccess, state, pos10.east().up(), value2, textureAtlasSprite, value3);
            }

            if (value == 1) {
               switchValues(0, 3, flagArray);
               switchValues(1, 2, flagArray);
            }
            break;
         case 3:
            flagArray[0] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().down(), value2, textureAtlasSprite, value3);
            flagArray[1] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().down(), value2, textureAtlasSprite, value3);
            flagArray[2] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.east().up(), value2, textureAtlasSprite, value3);
            flagArray[3] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.west().up(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos11 = pos.south();
               flagArray[0] = flagArray[0] || isNeighbour(connectedProperties, iBlockAccess, state, pos11.east().down(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] || isNeighbour(connectedProperties, iBlockAccess, state, pos11.west().down(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] || isNeighbour(connectedProperties, iBlockAccess, state, pos11.east().up(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] || isNeighbour(connectedProperties, iBlockAccess, state, pos11.west().up(), value2, textureAtlasSprite, value3);
            }
            break;
         case 4:
            flagArray[0] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.down().south(), value2, textureAtlasSprite, value3);
            flagArray[1] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.down().north(), value2, textureAtlasSprite, value3);
            flagArray[2] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.up().south(), value2, textureAtlasSprite, value3);
            flagArray[3] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.up().north(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos12 = pos.west();
               flagArray[0] = flagArray[0] || isNeighbour(connectedProperties, iBlockAccess, state, pos12.down().south(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] || isNeighbour(connectedProperties, iBlockAccess, state, pos12.down().north(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] || isNeighbour(connectedProperties, iBlockAccess, state, pos12.up().south(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] || isNeighbour(connectedProperties, iBlockAccess, state, pos12.up().north(), value2, textureAtlasSprite, value3);
            }
            break;
         case 5:
            flagArray[0] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.down().north(), value2, textureAtlasSprite, value3);
            flagArray[1] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.down().south(), value2, textureAtlasSprite, value3);
            flagArray[2] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.up().north(), value2, textureAtlasSprite, value3);
            flagArray[3] = !isNeighbour(connectedProperties, iBlockAccess, state, pos.up().south(), value2, textureAtlasSprite, value3);
            if (connectedProperties.innerSeams) {
               BlockPos pos13 = pos.east();
               flagArray[0] = flagArray[0] || isNeighbour(connectedProperties, iBlockAccess, state, pos13.down().north(), value2, textureAtlasSprite, value3);
               flagArray[1] = flagArray[1] || isNeighbour(connectedProperties, iBlockAccess, state, pos13.down().south(), value2, textureAtlasSprite, value3);
               flagArray[2] = flagArray[2] || isNeighbour(connectedProperties, iBlockAccess, state, pos13.up().north(), value2, textureAtlasSprite, value3);
               flagArray[3] = flagArray[3] || isNeighbour(connectedProperties, iBlockAccess, state, pos13.up().south(), value2, textureAtlasSprite, value3);
            }

            if (value == 2) {
               switchValues(0, 3, flagArray);
               switchValues(1, 2, flagArray);
            }
      }

      if (byteValue == 13 && flagArray[0]) {
         byteValue = 4;
      } else if (byteValue == 15 && flagArray[1]) {
         byteValue = 5;
      } else if (byteValue == 37 && flagArray[2]) {
         byteValue = 16;
      } else if (byteValue == 39 && flagArray[3]) {
         byteValue = 17;
      } else if (byteValue == 14 && flagArray[0] && flagArray[1]) {
         byteValue = 7;
      } else if (byteValue == 25 && flagArray[0] && flagArray[2]) {
         byteValue = 6;
      } else if (byteValue == 27 && flagArray[3] && flagArray[1]) {
         byteValue = 19;
      } else if (byteValue == 38 && flagArray[3] && flagArray[2]) {
         byteValue = 18;
      } else if (byteValue == 14 && !flagArray[0] && flagArray[1]) {
         byteValue = 31;
      } else if (byteValue == 25 && flagArray[0] && !flagArray[2]) {
         byteValue = 30;
      } else if (byteValue == 27 && !flagArray[3] && flagArray[1]) {
         byteValue = 41;
      } else if (byteValue == 38 && flagArray[3] && !flagArray[2]) {
         byteValue = 40;
      } else if (byteValue == 14 && flagArray[0] && !flagArray[1]) {
         byteValue = 29;
      } else if (byteValue == 25 && !flagArray[0] && flagArray[2]) {
         byteValue = 28;
      } else if (byteValue == 27 && flagArray[3] && !flagArray[1]) {
         byteValue = 43;
      } else if (byteValue == 38 && !flagArray[3] && flagArray[2]) {
         byteValue = 42;
      } else if (byteValue == 26 && flagArray[0] && flagArray[1] && flagArray[2] && flagArray[3]) {
         byteValue = 46;
      } else if (byteValue == 26 && !flagArray[0] && flagArray[1] && flagArray[2] && flagArray[3]) {
         byteValue = 9;
      } else if (byteValue == 26 && flagArray[0] && !flagArray[1] && flagArray[2] && flagArray[3]) {
         byteValue = 21;
      } else if (byteValue == 26 && flagArray[0] && flagArray[1] && !flagArray[2] && flagArray[3]) {
         byteValue = 8;
      } else if (byteValue == 26 && flagArray[0] && flagArray[1] && flagArray[2] && !flagArray[3]) {
         byteValue = 20;
      } else if (byteValue == 26 && flagArray[0] && flagArray[1] && !flagArray[2] && !flagArray[3]) {
         byteValue = 11;
      } else if (byteValue == 26 && !flagArray[0] && !flagArray[1] && flagArray[2] && flagArray[3]) {
         byteValue = 22;
      } else if (byteValue == 26 && !flagArray[0] && flagArray[1] && !flagArray[2] && flagArray[3]) {
         byteValue = 23;
      } else if (byteValue == 26 && flagArray[0] && !flagArray[1] && flagArray[2] && !flagArray[3]) {
         byteValue = 10;
      } else if (byteValue == 26 && flagArray[0] && !flagArray[1] && !flagArray[2] && flagArray[3]) {
         byteValue = 34;
      } else if (byteValue == 26 && !flagArray[0] && flagArray[1] && flagArray[2] && !flagArray[3]) {
         byteValue = 35;
      } else if (byteValue == 26 && flagArray[0] && !flagArray[1] && !flagArray[2] && !flagArray[3]) {
         byteValue = 32;
      } else if (byteValue == 26 && !flagArray[0] && flagArray[1] && !flagArray[2] && !flagArray[3]) {
         byteValue = 33;
      } else if (byteValue == 26 && !flagArray[0] && !flagArray[1] && flagArray[2] && !flagArray[3]) {
         byteValue = 44;
      } else if (byteValue == 26 && !flagArray[0] && !flagArray[1] && !flagArray[2] && flagArray[3]) {
         byteValue = 45;
      }

      return byteValue;
   }

   private static void switchValues(int value, int value2, boolean[] flagArray) {
      boolean flag = flagArray[value];
      flagArray[value] = flagArray[value2];
      flagArray[value2] = flag;
   }

   private static boolean isNeighbourOverlay(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, TextureAtlasSprite textureAtlasSprite, int value2) {
      IBlockState state2 = iBlockAccess.getBlockState(pos);
      if (!isFullCubeModel(state2)) {
         return false;
      }

      if (connectedProperties.connectBlocks != null) {
         BlockStateBase blockStateBase = (BlockStateBase)state2;
         if (!Matches.block(blockStateBase.Id(), blockStateBase.getMetadata(), connectedProperties.connectBlocks)) {
            return false;
         }
      }

      if (connectedProperties.connectTileIcons != null) {
         TextureAtlasSprite textureAtlasSprite2 = getNeighbourTexture(iBlockAccess, state, pos, state2, value);
         if (!OptiFineConfig.isSameOne(textureAtlasSprite2, connectedProperties.connectTileIcons)) {
            return false;
         }
      }

      IBlockState state3 = iBlockAccess.getBlockState(pos.offset(getFacing(value)));
      return !state3.getBlock().isOpaqueCube() && (value != 1 || state3.getBlock() != Blocks.snow_layer) && !isNeighbour(connectedProperties, iBlockAccess, state, pos, state2, value, textureAtlasSprite, value2);
   }

   private static boolean isFullCubeModel(IBlockState state) {
      if (state.getBlock().isFullCube()) {
         return true;
      }

      Block block = state.getBlock();
      return block instanceof BlockGlass || block instanceof BlockStainedGlass;
   }

   private static boolean isNeighbourMatching(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, TextureAtlasSprite textureAtlasSprite, int value2) {
      IBlockState state2 = iBlockAccess.getBlockState(pos);
      if (state2 == AIR_DEFAULT_STATE) {
         return false;
      } else if (connectedProperties.matchBlocks != null && state2 instanceof BlockStateBase blockStateBase && !connectedProperties.matchesBlock(blockStateBase.Id(), blockStateBase.getMetadata())) {
         return false;
      } else {
         if (connectedProperties.matchTileIcons != null) {
            TextureAtlasSprite textureAtlasSprite2 = getNeighbourTexture(iBlockAccess, state, pos, state2, value);
            if (textureAtlasSprite2 != textureAtlasSprite) {
               return false;
            }
         }

         IBlockState state3 = iBlockAccess.getBlockState(pos.offset(getFacing(value)));
         return !state3.getBlock().isOpaqueCube() && (value != 1 || state3.getBlock() != Blocks.snow_layer);
      }
   }

   private static boolean isNeighbour(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, TextureAtlasSprite textureAtlasSprite, int value2) {
      IBlockState state2 = iBlockAccess.getBlockState(pos);
      return isNeighbour(connectedProperties, iBlockAccess, state, pos, state2, value, textureAtlasSprite, value2);
   }

   private static boolean isNeighbour(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, IBlockState state2, int value, TextureAtlasSprite textureAtlasSprite, int value2) {
      if (state == state2) {
         return true;
      }

      if (connectedProperties.connect == 2) {
         if (state2 == null) {
            return false;
         }

         if (state2 == AIR_DEFAULT_STATE) {
            return false;
         }

         TextureAtlasSprite textureAtlasSprite2 = getNeighbourTexture(iBlockAccess, state, pos, state2, value);
         return textureAtlasSprite2 == textureAtlasSprite;
      } else if (connectedProperties.connect == 3) {
         return state2 != null && state2 != AIR_DEFAULT_STATE && state2.getBlock().getMaterial() == state.getBlock().getMaterial();
      } else if (!(state2 instanceof BlockStateBase blockStateBase)) {
         return false;
      } else {
         Block block = blockStateBase.getBlock();
         int value3 = blockStateBase.getMetadata();
         return block == state.getBlock() && value3 == value2;
      }
   }

   private static TextureAtlasSprite getNeighbourTexture(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, IBlockState state2, int value) {
      state2 = state2.getBlock().getActualState(state2, iBlockAccess, pos);
      IBakedModel iBakedModel = Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getModelForState(state2);
      if (iBakedModel == null) {
         return null;
      }

      EnumFacing facing = getFacing(value);
      List list = iBakedModel.getFaceQuads(facing);
      if (list == null) {
         return null;
      }

      if (OptiFineConfig.isBetterGrass()) {
         list = BetterGrass.getFaceQuads(iBlockAccess, state2, pos, facing, list);
      }

      if (list.size() > 0) {
         BakedQuad bakedQuad = (BakedQuad)list.get(0);
         return bakedQuad.TP();
      }

      List list2 = iBakedModel.getGeneralQuads();
      if (list2 != null) {
         for (Object object : list2) {
            BakedQuad bakedQuad2 = (BakedQuad)object;
            if (bakedQuad2.getFace() == facing) {
               return bakedQuad2.TP();
            }
         }
      }

      return null;
   }

   private static TextureAtlasSprite getConnectedTextureHorizontal(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, TextureAtlasSprite textureAtlasSprite, int value3) {
      boolean flag;
      boolean flag2;
      flag = false;
      flag2 = false;
      label40:
      switch (value) {
         case 0:
            switch (value2) {
               case 0:
               case 1:
               case 3:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
                  break label40;
               case 2:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
                  break label40;
               case 4:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
                  break label40;
               case 5:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
               default:
                  break label40;
            }
         case 1:
            switch (value2) {
               case 0:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
                  break label40;
               case 1:
               case 2:
               case 3:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
                  break label40;
               case 4:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
                  break label40;
               case 5:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
               default:
                  break label40;
            }
         case 2:
            switch (value2) {
               case 0:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
                  break;
               case 1:
               case 4:
               case 5:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
                  break;
               case 2:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
                  break;
               case 3:
                  flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
                  flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
            }
      }

      byte byteValue = 3;
      if (flag) {
         if (flag2) {
            byteValue = 1;
         } else {
            byteValue = 2;
         }
      } else if (flag2) {
         byteValue = 0;
      } else {
         byteValue = 3;
      }

      return connectedProperties.tileIcons[byteValue];
   }

   private static TextureAtlasSprite getConnectedTextureVertical(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, TextureAtlasSprite textureAtlasSprite, int value3) {
      boolean flag = false;
      boolean flag2 = false;
      switch (value) {
         case 0:
            if (value2 == 1) {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
            } else if (value2 == 0) {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
            } else {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            }
            break;
         case 1:
            if (value2 == 3) {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            } else if (value2 == 2) {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
            } else {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.north(), value2, textureAtlasSprite, value3);
            }
            break;
         case 2:
            if (value2 == 5) {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
            } else if (value2 == 4) {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.down(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            } else {
               flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.west(), value2, textureAtlasSprite, value3);
               flag2 = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
            }
      }

      byte byteValue = 3;
      if (flag) {
         if (flag2) {
            byteValue = 1;
         } else {
            byteValue = 2;
         }
      } else if (flag2) {
         byteValue = 0;
      } else {
         byteValue = 3;
      }

      return connectedProperties.tileIcons[byteValue];
   }

   private static TextureAtlasSprite getConnectedTextureHorizontalVertical(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, TextureAtlasSprite textureAtlasSprite, int value3) {
      TextureAtlasSprite[] textureAtlasSpriteArray = connectedProperties.tileIcons;
      TextureAtlasSprite textureAtlasSprite2 = getConnectedTextureHorizontal(connectedProperties, iBlockAccess, state, pos, value, value2, textureAtlasSprite, value3);
      if (textureAtlasSprite2 != null && textureAtlasSprite2 != textureAtlasSprite && textureAtlasSprite2 != textureAtlasSpriteArray[3]) {
         return textureAtlasSprite2;
      }

      TextureAtlasSprite textureAtlasSprite3 = getConnectedTextureVertical(connectedProperties, iBlockAccess, state, pos, value, value2, textureAtlasSprite, value3);
      return textureAtlasSprite3 == textureAtlasSpriteArray[0] ? textureAtlasSpriteArray[4] : (textureAtlasSprite3 == textureAtlasSpriteArray[1] ? textureAtlasSpriteArray[5] : (textureAtlasSprite3 == textureAtlasSpriteArray[2] ? textureAtlasSpriteArray[6] : textureAtlasSprite3));
   }

   private static TextureAtlasSprite getConnectedTextureVerticalHorizontal(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, TextureAtlasSprite textureAtlasSprite, int value3) {
      TextureAtlasSprite[] textureAtlasSpriteArray = connectedProperties.tileIcons;
      TextureAtlasSprite textureAtlasSprite2 = getConnectedTextureVertical(connectedProperties, iBlockAccess, state, pos, value, value2, textureAtlasSprite, value3);
      if (textureAtlasSprite2 != null && textureAtlasSprite2 != textureAtlasSprite && textureAtlasSprite2 != textureAtlasSpriteArray[3]) {
         return textureAtlasSprite2;
      }

      TextureAtlasSprite textureAtlasSprite3 = getConnectedTextureHorizontal(connectedProperties, iBlockAccess, state, pos, value, value2, textureAtlasSprite, value3);
      return textureAtlasSprite3 == textureAtlasSpriteArray[0] ? textureAtlasSpriteArray[4] : (textureAtlasSprite3 == textureAtlasSpriteArray[1] ? textureAtlasSpriteArray[5] : (textureAtlasSprite3 == textureAtlasSpriteArray[2] ? textureAtlasSpriteArray[6] : textureAtlasSprite3));
   }

   private static TextureAtlasSprite getConnectedTextureTop(ConnectedProperties connectedProperties, IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, int value, int value2, TextureAtlasSprite textureAtlasSprite, int value3) {
      boolean flag = false;
      switch (value) {
         case 0:
            if (value2 == 1 || value2 == 0) {
               return null;
            }

            flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.up(), value2, textureAtlasSprite, value3);
            break;
         case 1:
            if (value2 == 3 || value2 == 2) {
               return null;
            }

            flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.south(), value2, textureAtlasSprite, value3);
            break;
         case 2:
            if (value2 == 5 || value2 == 4) {
               return null;
            }

            flag = isNeighbour(connectedProperties, iBlockAccess, state, pos.east(), value2, textureAtlasSprite, value3);
      }

      return flag ? connectedProperties.tileIcons[0] : null;
   }

   public static void updateIcons(TextureMap textureMap) {
      blockProperties = null;
      tileProperties = null;
      spriteQuadMaps = null;
      spriteQuadCompactMaps = null;
      if (OptiFineConfig.axk()) {
         IResourcePack[] iResourcePackArray = OptiFineConfig.awy();

         for (int value = iResourcePackArray.length - 1; value >= 0; value--) {
            IResourcePack iResourcePack = iResourcePackArray[value];
            updateIcons(textureMap, iResourcePack);
         }

         updateIcons(textureMap, OptiFineConfig.getDefaultResourcePack());
         ResourceLocation location = new ResourceLocation("mcpatcher/ctm/default/empty");
         emptySprite = textureMap.registerSprite(location);
         spriteQuadMaps = new Map[textureMap.WB() + 1];
         spriteQuadFullMaps = new Map[textureMap.WB() + 1];
         spriteQuadCompactMaps = new Map[textureMap.WB() + 1][];
         if (blockProperties.length == 0) {
            blockProperties = null;
         }

         if (tileProperties.length == 0) {
            tileProperties = null;
         }
      }
   }

   private static void updateIconEmpty(TextureMap textureMap) {
   }

   public static void updateIcons(TextureMap textureMap, IResourcePack iResourcePack) {
      String[] textArray = ResUtils.collectFiles(iResourcePack, "mcpatcher/ctm/", ".properties", getDefaultCtmPaths());
      Arrays.sort(textArray);
      List list = makePropertyList(tileProperties);
      List list2 = makePropertyList(blockProperties);

      for (String text : textArray) {
         OptiFineConfig.dbg("ConnectedTextures: " + text);

         try {
            ResourceLocation location = new ResourceLocation(text);
            InputStream inputStream = iResourcePack.getInputStream(location);
            if (inputStream == null) {
               OptiFineConfig.warn("ConnectedTextures file not found: " + text);
            } else {
               PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
               propertiesOrdered.load(inputStream);
               inputStream.close();
               ConnectedProperties connectedProperties = new ConnectedProperties(propertiesOrdered, text);
               if (connectedProperties.isValid(text)) {
                  connectedProperties.updateIcons(textureMap);
                  addToTileList(connectedProperties, list);
                  addToBlockList(connectedProperties, list2);
               }
            }
         } catch (FileNotFoundException fileNotFoundException) {
            OptiFineConfig.warn("ConnectedTextures file not found: " + text);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      blockProperties = propertyListToArray(list2);
      tileProperties = propertyListToArray(list);
      multipass = detectMultipass();
      OptiFineConfig.dbg("Multipass connected textures: " + multipass);
   }

   private static List makePropertyList(ConnectedProperties[][] connectedPropertiesArray) {
      ArrayList list = new ArrayList();
      if (connectedPropertiesArray != null) {
         for (ConnectedProperties[] connectedPropertiesArray2 : connectedPropertiesArray) {
            ArrayList list2 = null;
            if (connectedPropertiesArray2 != null) {
               list2 = new ArrayList<>(Arrays.asList(connectedPropertiesArray2));
            }

            list.add(list2);
         }
      }

      return list;
   }

   private static boolean detectMultipass() {
      ArrayList list = new ArrayList();

      for (ConnectedProperties[] connectedPropertiesArray : tileProperties) {
         if (connectedPropertiesArray != null) {
            list.addAll(Arrays.asList(connectedPropertiesArray));
         }
      }

      for (ConnectedProperties[] connectedPropertiesArray2 : blockProperties) {
         if (connectedPropertiesArray2 != null) {
            list.addAll(Arrays.asList(connectedPropertiesArray2));
         }
      }

      ConnectedProperties[] connectedPropertiesArray3 = (ConnectedProperties[])list.toArray(new ConnectedProperties[0]);
      HashSet set = new HashSet();
      HashSet set2 = new HashSet();

      for (ConnectedProperties connectedProperties : connectedPropertiesArray3) {
         if (connectedProperties.matchTileIcons != null) {
            set.addAll(Arrays.asList(connectedProperties.matchTileIcons));
         }

         if (connectedProperties.tileIcons != null) {
            set2.addAll(Arrays.asList(connectedProperties.tileIcons));
         }
      }

      set.retainAll(set2);
      return !set.isEmpty();
   }

   private static ConnectedProperties[][] propertyListToArray(List list) {
      ConnectedProperties[][] connectedPropertiesArray = new ConnectedProperties[list.size()][];

      for (int value = 0; value < list.size(); value++) {
         List list2 = (List)list.get(value);
         if (list2 != null) {
            ConnectedProperties[] connectedPropertiesArray2 = (ConnectedProperties[])list2.toArray(new ConnectedProperties[0]);
            connectedPropertiesArray[value] = connectedPropertiesArray2;
         }
      }

      return connectedPropertiesArray;
   }

   private static void addToTileList(ConnectedProperties connectedProperties, List list) {
      if (connectedProperties.matchTileIcons != null) {
         for (int value = 0; value < connectedProperties.matchTileIcons.length; value++) {
            TextureAtlasSprite textureAtlasSprite = connectedProperties.matchTileIcons[value];
            if (!(textureAtlasSprite instanceof TextureAtlasSprite)) {
               OptiFineConfig.warn("TextureAtlasSprite is not TextureAtlasSprite: " + textureAtlasSprite + ", name: " + textureAtlasSprite.getIconName());
            } else {
               int value2 = textureAtlasSprite.Wl();
               if (value2 < 0) {
                  OptiFineConfig.warn("Invalid tile ID: " + value2 + ", icon: " + textureAtlasSprite.getIconName());
               } else {
                  addToList(connectedProperties, list, value2);
               }
            }
         }
      }
   }

   private static void addToBlockList(ConnectedProperties connectedProperties, List list) {
      if (connectedProperties.matchBlocks != null) {
         for (int value = 0; value < connectedProperties.matchBlocks.length; value++) {
            int value2 = connectedProperties.matchBlocks[value].getBlockId();
            if (value2 < 0) {
               OptiFineConfig.warn("Invalid block ID: " + value2);
            } else {
               addToList(connectedProperties, list, value2);
            }
         }
      }
   }

   private static void addToList(ConnectedProperties connectedProperties, List list, int value) {
      while (value >= list.size()) {
         list.add(null);
      }

      List list2 = (List)list.get(value);
      if (list2 == null) {
         list2 = new ArrayList();
         list.set(value, list2);
      }

      list2.add(connectedProperties);
   }

   private static String[] getDefaultCtmPaths() {
      ArrayList list = new ArrayList();
      String text = "mcpatcher/ctm/default/";
      if (OptiFineConfig.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/glass.png"))) {
         list.add(text + "glass.properties");
         list.add(text + "glasspane.properties");
      }

      if (OptiFineConfig.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/bookshelf.png"))) {
         list.add(text + "bookshelf.properties");
      }

      if (OptiFineConfig.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/sandstone_normal.png"))) {
         list.add(text + "sandstone.properties");
      }

      String[] textArray = new String[]{
         "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "silver", "cyan", "purple", "blue", "brown", "green", "red", "black"
      };

      for (int value = 0; value < textArray.length; value++) {
         String text2 = textArray[value];
         if (OptiFineConfig.isFromDefaultResourcePack(new ResourceLocation("textures/blocks/glass_" + text2 + ".png"))) {
            list.add(text + value + "_glass_" + text2 + "/glass_" + text2 + ".properties");
            list.add(text + value + "_glass_" + text2 + "/glass_pane_" + text2 + ".properties");
         }
      }

      return (String[])list.toArray(new String[0]);
   }
}
