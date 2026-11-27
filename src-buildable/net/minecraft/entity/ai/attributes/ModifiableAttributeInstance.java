package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;

public class ModifiableAttributeInstance implements IAttributeInstance {
   private final BaseAttributeMap attributeMap;
   private final IAttribute genericAttribute;
   private final Map<Integer, Set<AttributeModifier>> mapByOperation = Maps.newHashMap();
   private final Map<String, Set<AttributeModifier>> mapByName = Maps.newHashMap();
   private final Map<UUID, AttributeModifier> mapByUUID = Maps.newHashMap();
   private double baseValue;
   private boolean needsUpdate = true;
   private boolean needsUpdateSpeed = true;
   private double cachedValue;
   private double cachedValueSpeed;
   private Camera moduleCamera;

   public ModifiableAttributeInstance(BaseAttributeMap var1, IAttribute var2) {
      this.attributeMap = var1;
      this.genericAttribute = var2;
      this.baseValue = var2.getDefaultValue();

      for (int var3 = 0; var3 < 3; var3++) {
         this.mapByOperation.put(var3, Sets.newHashSet());
      }
   }

   @Override
   public IAttribute getAttribute() {
      return this.genericAttribute;
   }

   @Override
   public double getBaseValue() {
      return this.baseValue;
   }

   @Override
   public void setBaseValue(double var1) {
      if (var1 != this.getBaseValue()) {
         this.baseValue = var1;
         this.flagForUpdate();
      }
   }

   @Override
   public Collection<AttributeModifier> getModifiersByOperation(int var1) {
      return this.mapByOperation.get(var1);
   }

   @Override
   public Collection<AttributeModifier> func_111122_c() {
      HashSet var1 = Sets.newHashSet();

      for (int var2 = 0; var2 < 3; var2++) {
         var1.addAll(this.getModifiersByOperation(var2));
      }

      return var1;
   }

   @Override
   public AttributeModifier getModifier(UUID var1) {
      return this.mapByUUID.get(var1);
   }

   @Override
   public boolean hasModifier(AttributeModifier var1) {
      return this.mapByUUID.get(var1.getID()) != null;
   }

   @Override
   public void applyModifier(AttributeModifier var1) {
      if (this.getModifier(var1.getID()) != null) {
         throw new IllegalArgumentException("Modifier is already applied on this attribute!");
      }

      Set var2 = this.mapByName.computeIfAbsent(var1.getName(), var0 -> Sets.newHashSet());
      this.mapByOperation.get(var1.getOperation()).add(var1);
      var2.add(var1);
      this.mapByUUID.put(var1.getID(), var1);
      this.flagForUpdate();
   }

   protected void flagForUpdate() {
      this.needsUpdate = true;
      this.needsUpdateSpeed = true;
      this.attributeMap.func_180794_a(this);
   }

   @Override
   public void removeModifier(AttributeModifier var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         Set var3 = this.mapByOperation.get(var2);
         var3.remove(var1);
      }

      Set var4 = this.mapByName.get(var1.getName());
      if (var4 != null) {
         var4.remove(var1);
         if (var4.isEmpty()) {
            this.mapByName.remove(var1.getName());
         }
      }

      this.mapByUUID.remove(var1.getID());
      this.flagForUpdate();
   }

   @Override
   public void removeAllModifiers() {
      Collection var1 = this.func_111122_c();
      if (var1 != null) {
         for (AttributeModifier var3 : Lists.newArrayList(var1)) {
            this.removeModifier(var3);
         }
      }
   }

   @Override
   public void a(boolean var1, Collection<AttributeModifier> var2) {
      Collection var3 = this.func_111122_c();
      if (var3 != null) {
         for (AttributeModifier var5 : Lists.newArrayList(var3)) {
            if (var5.getID() != EntityLivingBase.sprintingSpeedBoostModifierUUID || var1 || this.d(var2)) {
               this.removeModifier(var5);
            }
         }
      }
   }

   private boolean d(Collection<AttributeModifier> var1) {
      for (AttributeModifier var3 : var1) {
         if (var3.getID().equals(EntityLivingBase.sprintingSpeedBoostModifierUUID)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public double getAttributeValue() {
      if (this.needsUpdate) {
         this.cachedValue = this.bX(false);
         this.needsUpdate = false;
      }

      return this.cachedValue;
   }

   @Override
   public double afC() {
      if (this.needsUpdateSpeed) {
         this.cachedValueSpeed = this.bX(true);
         this.needsUpdateSpeed = false;
      }

      return this.cachedValueSpeed;
   }

   private double bX(boolean var1) {
      double var2 = this.getBaseValue();

      for (AttributeModifier var5 : this.func_180375_b(0)) {
         var2 += var5.getAmount();
      }

      double var8 = var2;

      for (AttributeModifier var7 : this.func_180375_b(1)) {
         var8 += var2 * var7.getAmount();
      }

      for (AttributeModifier var10 : this.func_180375_b(2)) {
         if (var10.getAmount() % 0.2F != 0.0 || this.afE() || !var1) {
            var8 *= 1.0 + var10.getAmount();
         }
      }

      return this.genericAttribute.clampValue(var8);
   }

   private Collection<AttributeModifier> func_180375_b(int var1) {
      HashSet var2 = Sets.newHashSet(this.getModifiersByOperation(var1));

      for (IAttribute var3 = this.genericAttribute.func_180372_d(); var3 != null; var3 = var3.func_180372_d()) {
         IAttributeInstance var4 = this.attributeMap.getAttributeInstance(var3);
         if (var4 != null) {
            var2.addAll(var4.getModifiersByOperation(var1));
         }
      }

      return var2;
   }

   private boolean afE() {
      if (this.moduleCamera == null) {
         this.moduleCamera = MoonClient.getInstance().getModuleManager().getByClass(Camera.class);
      }

      return !this.moduleCamera.isEnabled() || !this.moduleCamera.removeSpeedEffect.getValue();
   }
}
