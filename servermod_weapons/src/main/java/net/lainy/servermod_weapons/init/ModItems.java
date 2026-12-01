package net.lainy.servermod_weapons.init;

import net.lainy.servermod_weapons.ServermodWeapons;
import net.lainy.servermod_weapons.item.Sins.*;
import net.lainy.servermod_weapons.item.TotemItem;
import net.lainy.servermod_weapons.item.Cs.*;
import net.lainy.servermod_weapons.item.IronSmithhammerItem;
import net.lainy.servermod_weapons.item.GoldenSmithhammerItem;
import net.lainy.servermod_weapons.item.DiamondSmithhammerItem;
import net.lainy.servermod_weapons.item.NetheriteSmithhammerItem;
import net.lainy.servermod_weapons.item.babylon.*;
import net.lainy.servermod_weapons.item.custom.DemonslayerItem;
import net.lainy.servermod_weapons.item.custom.Katana3Item;
import net.lainy.servermod_weapons.item.custom.RittaItem;
import net.lainy.servermod_weapons.item.custom.KostyItem;
import net.lainy.servermod_weapons.item.ReverseGunItem;
import net.lainy.servermod_weapons.item.custom.KosItem;
import net.lainy.servermod_weapons.item.custom.SekItem;
import net.lainy.servermod_weapons.item.custom.KlenItem;
import net.lainy.servermod_weapons.item.custom.Kos2Item;
import net.lainy.servermod_weapons.item.custom.KlinokItem;
import net.lainy.servermod_weapons.item.custom.SwordyearItem;
import net.lainy.servermod_weapons.item.custom.TridentSpearItem;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.lainy.servermod_weapons.item.samurai.KunaiWeaponItem;
import net.lainy.servermod_weapons.item.samurai.SamuraiGeoWeaponItem;
import net.lainy.servermod_weapons.item.samurai.SamuraiWeaponTiers;
import net.lainy.servermod_weapons.item.samurai.ShurikenWeaponItem;
import net.lainy.servermod_weapons.item.samurai.SpiritKatanaItem;
import net.lainy.servermod_weapons.item.sao.KagemitsuG4Item;
import net.lainy.servermod_weapons.item.sao.LiberatorShieldItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ServermodWeapons.MOD_ID);
    public static final RegistryObject<SwordItem> item2ndcasca_sword = ITEMS.register("2ndcasca_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item2nd_duel_with_griffith = ITEMS.register("2nd_duel_with_griffith", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item81_manga_chapters = ITEMS.register("81_manga_chapters", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<ShieldItem> itemarm_cannon = ITEMS.register("arm_cannon", () -> new ShieldItem(new Item.Properties()));
    public static final RegistryObject<ShieldItem> itemarm_cannon_not_slim = ITEMS.register("arm_cannon_not_slim", () -> new ShieldItem(new Item.Properties()));
    public static final RegistryObject<AxeItem> itemaxe_of_the_gnomes = ITEMS.register("axe_of_the_gnomes", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemazan_weapon = ITEMS.register("azan_weapon", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itembazuso_axe = ITEMS.register("bazuso_axe", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> itembehelit = ITEMS.register("behelit", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> itembehel1t = ITEMS.register("behel1t", () -> new Item(new Item.Properties()));
    public static final RegistryObject<AxeItem> itembehelit_sword = ITEMS.register("behelit_sword", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemcasca_sword = ITEMS.register("casca_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemdakaweapon = ITEMS.register("dakaweapon", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemduel_with_grifith = ITEMS.register("duel_with_grifith", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemds4 = ITEMS.register("ds4", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemfirst_sword = ITEMS.register("first_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemfirst_griffith_sword = ITEMS.register("first_griffith_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemg1r = ITEMS.register("g1r", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemg2r = ITEMS.register("g2r", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemgaston_sword = ITEMS.register("gaston_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemlastgg = ITEMS.register("lastgg", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemgold_ages = ITEMS.register("gold_ages", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemg1iffith_sword = ITEMS.register("g1iffith_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemgriffith_sword = ITEMS.register("griffith_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<ShieldItem> itemgrunbeldshield = ITEMS.register("grunbeldshield", () -> new ShieldItem(new Item.Properties()));
    public static final RegistryObject<AxeItem> itemswordgrunbeldshield = ITEMS.register("swordgrunbeldshield", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> itemgrunbeldshieldbow = ITEMS.register("grunbeldshieldbow", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> itemgrunbeldshieldcrossbow = ITEMS.register("grunbeldshieldcrossbow", () -> new Item(new Item.Properties()));
    public static final RegistryObject<AxeItem> itemhammer_axe = ITEMS.register("hammer_axe", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemisidoro_cutlass = ITEMS.register("isidoro_cutlass", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> itemivarela = ITEMS.register("ivarela", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> itemlocuslance = ITEMS.register("locuslance", () -> new TridentSpearItem(new Item.Properties(), "geo/item/locuslance", "animations/weapon_types/locuslance.animation.json"));
    public static final RegistryObject<SwordItem> itemmonster_horn = ITEMS.register("monster_horn", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> itempuck = ITEMS.register("puck", () -> new Item(new Item.Properties()));
    public static final RegistryObject<SwordItem> itemsadg = ITEMS.register("sadg", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemserpico_sword = ITEMS.register("serpico_sword", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemsilver_blade = ITEMS.register("silver_blade", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemskelet1 = ITEMS.register("skelet1", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemskelet2 = ITEMS.register("skelet2", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemskelet3 = ITEMS.register("skelet3", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemskelet4 = ITEMS.register("skelet4", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemskelet5 = ITEMS.register("skelet5", () -> new SwordItem(Tiers.IRON, 3, -2.4F, new Item.Properties()));
    public static final RegistryObject<ShieldItem> itemskshield = ITEMS.register("skshield", () -> new ShieldItem(new Item.Properties()));
    public static final RegistryObject<AxeItem> itemskull_knight_sword = ITEMS.register("skull_knight_sword", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemsnake_lord = ITEMS.register("snake_lord", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> itemstaff_schierke = ITEMS.register("staff_schierke", () -> new Item(new Item.Properties()));
    public static final RegistryObject<AxeItem> itemsylph_sword = ITEMS.register("sylph_sword", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemtroll1 = ITEMS.register("troll1", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> itemtroll2 = ITEMS.register("troll2", () -> new Item(new Item.Properties()));
    public static final RegistryObject<AxeItem> itemtroll3 = ITEMS.register("troll3", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemtroll4 = ITEMS.register("troll4", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> itemwitchsbroom = ITEMS.register("witchsbroom", () -> new Item(new Item.Properties()));
    public static final RegistryObject<AxeItem> item1997hkilling = ITEMS.register("1997hkilling", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemzodd_axe = ITEMS.register("zodd_axe", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemfirst_zodd_sword = ITEMS.register("first_zodd_sword", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itemhorse_killing = ITEMS.register("horse_killing", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    public static final RegistryObject<AxeItem> itempenultimate_zodd_sword = ITEMS.register("penultimate_zodd_sword", () -> new AxeItem(Tiers.IRON, 5, -3.0F, new Item.Properties()));
    
    // Custom items from servermod
    public static final RegistryObject<SwordItem> itemdemonslayer = ITEMS.register("demonslayer", () -> new DemonslayerItem());
    public static final RegistryObject<SwordItem> itemkatana_3 = ITEMS.register("katana_3", () -> new Katana3Item());
    public static final RegistryObject<AxeItem> itemritta = ITEMS.register("ritta", () -> new RittaItem());
    public static final RegistryObject<SwordItem> itemkosty = ITEMS.register("kosty", () -> new KostyItem());
    public static final RegistryObject<AxeItem> itemkos = ITEMS.register("kos", () -> new KosItem());
    public static final RegistryObject<AxeItem> itemsek = ITEMS.register("sek", () -> new SekItem());
    public static final RegistryObject<SwordItem> itemklen = ITEMS.register("klen", () -> new KlenItem());
    public static final RegistryObject<AxeItem> itemkos_2 = ITEMS.register("kos_2", () -> new Kos2Item());
    public static final RegistryObject<SwordItem> itemklinok = ITEMS.register("klinok", () -> new KlinokItem());
    public static final RegistryObject<SwordItem> itemswordyear = ITEMS.register("swordyear", () -> new SwordyearItem());
    public static final RegistryObject<Item> itemreversegun = ITEMS.register("reversegun", () -> new ReverseGunItem());

    // Smithhammer items
    public static final RegistryObject<IronSmithhammerItem> itemiron_smithhammer = ITEMS.register("iron_smithhammer", () -> new IronSmithhammerItem());
    public static final RegistryObject<GoldenSmithhammerItem> itemgolden_smithhammer = ITEMS.register("golden_smithhammer", () -> new GoldenSmithhammerItem());
    public static final RegistryObject<DiamondSmithhammerItem> itemdiamond_smithhammer = ITEMS.register("diamond_smithhammer", () -> new DiamondSmithhammerItem());
    public static final RegistryObject<NetheriteSmithhammerItem> itemnetherite_smithhammer = ITEMS.register("netherite_smithhammer", () -> new NetheriteSmithhammerItem());

    // Babylon weapons items (Diamond)
    public static final RegistryObject<DiamondGreatswordItem> babylon_diamond_greatsword = ITEMS.register("diamond_greatsword", () -> new DiamondGreatswordItem());
    public static final RegistryObject<DiamondLongswordItem> babylon_diamond_longsword = ITEMS.register("diamond_longsword", () -> new DiamondLongswordItem());
    public static final RegistryObject<DiamondDaggerItem> babylon_diamond_dagger = ITEMS.register("diamond_dagger", () -> new DiamondDaggerItem());
    public static final RegistryObject<Item> babylon_diamond_spear = ITEMS.register("diamond_spear", () -> new TridentSpearItem(new Item.Properties(), "geo/item/diamond_spear", "animations/weapon_types/spear.animation.json"));
    public static final RegistryObject<DiamondStaffItem> babylon_diamond_staff = ITEMS.register("diamond_staff", () -> new DiamondStaffItem());
    public static final RegistryObject<DiamondClawsItem> babylon_diamond_claws = ITEMS.register("diamond_claws", () -> new DiamondClawsItem());
    public static final RegistryObject<DiamondSickleItem> babylon_diamond_sickle = ITEMS.register("diamond_sickle", () -> new DiamondSickleItem());
    public static final RegistryObject<DiamondTachiItem> babylon_diamond_tachi = ITEMS.register("diamond_tachi", () -> new DiamondTachiItem());

    // Babylon weapons items (Netherite)
    public static final RegistryObject<NetheriteGreatswordItem> babylon_netherite_greatsword = ITEMS.register("netherite_greatsword", () -> new NetheriteGreatswordItem());
    public static final RegistryObject<NetheriteLongswordItem> babylon_netherite_longsword = ITEMS.register("netherite_longsword", () -> new NetheriteLongswordItem());
    public static final RegistryObject<NetheriteDaggerItem> babylon_netherite_dagger = ITEMS.register("netherite_dagger", () -> new NetheriteDaggerItem());
    public static final RegistryObject<Item> babylon_netherite_spear = ITEMS.register("netherite_spear", () -> new TridentSpearItem(new Item.Properties().fireResistant(), "geo/item/netherite_spear", "animations/weapon_types/spear.animation.json"));
    public static final RegistryObject<NetheriteStaffItem> babylon_netherite_staff = ITEMS.register("netherite_staff", () -> new NetheriteStaffItem());
    public static final RegistryObject<NetheriteClawsItem> babylon_netherite_claws = ITEMS.register("netherite_claws", () -> new NetheriteClawsItem());
    public static final RegistryObject<NetheriteSickleItem> babylon_netherite_sickle = ITEMS.register("netherite_sickle", () -> new NetheriteSickleItem());
    public static final RegistryObject<NetheriteTachiItem> babylon_netherite_tachi = ITEMS.register("netherite_tachi", () -> new NetheriteTachiItem());

    // Babylon weapons items (Dragonsteel)
    public static final RegistryObject<DragonsteelGreatswordItem> babylon_dragonsteel_greatsword = ITEMS.register("dragonsteel_greatsword", () -> new DragonsteelGreatswordItem());
    public static final RegistryObject<DragonsteelLongswordItem> babylon_dragonsteel_longsword = ITEMS.register("dragonsteel_longsword", () -> new DragonsteelLongswordItem());
    public static final RegistryObject<DragonsteelDaggerItem> babylon_dragonsteel_dagger = ITEMS.register("dragonsteel_dagger", () -> new DragonsteelDaggerItem());
    public static final RegistryObject<Item> babylon_dragonsteel_spear = ITEMS.register("dragonsteel_spear", () -> new TridentSpearItem(new Item.Properties().fireResistant(), "geo/item/dragonsteel_spear", "animations/weapon_types/spear.animation.json"));
    public static final RegistryObject<DragonsteelStaffItem> babylon_dragonsteel_staff = ITEMS.register("dragonsteel_staff", () -> new DragonsteelStaffItem());
    public static final RegistryObject<DragonsteelClawsItem> babylon_dragonsteel_claws = ITEMS.register("dragonsteel_claws", () -> new DragonsteelClawsItem());
    public static final RegistryObject<DragonsteelSickleItem> babylon_dragonsteel_sickle = ITEMS.register("dragonsteel_sickle", () -> new DragonsteelSickleItem());
    public static final RegistryObject<DragonsteelTachiItem> babylon_dragonsteel_tachi = ITEMS.register("dragonsteel_tachi", () -> new DragonsteelTachiItem());

    // Totem items
    public static final RegistryObject<Item> itemplace = ITEMS.register("puke", () -> new TotemItem(
        new Item.Properties().stacksTo(1),
        new MobEffectInstance[] {
            new MobEffectInstance(MobEffects.REGENERATION, 400, 1),
            new MobEffectInstance(MobEffects.ABSORPTION, 200, 1),
            new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 200, 0)
        },
        60
    ));
    
    public static final RegistryObject<Item> itemivarela_totem = ITEMS.register("ivarela_totem", () -> new TotemItem(
        new Item.Properties().stacksTo(1),
        new MobEffectInstance[] {
            new MobEffectInstance(MobEffects.REGENERATION, 600, 2),
            new MobEffectInstance(MobEffects.ABSORPTION, 400, 2),
            new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 300, 1),
            new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 1)
        },
        120
    ));
    
// Jujutsu Craft weapons
    public static final RegistryObject<SwordItem> itemsword_black = ITEMS.register("sword_black", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemsword_kusakabe = ITEMS.register("sword_kusakabe", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemsword_miwa_kasumi = ITEMS.register("sword_miwa_kasumi", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemsword_of_extermination = ITEMS.register("sword_of_extermination", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemsword_okkotsu_yuta = ITEMS.register("sword_okkotsu_yuta", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemsword_shigemo = ITEMS.register("sword_shigemo", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> iteminverted_spear_of_heaven = ITEMS.register("inverted_spear_of_heaven", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> itemg_staff = ITEMS.register("g_staff", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));

    // Celestisynth items
    public static final RegistryObject<CrescentiaItem> item_crescentia = ITEMS.register("crescentia", () -> new CrescentiaItem());
    public static final RegistryObject<BreezebreakerItem> item_breezebreaker = ITEMS.register("breezebreaker", () -> new BreezebreakerItem());
    public static final RegistryObject<PoltergeistItem> item_poltergeist = ITEMS.register("poltergeist", () -> new PoltergeistItem());
    public static final RegistryObject<RainfallSerenityItem> item_rainfall_serenity = ITEMS.register("rainfall_serenity", () -> new RainfallSerenityItem());
    public static final RegistryObject<FrostboundItem> item_frostbound = ITEMS.register("frostbound", () -> new FrostboundItem());
    public static final RegistryObject<KeresItem> item_keres = ITEMS.register("keres", () -> new KeresItem());

    // Sins Weapons items
    public static final RegistryObject<SwordItem> item_bone_sword = ITEMS.register("bone_sword", () -> new SwordItem(Tiers.IRON, 6, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_curved_dagger = ITEMS.register("curved_dagger", () -> new SwordItem(Tiers.IRON, 6, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_daggers_of_greed = ITEMS.register("daggers_of_greed", () -> new SwordItem(Tiers.IRON, 6, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_dragon_greatsword = ITEMS.register("dragon_greatsword", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_greatsword = ITEMS.register("greatsword", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_greatsword_of_wrath = ITEMS.register("greatsword_of_wrath", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_halberd_of_pride = ITEMS.register("halberd_of_pride", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_holy_demonic_sword = ITEMS.register("holy_demonic_sword", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_iron_greatsword = ITEMS.register("iron_greatsword", () -> new SwordItem(Tiers.DIAMOND, 8, -2.4F, new Item.Properties()));
    public static final RegistryObject<AxeItem> item_iron_axe = ITEMS.register("iron_axe", () -> new IronAxeItem());
    public static final RegistryObject<AxeItem> item_iron_scythe = ITEMS.register("iron_scythe", () -> new AxeItem(Tiers.IRON, 7, -3.0F, new Item.Properties()));
    public static final RegistryObject<Item> item_iron_spear = ITEMS.register("iron_spear", () -> new TridentSpearItem(new Item.Properties(), "geo/item/spear", "animations/weapon_types/spear.animation.json"));
    public static final RegistryObject<SwordItem> item_iron_sword = ITEMS.register("iron_sword", () -> new SwordItem(Tiers.IRON, 6, -2.4F, new Item.Properties()));
    public static final RegistryObject<AxeItem> item_scythe_of_sloth = ITEMS.register("scythe_of_sloth", () -> new AxeItem(Tiers.IRON, 7, -3.0F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_sickles_of_envy = ITEMS.register("sickles_of_envy", () -> new SwordItem(Tiers.IRON, 6, -2.4F, new Item.Properties()));
    public static final RegistryObject<Item> item_spear_of_lust = ITEMS.register("spear_of_lust", () -> new TridentSpearItem(new Item.Properties(), "geo/item/spear", "animations/weapon_types/spear.animation.json"));
    public static final RegistryObject<SwordItem> item_stone_greatsword = ITEMS.register("stone_greatsword", () -> new SwordItem(Tiers.STONE, 5, -2.4F, new Item.Properties()));
    public static final RegistryObject<AxeItem> item_greataxe_of_gluttony = ITEMS.register("greataxe_of_gluttony", () -> new GreataxeOfGluttonyItem());

    // Samurai Weapons
    public static final RegistryObject<SwordItem> item_katana = ITEMS.register("katana",
            () -> new SwordItem(SamuraiWeaponTiers.STEEL, 1, -2.0F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_wakizashi = ITEMS.register("wakizashi",
            () -> new SwordItem(SamuraiWeaponTiers.STEEL, 0, -1.7F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_samurai_naginata = ITEMS.register("samurai_naginata",
            () -> new SwordItem(SamuraiWeaponTiers.STEEL, 1, -2.7F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_nagamaki = ITEMS.register("nagamaki",
            () -> new SwordItem(SamuraiWeaponTiers.STEEL, 1, -2.6F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_shuko = ITEMS.register("shuko",
            () -> new SwordItem(SamuraiWeaponTiers.STEEL, -2, -1.5F, new Item.Properties()));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_tetsubo = ITEMS.register("tetsubo",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.STEEL, 6, -3.4F, new Item.Properties(), "tetsubo", "tetsubo"));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_odachi = ITEMS.register("odachi",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.STEEL, 2, -2.4F, new Item.Properties(), "odachi", "odachi"));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_tonbukiri = ITEMS.register("tonbukiri",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.STEEL, 1, -2.7F, new Item.Properties(), "tonbukiri", "tonbukiri"));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_kamayari = ITEMS.register("kamayari",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.STEEL, 1, -2.6F, new Item.Properties(), "kamayari", "kamayari"));
    public static final RegistryObject<KunaiWeaponItem> item_kunai = ITEMS.register("kunai",
            () -> new KunaiWeaponItem(SamuraiWeaponTiers.STEEL, -2, -2.0F, new Item.Properties(), 6.0F));
    public static final RegistryObject<SwordItem> item_kama = ITEMS.register("kama",
            () -> new SwordItem(SamuraiWeaponTiers.STEEL, -2, -1.5F, new Item.Properties()));
    public static final RegistryObject<SwordItem> item_sai = ITEMS.register("sai",
            () -> new SwordItem(SamuraiWeaponTiers.STEEL, -2, -1.5F, new Item.Properties()));
    public static final RegistryObject<ShurikenWeaponItem> item_shuriken = ITEMS.register("shuriken",
            () -> new ShurikenWeaponItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<SwordItem> item_katana_netherite = ITEMS.register("katana_netherite",
            () -> new SwordItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.0F, new Item.Properties().fireResistant()));
    public static final RegistryObject<SwordItem> item_wakizashi_netherite = ITEMS.register("wakizashi_netherite",
            () -> new SwordItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 1, -1.7F, new Item.Properties().fireResistant()));
    public static final RegistryObject<SwordItem> item_naginata_netherite = ITEMS.register("naginata_netherite",
            () -> new SwordItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.7F, new Item.Properties().fireResistant()));
    public static final RegistryObject<SwordItem> item_nagamaki_netherite = ITEMS.register("nagamaki_netherite",
            () -> new SwordItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.6F, new Item.Properties().fireResistant()));
    public static final RegistryObject<SwordItem> item_shuko_netherite = ITEMS.register("shuko_netherite",
            () -> new SwordItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, -1, -1.5F, new Item.Properties().fireResistant()));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_tetsubo_netherite = ITEMS.register("tetsubo_netherite",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 8, -3.4F, new Item.Properties().fireResistant(), "tetsubo", "tetsubo_netherite"));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_odachi_netherite = ITEMS.register("odachi_netherite",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 3, -2.4F, new Item.Properties().fireResistant(), "odachi", "odachi_netherite"));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_tonbukiri_netherite = ITEMS.register("tonbukiri_netherite",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.7F, new Item.Properties().fireResistant(), "tonbukiri", "tonbukiri_netherite"));
    public static final RegistryObject<SamuraiGeoWeaponItem> item_kamayari_netherite = ITEMS.register("kamayari_netherite",
            () -> new SamuraiGeoWeaponItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.6F, new Item.Properties().fireResistant(), "kamayari", "kamayari_netherite"));
    public static final RegistryObject<KunaiWeaponItem> item_kunai_netherite = ITEMS.register("kunai_netherite",
            () -> new KunaiWeaponItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, -1, -2.0F, new Item.Properties().fireResistant(), 8.0F));
    public static final RegistryObject<SwordItem> item_kama_netherite = ITEMS.register("kama_netherite",
            () -> new SwordItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, -1, -1.5F, new Item.Properties().fireResistant()));
    public static final RegistryObject<SwordItem> item_sai_netherite = ITEMS.register("sai_netherite",
            () -> new SwordItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, -1, -1.5F, new Item.Properties().fireResistant()));

    public static final RegistryObject<SpiritKatanaItem> item_katana_oni = ITEMS.register("katana_oni",
            () -> new SpiritKatanaItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.0F,
                    new Item.Properties().rarity(Rarity.RARE).fireResistant(), SpiritKatanaItem.SpiritType.ONI));
    public static final RegistryObject<SpiritKatanaItem> item_katana_kitsune = ITEMS.register("katana_kitsune",
            () -> new SpiritKatanaItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.0F,
                    new Item.Properties().rarity(Rarity.RARE).fireResistant(), SpiritKatanaItem.SpiritType.KITSUNE));
    public static final RegistryObject<SpiritKatanaItem> item_katana_kitsune_blue = ITEMS.register("katana_kitsune_blue",
            () -> new SpiritKatanaItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.0F,
                    new Item.Properties().rarity(Rarity.RARE).fireResistant(), SpiritKatanaItem.SpiritType.KITSUNE_BLUE));
    public static final RegistryObject<SpiritKatanaItem> item_katana_akaname = ITEMS.register("katana_akaname",
            () -> new SpiritKatanaItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.0F,
                    new Item.Properties().rarity(Rarity.RARE).fireResistant(), SpiritKatanaItem.SpiritType.AKANAME));
    public static final RegistryObject<SpiritKatanaItem> item_katana_jorogumo = ITEMS.register("katana_jorogumo",
            () -> new SpiritKatanaItem(SamuraiWeaponTiers.NETHERITE_SAMURAI, 2, -2.0F,
                    new Item.Properties().rarity(Rarity.RARE).fireResistant(), SpiritKatanaItem.SpiritType.JOROGUMO));

    // Sword Art Online Swords & Shield
    public static final RegistryObject<SwordItem> item_elucidator = ITEMS.register("elucidator",
            () -> new SwordItem(Tiers.NETHERITE, 5, -2.2F, new Item.Properties().rarity(Rarity.RARE).fireResistant()));
    public static final RegistryObject<SwordItem> item_dark_repulser = ITEMS.register("dark_repulser",
            () -> new SwordItem(Tiers.NETHERITE, 5, -2.2F, new Item.Properties().rarity(Rarity.RARE).fireResistant()));
    public static final RegistryObject<SwordItem> item_blue_rose = ITEMS.register("blue_rose",
            () -> new SwordItem(Tiers.NETHERITE, 5, -2.3F, new Item.Properties().rarity(Rarity.RARE).fireResistant()));
    public static final RegistryObject<SwordItem> item_shining_light = ITEMS.register("shining_light",
            () -> new SwordItem(Tiers.NETHERITE, 4, -1.9F, new Item.Properties().rarity(Rarity.RARE).fireResistant()));
    public static final RegistryObject<KagemitsuG4Item> item_kagemitsu_g4 = ITEMS.register("kagemitsu_g4",
            () -> new KagemitsuG4Item());
    public static final RegistryObject<SwordItem> item_night_sky = ITEMS.register("night_sky",
            () -> new SwordItem(Tiers.NETHERITE, 5, -2.3F, new Item.Properties().rarity(Rarity.RARE).fireResistant()));
    public static final RegistryObject<SwordItem> item_excalibur = ITEMS.register("excalibur",
            () -> new SwordItem(Tiers.NETHERITE, 6, -2.3F, new Item.Properties().rarity(Rarity.EPIC).fireResistant()));
    public static final RegistryObject<SwordItem> item_great_sword = ITEMS.register("great_sword",
            () -> new SwordItem(Tiers.NETHERITE, 7, -2.9F, new Item.Properties().rarity(Rarity.RARE).fireResistant()));
    public static final RegistryObject<SwordItem> item_liberator = ITEMS.register("liberator",
            () -> new SwordItem(Tiers.NETHERITE, 5, -2.3F, new Item.Properties().rarity(Rarity.RARE).fireResistant()));
    public static final RegistryObject<LiberatorShieldItem> item_liberator_shield = ITEMS.register("liberator_shield",
            () -> new LiberatorShieldItem());

    public static void register(net.minecraftforge.eventbus.api.IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    public static void addCreative(net.minecraft.world.item.CreativeModeTab.Output output) {        
        output.accept(item2ndcasca_sword.get());
        output.accept(item2nd_duel_with_griffith.get());
        output.accept(item81_manga_chapters.get());
        output.accept(itemarm_cannon.get());
        output.accept(itemarm_cannon_not_slim.get());
        output.accept(itemaxe_of_the_gnomes.get());
        output.accept(itemazan_weapon.get());
        output.accept(itembazuso_axe.get());
        output.accept(itembehel1t.get());
        output.accept(itembehelit_sword.get());
        output.accept(itemcasca_sword.get());
        output.accept(itemdakaweapon.get());
        output.accept(itemduel_with_grifith.get());
        output.accept(itemds4.get());
        output.accept(itemfirst_sword.get());
        output.accept(itemfirst_griffith_sword.get());
        output.accept(itemg1r.get());
        output.accept(itemg2r.get());
        output.accept(itemgaston_sword.get());
        output.accept(itemlastgg.get());
        output.accept(itemgold_ages.get());
        output.accept(itemg1iffith_sword.get());
        output.accept(itemgriffith_sword.get());
        output.accept(itemgrunbeldshield.get());
        output.accept(itemswordgrunbeldshield.get());
        output.accept(itemgrunbeldshieldbow.get());
        output.accept(itemgrunbeldshieldcrossbow.get());
        output.accept(itemhammer_axe.get());
        output.accept(itemisidoro_cutlass.get());
        output.accept(itemivarela.get());
        output.accept(itemlocuslance.get());
        output.accept(itemmonster_horn.get());
        output.accept(itempuck.get());
        output.accept(itemsadg.get());
        output.accept(itemserpico_sword.get());
        output.accept(itemsilver_blade.get());
        output.accept(itemskelet1.get());
        output.accept(itemskelet2.get());
        output.accept(itemskelet3.get());
        output.accept(itemskelet4.get());
        output.accept(itemskelet5.get());
        output.accept(itemskshield.get());
        output.accept(itemskull_knight_sword.get());
        output.accept(itemsnake_lord.get());
        output.accept(itemstaff_schierke.get());
        output.accept(itemsylph_sword.get());
        output.accept(itemtroll1.get());
        output.accept(itemtroll2.get());
        output.accept(itemtroll3.get());
        output.accept(itemtroll4.get());
        output.accept(itemwitchsbroom.get());
        output.accept(item1997hkilling.get());
        output.accept(itemzodd_axe.get());
        output.accept(itemfirst_zodd_sword.get());
        output.accept(itemhorse_killing.get());
        output.accept(itempenultimate_zodd_sword.get());
        
        // Custom items from servermod
        output.accept(itemdemonslayer.get());
        output.accept(itemkatana_3.get());
        output.accept(itemritta.get());
        output.accept(itemkosty.get());
        output.accept(itemkos.get());
        output.accept(itemsek.get());
        output.accept(itemklen.get());
        output.accept(itemkos_2.get());
        output.accept(itemklinok.get());
        output.accept(itemswordyear.get());

        output.accept(itemreversegun.get());
        // Smithhammer items
        output.accept(itemiron_smithhammer.get());
        output.accept(itemgolden_smithhammer.get());
        output.accept(itemdiamond_smithhammer.get());
        output.accept(itemnetherite_smithhammer.get());

        // Babylon weapons items (Diamond)
        output.accept(babylon_diamond_greatsword.get());
        output.accept(babylon_diamond_longsword.get());
        output.accept(babylon_diamond_dagger.get());
        output.accept(babylon_diamond_spear.get());
        output.accept(babylon_diamond_staff.get());
        output.accept(babylon_diamond_claws.get());
        output.accept(babylon_diamond_sickle.get());
        output.accept(babylon_diamond_tachi.get());

        // Babylon weapons items (Netherite)
        output.accept(babylon_netherite_greatsword.get());
        output.accept(babylon_netherite_longsword.get());
        output.accept(babylon_netherite_dagger.get());
        output.accept(babylon_netherite_spear.get());
        output.accept(babylon_netherite_staff.get());
        output.accept(babylon_netherite_claws.get());
        output.accept(babylon_netherite_sickle.get());
        output.accept(babylon_netherite_tachi.get());

        // Babylon weapons items (Dragonsteel)
        output.accept(babylon_dragonsteel_greatsword.get());
        output.accept(babylon_dragonsteel_longsword.get());
        output.accept(babylon_dragonsteel_dagger.get());
        output.accept(babylon_dragonsteel_spear.get());
        output.accept(babylon_dragonsteel_staff.get());
        output.accept(babylon_dragonsteel_claws.get());
        output.accept(babylon_dragonsteel_sickle.get());
        output.accept(babylon_dragonsteel_tachi.get());

        // Totem items
        output.accept(itemplace.get());
        output.accept(itemivarela_totem.get());
        
        // Jujutsu Craft weapons
        output.accept(itemsword_black.get());
        output.accept(itemsword_kusakabe.get());
        output.accept(itemsword_miwa_kasumi.get());
        output.accept(itemsword_of_extermination.get());
        output.accept(itemsword_okkotsu_yuta.get());
        output.accept(itemsword_shigemo.get());
        output.accept(iteminverted_spear_of_heaven.get());
        output.accept(itemg_staff.get());

        // Celestisynth items
        output.accept(item_crescentia.get());
        output.accept(item_breezebreaker.get());
        output.accept(item_poltergeist.get());
        output.accept(item_rainfall_serenity.get());
        output.accept(item_frostbound.get());
        output.accept(item_keres.get());

        // Sins Weapons items
        output.accept(item_bone_sword.get());
        output.accept(item_curved_dagger.get());
        output.accept(item_daggers_of_greed.get());
        output.accept(item_dragon_greatsword.get());
        output.accept(item_greataxe_of_gluttony.get());
        output.accept(item_greatsword.get());
        output.accept(item_greatsword_of_wrath.get());
        output.accept(item_halberd_of_pride.get());
        output.accept(item_holy_demonic_sword.get());
        output.accept(item_iron_axe.get());
        output.accept(item_iron_greatsword.get());
        output.accept(item_iron_scythe.get());
        output.accept(item_iron_spear.get());
        output.accept(item_iron_sword.get());
        output.accept(item_scythe_of_sloth.get());
        output.accept(item_sickles_of_envy.get());
        output.accept(item_spear_of_lust.get());
        output.accept(item_stone_greatsword.get());

        // Samurai Weapons
        output.accept(item_katana.get());
        output.accept(item_wakizashi.get());
        output.accept(item_samurai_naginata.get());
        output.accept(item_nagamaki.get());
        output.accept(item_shuko.get());
        output.accept(item_tetsubo.get());
        output.accept(item_odachi.get());
        output.accept(item_tonbukiri.get());
        output.accept(item_kamayari.get());
        output.accept(item_kunai.get());
        output.accept(item_kama.get());
        output.accept(item_sai.get());
        output.accept(item_shuriken.get());
        output.accept(item_katana_netherite.get());
        output.accept(item_wakizashi_netherite.get());
        output.accept(item_naginata_netherite.get());
        output.accept(item_nagamaki_netherite.get());
        output.accept(item_shuko_netherite.get());
        output.accept(item_tetsubo_netherite.get());
        output.accept(item_odachi_netherite.get());
        output.accept(item_tonbukiri_netherite.get());
        output.accept(item_kamayari_netherite.get());
        output.accept(item_kunai_netherite.get());
        output.accept(item_kama_netherite.get());
        output.accept(item_sai_netherite.get());
        output.accept(item_katana_oni.get());
        output.accept(item_katana_kitsune.get());
        output.accept(item_katana_kitsune_blue.get());
        output.accept(item_katana_akaname.get());
        output.accept(item_katana_jorogumo.get());

        // Sword Art Online Swords & Shield
        output.accept(item_elucidator.get());
        output.accept(item_dark_repulser.get());
        output.accept(item_blue_rose.get());
        output.accept(item_shining_light.get());
        output.accept(item_kagemitsu_g4.get());
        output.accept(item_night_sky.get());
        output.accept(item_excalibur.get());
        output.accept(item_great_sword.get());
        output.accept(item_liberator.get());
        output.accept(item_liberator_shield.get());

    }
}
