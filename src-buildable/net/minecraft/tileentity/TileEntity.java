package net.minecraft.tileentity;

import com.google.common.collect.Maps;
import java.util.Map;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.util.vector.m;

public abstract class TileEntity {
   private static final Logger logger = LogManager.getLogger();
   private static final Map<String, Class<? extends TileEntity>> nameToClassMap = Maps.newHashMap();
   private static final Map<Class<? extends TileEntity>, String> classToNameMap = Maps.newHashMap();
   protected World worldObj;
   protected BlockPos pos = BlockPos.ORIGIN;
   protected boolean tileEntityInvalid;
   private int blockMetadata = -1;
   protected Block blockType;
   public boolean occluded;
   private m projected;

   private static void addMapping(Class<? extends TileEntity> var0, String var1) {
      if (nameToClassMap.containsKey(var1)) {
         throw new IllegalArgumentException("Duplicate id: " + var1);
      }

      nameToClassMap.put(var1, var0);
      classToNameMap.put(var0, var1);
   }

   public World getWorld() {
      return this.worldObj;
   }

   public void setWorldObj(World var1) {
      this.worldObj = var1;
   }

   public boolean hasWorldObj() {
      return this.worldObj != null;
   }

   public void readFromNBT(NBTTagCompound var1) {
      this.pos = new BlockPos(
         var1.getInteger("ClientboundLocationPacket"), var1.getInteger("ClientboundPitEventsPacket"), var1.getInteger("ServerboundPartyInfoPacket")
      );
   }

   public void writeToNBT(NBTTagCompound var1) {
      String var2 = classToNameMap.get(this.getClass());
      if (var2 == null) {
         throw new RuntimeException(this.getClass() + " is missing a mapping! This is a bug!");
      }

      var1.setString("id", var2);
      var1.setInteger("ClientboundLocationPacket", this.pos.getX());
      var1.setInteger("ClientboundPitEventsPacket", this.pos.getY());
      var1.setInteger("ServerboundPartyInfoPacket", this.pos.getZ());
   }

