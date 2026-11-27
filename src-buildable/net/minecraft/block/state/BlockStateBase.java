package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.ResourceLocation;

public abstract class BlockStateBase implements IBlockState {
   private static final Joiner COMMA_JOINER = Joiner.on(',');
   private static final Function<Entry<IProperty, Comparable>, String> MAP_ENTRY_TO_STRING = var0 -> {
      if (var0 == null) {
         return "<NULL>";
      }

      IProperty var1 = (IProperty)var0.getKey();
      return var1.getName() + "=" + var1.getName((Comparable)var0.getValue());
   };
   private int blockId = -1;
   private int blockStateId = -1;
   private int metadata = -1;
   private ResourceLocation blockLocation = null;

   public int Id() {
      if (this.blockId < 0) {
         this.blockId = Block.getIdFromBlock(this.He());
      }

      return this.blockId;
   }

   public int Ie() {
      if (this.blockStateId < 0) {
         this.blockStateId = Block.getStateId(this);
      }

      return this.blockStateId;
   }

   public int getMetadata() {
      if (this.metadata < 0) {
         this.metadata = this.He().getMetaFromState(this);
      }

      return this.metadata;
   }

   public ResourceLocation If() {
      if (this.blockLocation == null) {
         this.blockLocation = Block.blockRegistry.getNameForObject(this.He());
      }

      return this.blockLocation;
   }

   @Override
   public <T extends Comparable<T>> IBlockState cycleProperty(IProperty<T> var1) {
      return this.a(var1, cyclePropertyValue(var1.getAllowedValues(), this.b(var1)));
   }

   protected static <T> T cyclePropertyValue(Collection<T> var0, T var1) {
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         if (var2.next().equals(var1)) {
            if (var2.hasNext()) {
               return (T)var2.next();
            }

            return (T)var0.iterator().next();
         }
      }

      return (T)var2.next();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(Block.blockRegistry.getNameForObject(this.He()));
      if (!this.Ic().isEmpty()) {
         var1.append("[");
         COMMA_JOINER.appendTo(var1, this.Ic().entrySet().stream().map(MAP_ENTRY_TO_STRING::apply).collect(Collectors.toList()));
         var1.append("]");
      }

      return var1.toString();
   }
}
