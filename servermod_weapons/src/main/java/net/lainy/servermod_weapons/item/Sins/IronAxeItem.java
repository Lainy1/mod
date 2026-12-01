package net.lainy.servermod_weapons.item.Sins;

import net.lainy.servermod_weapons.item.Cs.CsAxeItemRegular;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;

public class IronAxeItem extends CsAxeItemRegular {
    public IronAxeItem() {
        super(Tiers.IRON, 8, -3.0F, new Item.Properties().stacksTo(1));
    }
}