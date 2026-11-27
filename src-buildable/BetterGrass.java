import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.BlockMycelium;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;

public class BetterGrass {
   private static boolean betterGrass = true;
   private static boolean betterMycelium = true;
   private static boolean betterPodzol = true;
   private static boolean betterGrassSnow = true;
   private static boolean betterMyceliumSnow = true;
   private static boolean betterPodzolSnow = true;
   private static boolean grassMultilayer = false;
   private static TextureAtlasSprite spriteGrass = null;
   private static TextureAtlasSprite spriteGrassSide = null;
   private static TextureAtlasSprite spriteMycelium = null;
   private static TextureAtlasSprite spritePodzol = null;
   private static TextureAtlasSprite spriteSnow = null;
   private static boolean spritesLoaded = false;
   private static IBakedModel modelCubeGrass = null;
   private static IBakedModel modelCubeMycelium = null;
   private static IBakedModel modelCubePodzol = null;
   private static IBakedModel modelCubeSnow = null;
   private static boolean modelsLoaded = false;
   private static final String TEXTURE_GRASS_DEFAULT = "blocks/grass_top";
   private static final String TEXTURE_GRASS_SIDE_DEFAULT = "blocks/grass_side";
   private static final String TEXTURE_MYCELIUM_DEFAULT = "blocks/mycelium_top";
   private static final String TEXTURE_PODZOL_DEFAULT = "blocks/dirt_podzol_top";
   private static final String TEXTURE_SNOW_DEFAULT = "blocks/snow";

   public static void updateIcons(TextureMap textureMap) {
      spritesLoaded = false;
      modelsLoaded = false;
      loadProperties(textureMap);
   }

   public static void update() {
      if (spritesLoaded) {
         modelCubeGrass = BlockModelUtils.makeModelCube(spriteGrass, 0);
         if (grassMultilayer) {
            IBakedModel iBakedModel = BlockModelUtils.makeModelCube(spriteGrassSide, -1);
            modelCubeGrass = BlockModelUtils.joinModelsCube(iBakedModel, modelCubeGrass);
         }

         modelCubeMycelium = BlockModelUtils.makeModelCube(spriteMycelium, -1);
         modelCubePodzol = BlockModelUtils.makeModelCube(spritePodzol, 0);
         modelCubeSnow = BlockModelUtils.makeModelCube(spriteSnow, -1);
         modelsLoaded = true;
      }
   }

   private static void loadProperties(TextureMap textureMap) {
      betterGrass = true;
      betterMycelium = true;
      betterPodzol = true;
      betterGrassSnow = true;
      betterMyceliumSnow = true;
      betterPodzolSnow = true;
      spriteGrass = textureMap.registerSprite(new ResourceLocation("blocks/grass_top"));
      spriteGrassSide = textureMap.registerSprite(new ResourceLocation("blocks/grass_side"));
      spriteMycelium = textureMap.registerSprite(new ResourceLocation("blocks/mycelium_top"));
      spritePodzol = textureMap.registerSprite(new ResourceLocation("blocks/dirt_podzol_top"));
      spriteSnow = textureMap.registerSprite(new ResourceLocation("blocks/snow"));
      spritesLoaded = true;
      String text = "optifine/bettergrass.properties";

      try {
         ResourceLocation location = new ResourceLocation(text);
         if (!OptiFineConfig.hasResource(location)) {
            return;
         }

         InputStream inputStream = OptiFineConfig.getResourceStream(location);
         if (inputStream == null) {
            return;
         }

         boolean flag = OptiFineConfig.isFromDefaultResourcePack(location);
         if (flag) {
            OptiFineConfig.dbg("BetterGrass: Parsing default configuration " + text);
         } else {
            OptiFineConfig.dbg("BetterGrass: Parsing configuration " + text);
         }

         PropertiesOrdered propertiesOrdered = new PropertiesOrdered();
         propertiesOrdered.load(inputStream);
         inputStream.close();
         betterGrass = getBoolean(propertiesOrdered, "grass", true);
         betterMycelium = getBoolean(propertiesOrdered, "mycelium", true);
         betterPodzol = getBoolean(propertiesOrdered, "podzol", true);
         betterGrassSnow = getBoolean(propertiesOrdered, "grass.snow", true);
         betterMyceliumSnow = getBoolean(propertiesOrdered, "mycelium.snow", true);
         betterPodzolSnow = getBoolean(propertiesOrdered, "podzol.snow", true);
         grassMultilayer = getBoolean(propertiesOrdered, "grass.multilayer", false);
         spriteGrass = registerSprite(propertiesOrdered, "texture.grass", "blocks/grass_top", textureMap);
         spriteGrassSide = registerSprite(propertiesOrdered, "texture.grass_side", "blocks/grass_side", textureMap);
         spriteMycelium = registerSprite(propertiesOrdered, "texture.mycelium", "blocks/mycelium_top", textureMap);
         spritePodzol = registerSprite(propertiesOrdered, "texture.podzol", "blocks/dirt_podzol_top", textureMap);
         spriteSnow = registerSprite(propertiesOrdered, "texture.snow", "blocks/snow", textureMap);
      } catch (IOException iOException) {
         OptiFineConfig.warn("Error reading: " + text + ", " + iOException.getClass().getName() + ": " + iOException.getMessage());
      }
   }