   public static TileEntity createAndLoadEntity(NBTTagCompound var0) {
      TileEntity var1 = null;

      try {
         Class var2 = nameToClassMap.get(var0.getString("id"));
         if (var2 != null) {
            var1 = (TileEntity)var2.getDeclaredConstructor().newInstance();
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      if (var1 != null) {
         var1.readFromNBT(var0);
      } else {
         logger.warn("Skipping BlockEntity with id " + var0.getString("id"));
      }

      return var1;
   }

   public int getBlockMetadata() {
      if (this.blockMetadata == -1) {
         IBlockState var1 = this.worldObj.getBlockState(this.pos);
         this.blockMetadata = var1.getBlock().getMetaFromState(var1);
      }

      return this.blockMetadata;
   }

   public void markDirty() {
      if (this.worldObj != null) {
         IBlockState var1 = this.worldObj.getBlockState(this.pos);
         this.blockMetadata = var1.getBlock().getMetaFromState(var1);
         this.worldObj.markChunkDirty(this.pos, this);
         if (this.getBlockType() != Blocks.air) {
            this.worldObj.f(this.pos, this.getBlockType());
         }
      }
   }

   public double getDistanceSq(double var1, double var3, double var5) {
      double var7 = this.pos.getX() + 0.5 - var1;
      double var9 = this.pos.getY() + 0.5 - var3;
      double var11 = this.pos.getZ() + 0.5 - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double getMaxRenderDistanceSquared() {
      return 4096.0;
   }

   public BlockPos getPos() {
      return this.pos;
   }

   public Block getBlockType() {
      if (this.blockType == null) {
         this.blockType = this.worldObj.getBlockState(this.pos).getBlock();
      }

      return this.blockType;
   }

   public Packet getDescriptionPacket() {
      return null;
   }

   public boolean isInvalid() {
      return this.tileEntityInvalid;
   }

   public void invalidate() {
      this.tileEntityInvalid = true;
   }

   public void validate() {
      this.tileEntityInvalid = false;
   }

   public boolean receiveClientEvent(int var1, int var2) {
      return false;
   }

   public void updateContainingBlockInfo() {
      this.blockType = null;
      this.blockMetadata = -1;
   }

   public AxisAlignedBB getRenderBoundingBox() {
      AxisAlignedBB var1 = AxisAlignedBB.aIs;
      Block var2 = this.blockType;
      if (var2 == Blocks.enchanting_table) {
         var1 = new AxisAlignedBB(this.getPos(), this.getPos().add(1, 1, 1));
      } else if (var2 == Blocks.chest || var2 == Blocks.trapped_chest) {
         var1 = new AxisAlignedBB(this.getPos().add(-1, 0, -1), this.getPos().add(2, 2, 2));
      } else if (var2 != null && var2 != Blocks.beacon) {
         AxisAlignedBB var3;
         try {
            var3 = var2.getCollisionBoundingBox(this.worldObj, this.getPos(), this.worldObj.getBlockState(this.getPos()));
         } catch (Exception var5) {
            var3 = new AxisAlignedBB(this.getPos().add(-1, 0, -1), this.getPos().add(1, 1, 1));
         }

         if (var3 != null) {
            var1 = var3;
         }
      }

      return var1;
   }

   public void addInfoToCrashReport(CrashReportCategory var1) {
      var1.addCrashSectionCallable("Name", () -> classToNameMap.get(this.getClass()) + " // " + this.getClass().getCanonicalName());
      if (this.worldObj != null) {
         CrashReportCategory.addBlockInfo(var1, this.pos, this.getBlockType(), this.getBlockMetadata());
         var1.addCrashSectionCallable("Actual block type", () -> {
            int var1x = Block.getIdFromBlock(this.worldObj.getBlockState(this.pos).getBlock());

            try {
               return String.format("ID #%d (%s // %s)", var1x, Block.bf(var1x).getUnlocalizedName(), Block.bf(var1x).getClass().getCanonicalName());
            } catch (Throwable var3) {
               return "ID #" + var1x;
            }
         });
         var1.addCrashSectionCallable("Actual block data value", () -> {
            IBlockState var1x = this.worldObj.getBlockState(this.pos);
            int var2 = var1x.getBlock().getMetaFromState(var1x);
            if (var2 < 0) {
               return "Unknown? (Got " + var2 + ")";
            }

            String var3 = String.format("%4s", Integer.toBinaryString(var2)).replace(" ", "0");
            return String.format("%1$d / 0x%1$X / 0b%2$s", var2, var3);
         });
      }
   }

   public void setPos(BlockPos var1) {
      this.pos = var1;
   }

   public boolean func_183000_F() {
      return false;
   }

   @Generated
   public m acw() {
      return this.projected;
   }

   @Generated
   public TileEntity b(m var1) {
      this.projected = var1;
      return this;
   }

   static {
      addMapping(TileEntityFurnace.class, "Furnace");
      addMapping(TileEntityChest.class, "Chest");
      addMapping(TileEntityEnderChest.class, "EnderChest");
      addMapping(BlockJukebox.TileEntityJukebox.class, "RecordPlayer");
      addMapping(TileEntityDispenser.class, "Trap");
      addMapping(TileEntityDropper.class, "Dropper");
      addMapping(TileEntitySign.class, "Sign");
      addMapping(TileEntityMobSpawner.class, "MobSpawner");
      addMapping(TileEntityNote.class, "Music");
      addMapping(TileEntityPiston.class, "Piston");
      addMapping(TileEntityBrewingStand.class, "Cauldron");
      addMapping(TileEntityEnchantmentTable.class, "EnchantTable");
      addMapping(TileEntityEndPortal.class, "Airportal");
      addMapping(TileEntityCommandBlock.class, "Control");
      addMapping(TileEntityBeacon.class, "Beacon");
      addMapping(TileEntitySkull.class, "Skull");
      addMapping(TileEntityDaylightDetector.class, "DLDetector");
      addMapping(TileEntityHopper.class, "Hopper");
      addMapping(TileEntityComparator.class, "Comparator");
      addMapping(TileEntityFlowerPot.class, "FlowerPot");
      addMapping(TileEntityBanner.class, "Banner");
   }
}
