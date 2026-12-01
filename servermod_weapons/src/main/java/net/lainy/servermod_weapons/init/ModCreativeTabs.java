package net.lainy.servermod_weapons.init;

import net.lainy.servermod_weapons.ServermodWeapons;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ServermodWeapons.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SERVERMOD_WEAPONS_TAB = CREATIVE_MODE_TABS.register("servermod_weapons_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Items.IRON_SWORD))
                    .title(Component.translatable("itemGroup.servermod_weapons_tab"))
                    .displayItems((parameters, output) -> {
                        ModItems.addCreative(output);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
