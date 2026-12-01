package net.lainy.servermodarmors.init;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;

import java.util.function.Supplier;

public enum ModArmorMaterials implements ArmorMaterial {
    cakeMat("cakes", 28, new int[]{1, 2, 3, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    BERSERK("berserk", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    barbarian("barbarian", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
    
    barbarian2("barbarian2", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    mantle("mantle", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    chainmail("chainmail", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    baabsma("baabsma", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    casca("casca", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    skullknight("skullknight", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    zoddarmor("zoddarmor", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

    new_year2026("new_year2026", 28, new int[]{5, 5, 6, 4}, 15,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 1.0F,
            () -> Ingredient.of(Items.REDSTONE)),

    valentine("valentine", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 1.0F,
            () -> Ingredient.of(Items.LEATHER)),

    dragonstone("dragonstone", 28, new int[]{5, 5, 6, 4}, 15,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 1.0F,
            () -> Ingredient.of(Items.STONE)),

    anklave("anklave", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 1.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

    anklave2("anklave2", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 1.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

    bushidou("bushidou", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

    eddie("eddie", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        shogun("shogun", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        suneate("suneate", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        kusadzuri("kusadzuri", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        fartukl("fartukl", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

        fartuk("fartuk", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

        orange_sweater("orange_sweater", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

        dark("dark", 28, new int[]{6, 6, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        armored_chemical("armored_chemical", 28, new int[]{5, 5, 6, 4}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

        magic("magic", 28, new int[]{6, 5, 6, 5}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 1.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        doom("doom", 28, new int[]{5, 5, 6, 4}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

        samurai("samurai", 28, new int[]{6, 5, 6, 5}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 1.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        epsilon("epsilon", 28, new int[]{5, 5, 6, 4}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),

        balloon("balloon", 28, new int[]{5, 5, 6, 4}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 1.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),

        dwarven_armor("dwarven_armor", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        blue_knight_armor("blue_knight_armor", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        blackplate("blackplate", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        blackknightgear("blackknightgear", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        crusader_gear("crusader_gear", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        platearmor("platearmor", 28, new int[]{5, 7, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        platearmor_2("platearmor_2", 28, new int[]{5, 7, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        chainmail_mat("chainmail_mat", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 1.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        battered_armor("battered_armor", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        orcish_armor("orcish_armor", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        orcish_infantry_armor("orcish_infantry_armor", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        orcishgear_3("orcishgear_3", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        fox_hide_armor("fox_hide_armor", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        wolf_hide_armor("wolf_hide_armor", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        snow_wolf_hide_armor("snow_wolf_hide_armor", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 1.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        hound_armor("hound_armor", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        dark_gear("dark_gear", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        darkhood("darkhood", 28, new int[]{1, 2, 3, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        darklordarmor("darklordarmor", 28, new int[]{5, 7, 8, 3}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.5F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        alchemarmor("alchemarmor", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        alchemarmor2("alchemarmor2", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 1.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        nightingale_gear("nightingale_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        ranger_gear("ranger_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        hunter_gear("hunter_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        traveler_gear("traveler_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        gambeson("gambeson", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        lannistersoildergear("lannistersoildergear", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        norman_gear("norman_gear", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        vassal_knight_gear("vassal_knight_gear", 28, new int[]{3, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        elligant_malumclothes("elligant_malumclothes", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        the_grey_wizard_gear("the_grey_wizard_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        old_wiz_gear("old_wiz_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        mystic_gear("mystic_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        sorcerer_gear("sorcerer_gear", 28, new int[]{2, 4, 5, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        dwarven_gear_2("dwarven_gear_2", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        dwarven_adventurer_gear("dwarven_adventurer_gear", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        elitegear("elitegear", 28, new int[]{4, 6, 7, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        greenplate("greenplate", 28, new int[]{5, 7, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        redplate("redplate", 28, new int[]{5, 7, 8, 2}, 15,
            SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        orcish_hood("orcish_hood", 28, new int[]{1, 2, 3, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        theif_gear("theif_gear", 28, new int[]{1, 2, 3, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        dote_armour("dote_armour", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        conqueror_of_hearts("conqueror_of_hearts", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        colossus("colossus", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        ancient_overlord("ancient_overlord", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        harbinger_of_the_plague("harbinger_of_the_plague", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        stranger("stranger", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        twilight_marksman("twilight_marksman", 28, new int[]{2, 5, 6, 2}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        conquerer("conquerer", 50, new int[]{2, 5, 6, 4}, 9,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 2.5F, 0.2F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        crimson("crimson", 35, new int[]{2, 5, 6, 2}, 8,
            SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        smitten_armor("smitten_armor", 65, new int[]{3, 4, 8, 2}, 13,
            SoundEvents.ARMOR_EQUIP_IRON, 1.0F, 0.12F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        clothing("clothing", 15, new int[]{1, 2, 3, 1}, 15,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        iron_golem_clothing("iron_golem_clothing", 25, new int[]{2, 5, 6, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 1.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        banicent("banicent", 15, new int[]{2, 5, 6, 3}, 9,
            SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        clothes("clothes", 15, new int[]{2, 1, 6, 2}, 9,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        cupol("cupol", 15, new int[]{2, 5, 6, 2}, 9,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        gothc("gothc", 15, new int[]{4, 6, 8, 5}, 9,
            SoundEvents.ARMOR_EQUIP_IRON, 2.0F, 0.1F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        koif("koif", 15, new int[]{2, 5, 6, 1}, 9,
            SoundEvents.ARMOR_EQUIP_CHAIN, 0.2F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        milan("milan", 15, new int[]{4, 5, 7, 5}, 9,
            SoundEvents.ARMOR_EQUIP_IRON, 1.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        russ("russ", 15, new int[]{0, 5, 8, 4}, 9,
            SoundEvents.ARMOR_EQUIP_IRON, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        shishac("shishac", 15, new int[]{2, 5, 6, 3}, 9,
            SoundEvents.ARMOR_EQUIP_IRON, 0.7F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        steganka("steganka", 15, new int[]{2, 4, 5, 2}, 9,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER)),
        tevton("tevton", 15, new int[]{3, 3, 5, 5}, 9,
            SoundEvents.ARMOR_EQUIP_CHAIN, 1.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        ushcuinik("ushcuinik", 15, new int[]{2, 2, 5, 3}, 9,
            SoundEvents.ARMOR_EQUIP_CHAIN, 0.3F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        ninja_gold("ninja_gold", 15, new int[]{1, 2, 4, 1}, 25,
            SoundEvents.ARMOR_EQUIP_GOLD, 0.0F, 0.0F,
            () -> Ingredient.of(Items.GOLD_INGOT)),
        ninja_iron("ninja_iron", 20, new int[]{2, 3, 5, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        ninja_diamond("ninja_diamond", 33, new int[]{3, 4, 7, 2}, 12,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 1.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        ninja_steel("ninja_steel", 20, new int[]{2, 3, 6, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 0.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        ninja_netherite("ninja_netherite", 45, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        samurai_ruby("samurai_ruby", 33, new int[]{3, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 1.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_ruby_master("samurai_ruby_master", 33, new int[]{2, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_onyx("samurai_onyx", 33, new int[]{3, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 1.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_onyx_master("samurai_onyx_master", 33, new int[]{2, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_aqua("samurai_aqua", 33, new int[]{3, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 1.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_aqua_master("samurai_aqua_master", 33, new int[]{2, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_jade("samurai_jade", 33, new int[]{3, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 1.0F, 0.0F,
            () -> Ingredient.of(Items.EMERALD)),
        samurai_jade_master("samurai_jade_master", 33, new int[]{2, 6, 8, 2}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 0.0F,
            () -> Ingredient.of(Items.EMERALD)),
        samurai_diamond("samurai_diamond", 33, new int[]{3, 6, 8, 2}, 12,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 1.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_diamond_master("samurai_diamond_master", 33, new int[]{2, 6, 8, 2}, 12,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 0.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_silver("samurai_silver", 20, new int[]{2, 5, 6, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 0.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        samurai_silver_master("samurai_silver_master", 20, new int[]{2, 5, 6, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        samurai_brass("samurai_brass", 33, new int[]{3, 6, 8, 2}, 12,
            SoundEvents.ARMOR_EQUIP_GOLD, 1.0F, 0.0F,
            () -> Ingredient.of(Items.GOLD_INGOT)),
        samurai_netherite("samurai_netherite", 45, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        samurai_netherite_master("samurai_netherite_master", 45, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 2.0F, 0.1F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        samurai_sculk("samurai_sculk", 45, new int[]{4, 7, 9, 4}, 25,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 4.0F, 0.1F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        samurai_amethyst("samurai_amethyst", 35, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2.5F, 0.0F,
            () -> Ingredient.of(Items.AMETHYST_SHARD)),
        samurai_neptun("samurai_neptun", 35, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2.5F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_etyrite("samurai_etyrite", 35, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        samurai_quartz("samurai_quartz", 35, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2.5F, 0.0F,
            () -> Ingredient.of(Items.QUARTZ)),
        samurai_gold("samurai_gold", 15, new int[]{2, 4, 5, 2}, 25,
            SoundEvents.ARMOR_EQUIP_GOLD, 0.5F, 0.0F,
            () -> Ingredient.of(Items.GOLD_INGOT)),
        samurai_gold_master("samurai_gold_master", 15, new int[]{2, 4, 5, 2}, 25,
            SoundEvents.ARMOR_EQUIP_GOLD, 0.0F, 0.0F,
            () -> Ingredient.of(Items.GOLD_INGOT)),
        samurai_iron("samurai_iron", 20, new int[]{2, 5, 6, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 0.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        samurai_iron_master("samurai_iron_master", 20, new int[]{2, 5, 6, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 0.0F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        samurai_steel("samurai_steel", 20, new int[]{3, 5, 7, 2}, 12,
            SoundEvents.ARMOR_EQUIP_IRON, 0.5F, 0.0F,
            () -> Ingredient.of(Items.IRON_INGOT)),
        samurai_mage("samurai_mage", 33, new int[]{3, 6, 8, 3}, 25,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F,
            () -> Ingredient.of(Items.AMETHYST_SHARD)),
        samurai_living("samurai_living", 35, new int[]{3, 6, 8, 3}, 20,
            SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F,
            () -> Ingredient.of(Items.DIAMOND)),
        samurai_straw("samurai_straw", 15, new int[]{1, 1, 1, 1}, 7,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.WHEAT)),
        samurai_tyr("samurai_tyr", 50, new int[]{8, 10, 12, 7}, 25,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 4.0F, 0.2F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        samurai_draco("samurai_draco", 40, new int[]{6, 8, 10, 6}, 15,
            SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.1F,
            () -> Ingredient.of(Items.NETHERITE_INGOT)),
        samurai_cloth("samurai_cloth", 15, new int[]{1, 2, 3, 1}, 12,
            SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
            () -> Ingredient.of(Items.LEATHER));

    private static final int[] HEALTH_PER_SLOT = new int[]{13, 15, 16, 11};

    private final String name;
    private final int durabilityMultiplier;
    private final int[] slotProtections;
    private final int enchantmentValue;
    private final SoundEvent sound;
    private final float toughness;
    private final float knockbackResistance;
    private final Supplier<Ingredient> repairIngredient;

    ModArmorMaterials(String name, int durabilityMultiplier, int[] slotProtections, int enchantmentValue,
                       SoundEvent sound, float toughness, float knockbackResistance, Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.slotProtections = slotProtections;
        this.enchantmentValue = enchantmentValue;
        this.sound = sound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return HEALTH_PER_SLOT[type.getSlot().getIndex()] * this.durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return this.slotProtections[type.getSlot().getIndex()];
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @Override
    public SoundEvent getEquipSound() {
        return this.sound;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    @Override
    public String getName() {
        return "servermod_armors:" + this.name;
    }

    @Override
    public float getToughness() {
        return this.toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }
}


