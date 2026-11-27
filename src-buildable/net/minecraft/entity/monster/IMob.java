package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.IAnimals;

public interface IMob extends IAnimals {
   Predicate<Entity> mobSelector = var0 -> var0 instanceof IMob;
   Predicate<Entity> VISIBLE_MOB_SELECTOR = var0 -> var0 instanceof IMob && !var0.isInvisible();
}
