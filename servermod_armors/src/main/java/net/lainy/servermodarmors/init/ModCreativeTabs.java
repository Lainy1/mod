package net.lainy.servermodarmors.init;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.UniversalArmorItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

@SuppressWarnings({"null", "all"})
public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ServermodAddon.MOD_ID);

    public static final RegistryObject<CreativeModeTab> servermod_armors_TAB = CREATIVE_MODE_TABS.register("servermod_armors_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.hat.get()))
                    .title(Component.translatable("itemGroup.servermod_armors_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.berserk_helmet.get());
                        output.accept(ModItems.berserk_helmet_open.get());
                        output.accept(ModItems.gats_cape.get());
                        output.accept(ModItems.berserk_chestplate.get());
                        output.accept(ModItems.berserk_leggings.get());
                        output.accept(ModItems.berserk_boots.get());
                        output.accept(ModItems.hat.get());
                        output.accept(ModItems.farmer_vil.get());
                        output.accept(ModItems.barbarian_chestplate.get());
                        output.accept(ModItems.barbarian_leggings.get());
                        output.accept(ModItems.barbarian_boots.get());
                        output.accept(ModItems.barbarian2_chestplate.get());
                        output.accept(ModItems.barbarian2_leggings.get());
                        output.accept(ModItems.barbarian2_boots.get());
                        output.accept(ModItems.barbarian_cape.get());
                        output.accept(ModItems.mantle_chestplate.get());
                        output.accept(ModItems.chainmail_chestplate.get());
                        output.accept(ModItems.schierke_hat.get());
                        output.accept(ModItems.schierke_hat_with_hair.get());
                        output.accept(ModItems.shlem.get());
                        output.accept(ModItems.baabsma_chestplate.get());
                        output.accept(ModItems.baabsma_leggings.get());
                        output.accept(ModItems.baabsma_boots.get());
                        output.accept(ModItems.casca_chestplate.get());
                        output.accept(ModItems.casca_leggings.get());
                        output.accept(ModItems.casca_boots.get());
                        output.accept(ModItems.skhelmet.get());
                        output.accept(ModItems.skullknight_chestplate.get());
                        output.accept(ModItems.skullknight_leggings.get());
                        output.accept(ModItems.skullknight_boots.get());
                        output.accept(ModItems.zoddarmor_chestplate.get());
                        output.accept(ModItems.zoddarmor_leggings.get());
                        output.accept(ModItems.zoddarmor_boots.get());
                        output.accept(ModItems.new_year2026_helmet.get());
                        output.accept(ModItems.new_year2026_chestplate.get());
                        output.accept(ModItems.new_year2026_leggings.get());
                        output.accept(ModItems.new_year2026_boots.get());
                        output.accept(ModItems.dragonstone_helmet.get());
                        output.accept(ModItems.dragonstone_chestplate.get());
                        output.accept(ModItems.dragonstone_leggings.get());
                        output.accept(ModItems.dragonstone_boots.get());
                        output.accept(ModItems.valentine_helmet.get());
                        output.accept(ModItems.valentine_chestplate.get());
                        output.accept(ModItems.valentine_leggings.get());
                        output.accept(ModItems.valentine_boots.get());
                        output.accept(ModItems.anklave.get());
                        output.accept(ModItems.minuteman_power.get());
                        output.accept(ModItems.railroad_power.get());
                        output.accept(ModItems.anklave_chestplate.get());
                        output.accept(ModItems.anklave2_chestplate.get());
                        output.accept(ModItems.anklave_leggings.get());
                        output.accept(ModItems.anklave_boots.get());
                        output.accept(ModItems.brimstone.get());
                        output.accept(ModItems.sigareta.get());
                        output.accept(ModItems.hat_cyan.get());
                        output.accept(ModItems.hat_blue.get());
                        output.accept(ModItems.hat_pink.get());
                        output.accept(ModItems.hat_red.get());
                        output.accept(ModItems.hat_lime.get());
                        output.accept(ModItems.ysh.get());
                        output.accept(ModItems.beebee.get());
                        output.accept(ModItems.bandana.get());
                        output.accept(ModItems.medic_mask.get());
                        output.accept(ModItems.plague.get());
                        output.accept(ModItems.cavalier.get());
                        output.accept(ModItems.sniper_robo.get());
                        output.accept(ModItems.shuba.get());
                        output.accept(ModItems.orange_sweater_chestplate.get());
                        output.accept(ModItems.brodie.get());
                        output.accept(ModItems.chepchik.get());
                        output.accept(ModItems.danger.get());
                        output.accept(ModItems.aravbegl.get());
                        output.accept(ModItems.fez.get());
                        output.accept(ModItems.fox.get());
                        output.accept(ModItems.fox_hyper.get());
                        output.accept(ModItems.faradey.get());
                        output.accept(ModItems.fedora_hat.get());
                        output.accept(ModItems.gas_mask.get());
                        output.accept(ModItems.gas_mask_war.get());
                        output.accept(ModItems.gas_resp.get());
                        output.accept(ModItems.resp.get());
                        output.accept(ModItems.haz_mask.get());
                        output.accept(ModItems.n_vision.get());
                        output.accept(ModItems.spy_red.get());
                        output.accept(ModItems.grab.get());
                        output.accept(ModItems.apple_in_chicken_soup.get());
                        output.accept(ModItems.fartukl_leggings.get());
                        output.accept(ModItems.nimb.get());
                        output.accept(ModItems.japan_hat.get());
                        output.accept(ModItems.horns.get());
                        output.accept(ModItems.headph.get());
                        output.accept(ModItems.ecto_goggles.get());
                        output.accept(ModItems.railman.get());
                        output.accept(ModItems.pensne.get());
                        output.accept(ModItems.dragonborn.get());
                        output.accept(ModItems.lonten.get());
                        output.accept(ModItems.svar.get());
                        output.accept(ModItems.fartuk_leggings.get());
                        output.accept(ModItems.kabuto.get());
                        output.accept(ModItems.kabuto_eddie.get());
                        output.accept(ModItems.kabuto_fear.get());
                        output.accept(ModItems.shogun_kabuto.get());
                        output.accept(ModItems.bushidou_chestplate.get());
                        output.accept(ModItems.eddie_chestplate.get());
                        output.accept(ModItems.shogun_chestplate.get());
                        output.accept(ModItems.suneate_leggings.get());
                        output.accept(ModItems.kusadzuri_boots.get());
                        output.accept(ModItems.berlin_helm.get());
                        output.accept(ModItems.crosscher.get());
                        output.accept(ModItems.orlean.get());
                        output.accept(ModItems.sparta.get());
                        output.accept(ModItems.tevton_helm.get());
                        output.accept(ModItems.dark_chestplate.get());
                        output.accept(ModItems.dark_leggings.get());
                        output.accept(ModItems.dark_boots.get());
                        output.accept(ModItems.so_sekiro.get());
                        output.accept(ModItems.armored_chemical_helmet.get());
                        output.accept(ModItems.armored_chemical_chestplate.get());
                        output.accept(ModItems.armored_chemical_leggings.get());
                        output.accept(ModItems.armored_chemical_boots.get());
                        output.accept(ModItems.doom_helmet.get());
                        output.accept(ModItems.doom_chestplate.get());
                        output.accept(ModItems.doom_leggings.get());
                        output.accept(ModItems.doom_boots.get());
                        output.accept(ModItems.epsilon_gasmask.get());
                        output.accept(ModItems.epsilon_balloon.get());
                        output.accept(ModItems.epsilon_armor.get());

                        // === Все предметы мода ===
                        for (var item : ModItems.IMPORTED_ARMOR) {
                            output.accept(item.get());
                        }

                        // === MAGIC_ARMOR ( diamond, dragonsteel, ethereal, golden, ice, iron, netherite ) ===
                        for (var item : ModItems.MAGIC_ARMOR) {
                            output.accept(item.get());
                        }
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}




