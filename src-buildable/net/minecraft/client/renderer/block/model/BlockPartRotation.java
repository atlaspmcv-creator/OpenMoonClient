package net.minecraft.client.renderer.block.model;

import net.minecraft.util.EnumFacing;
import org.lwjgl.util.vector.l;

public class BlockPartRotation {
   public final l origin;
   public final EnumFacing.Axis axis;
   public final float angle;
   public final boolean rescale;

   public BlockPartRotation(l var1, EnumFacing.Axis var2, float var3, boolean var4) {
      this.origin = var1;
      this.axis = var2;
      this.angle = var3;
      this.rescale = var4;
   }
}