   private static TextureAtlasSprite registerSprite(Properties properties, String text, String text2, TextureMap textureMap) {
      String text3 = properties.getProperty(text);
      if (text3 == null) {
         text3 = text2;
      }

      ResourceLocation location = new ResourceLocation("textures/" + text3 + ".png");
      if (!OptiFineConfig.hasResource(location)) {
         OptiFineConfig.warn("BetterGrass texture not found: " + location);
         text3 = text2;
      }

      ResourceLocation location2 = new ResourceLocation(text3);
      return textureMap.registerSprite(location2);
   }

   public static List getFaceQuads(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, List list) {
      if (facing == EnumFacing.UP || facing == EnumFacing.DOWN) {
         return list;
      }

      if (!modelsLoaded) {
         return list;
      }

      Block block = state.getBlock();
      return block instanceof BlockMycelium
         ? getFaceQuadsMycelium(iBlockAccess, state, pos, facing, list)
         : (block instanceof BlockDirt ? getFaceQuadsDirt(iBlockAccess, state, pos, facing, list) : (block instanceof BlockGrass ? getFaceQuadsGrass(iBlockAccess, state, pos, facing, list) : list));
   }

   private static List getFaceQuadsMycelium(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, List list) {
      Block block = iBlockAccess.getBlockState(pos.up()).getBlock();
      boolean flag = block == Blocks.snow || block == Blocks.snow_layer;
      if (OptiFineConfig.isBetterGrassFancy()) {
         if (flag) {
            if (betterMyceliumSnow && getBlockAt(pos, facing, iBlockAccess) == Blocks.snow_layer) {
               return modelCubeSnow.getFaceQuads(facing);
            }
         } else if (betterMycelium && getBlockAt(pos.down(), facing, iBlockAccess) == Blocks.mycelium) {
            return modelCubeMycelium.getFaceQuads(facing);
         }
      } else if (flag) {
         if (betterMyceliumSnow) {
            return modelCubeSnow.getFaceQuads(facing);
         }
      } else if (betterMycelium) {
         return modelCubeMycelium.getFaceQuads(facing);
      }

      return list;
   }

   private static List getFaceQuadsDirt(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, List list) {
      Block block = getBlockAt(pos, EnumFacing.UP, iBlockAccess);
      if (state.getValue(BlockDirt.VARIANT) != BlockDirt.DirtType.PODZOL) {
         return list;
      }

      boolean flag = block == Blocks.snow || block == Blocks.snow_layer;
      if (OptiFineConfig.isBetterGrassFancy()) {
         if (flag) {
            if (betterPodzolSnow && getBlockAt(pos, facing, iBlockAccess) == Blocks.snow_layer) {
               return modelCubeSnow.getFaceQuads(facing);
            }
         } else if (betterPodzol) {
            BlockPos pos2 = pos.down().offset(facing);
            IBlockState state2 = iBlockAccess.getBlockState(pos2);
            if (state2.getBlock() == Blocks.dirt && state2.getValue(BlockDirt.VARIANT) == BlockDirt.DirtType.PODZOL) {
               return modelCubePodzol.getFaceQuads(facing);
            }
         }
      } else if (flag) {
         if (betterPodzolSnow) {
            return modelCubeSnow.getFaceQuads(facing);
         }
      } else if (betterPodzol) {
         return modelCubePodzol.getFaceQuads(facing);
      }

      return list;
   }

   private static List getFaceQuadsGrass(IBlockAccess iBlockAccess, IBlockState state, BlockPos pos, EnumFacing facing, List list) {
      Block block = iBlockAccess.getBlockState(pos.up()).getBlock();
      boolean flag = block == Blocks.snow || block == Blocks.snow_layer;
      if (OptiFineConfig.isBetterGrassFancy()) {
         if (flag) {
            if (betterGrassSnow && getBlockAt(pos, facing, iBlockAccess) == Blocks.snow_layer) {
               return modelCubeSnow.getFaceQuads(facing);
            }
         } else if (betterGrass && getBlockAt(pos.down(), facing, iBlockAccess) == Blocks.grass) {
            return modelCubeGrass.getFaceQuads(facing);
         }
      } else if (flag) {
         if (betterGrassSnow) {
            return modelCubeSnow.getFaceQuads(facing);
         }
      } else if (betterGrass) {
         return modelCubeGrass.getFaceQuads(facing);
      }

      return list;
   }

   private static Block getBlockAt(BlockPos pos, EnumFacing facing, IBlockAccess iBlockAccess) {
      BlockPos pos2 = pos.offset(facing);
      return iBlockAccess.getBlockState(pos2).getBlock();
   }

   private static boolean getBoolean(Properties properties, String text, boolean flag) {
      String text2 = properties.getProperty(text);
      return text2 == null ? flag : Boolean.parseBoolean(text2);
   }
}
