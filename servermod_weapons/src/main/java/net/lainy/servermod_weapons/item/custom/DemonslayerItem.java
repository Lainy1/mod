package net.lainy.servermod_weapons.item.custom;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Item;

public class DemonslayerItem extends SwordItem {
    public DemonslayerItem() {
        super(new Tier() {
            public int getUses() {
                return 240;
            }

            public float getSpeed() {
                return 4f;
            }

            public float getAttackDamageBonus() {
                return 14f;
            }

            public int getLevel() {
                return 1;
            }

            public int getEnchantmentValue() {
                return 2;
            }

            public Ingredient getRepairIngredient() {
                return Ingredient.of();
            }
        }, 3, 1f, new Item.Properties().fireResistant());
    }
}