package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsAxeItemRegular;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class GreataxeOfGluttonyItem extends CsAxeItemRegular {
    public GreataxeOfGluttonyItem() {
        super(Tiers.NETHERITE, 14, -3.2F, new Item.Properties().stacksTo(1));
    }
}