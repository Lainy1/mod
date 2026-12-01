package net.lainy.servermodarmors.init;

import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.Custom3DHatItem;
import net.lainy.servermodarmors.item.Custom3DItem;
import net.lainy.servermodarmors.item.CustomGeoArmorItem;
import net.lainy.servermodarmors.item.nightItem;
import net.lainy.servermodarmors.item.ArmoredChemicalItem;
import net.lainy.servermodarmors.item.SosekiroArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.entity.EquipmentSlot;
import net.lainy.servermodarmors.item.UniversalArmorItem;
import net.lainy.servermodarmors.item.ImportedArmorItem;
import net.lainy.servermodarmors.item.DoomItem;
import net.lainy.servermodarmors.item.ConquererHelmetItem;
import net.lainy.servermodarmors.item.SmittenArmorItem;
import net.lainy.servermodarmors.item.VillagerClothingItem;
import net.lainy.servermodarmors.item.SamuraiGeoArmorItem;

import java.util.ArrayList;
import java.util.List;

public class ModItems {
    // РЎРѕР·РґР°РµРј СЃРїРёСЃРѕРє (DeferredRegister) РґР»СЏ РїСЂРµРґРјРµС‚РѕРІ РЅР°С€РµРіРѕ РјРѕРґР°
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ServermodAddon.MOD_ID);

    public static final List<RegistryObject<Item>> IMPORTED_ARMOR = new ArrayList<>();
    public static final List<RegistryObject<Item>> MAGIC_ARMOR = new ArrayList<>();

    // Р РµРіРёСЃС‚СЂРёСЂСѓРµРј РЅР°С€Сѓ 3D-С€Р»СЏРїСѓ (id РїСЂРµРґРјРµС‚Р°: "my_3d_hat")
    public static final RegistryObject<Item> berserk_helmet = ITEMS.register("berserk_helmet",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> berserk_helmet_open = ITEMS.register("berserk_helmet_open",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> berserk_chestplate = ITEMS.register("berserk_chestplate",
        () -> new ArmorItem(ModArmorMaterials.BERSERK, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> berserk_leggings = ITEMS.register("berserk_leggings",
        () -> new ArmorItem(ModArmorMaterials.BERSERK, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> berserk_boots = ITEMS.register("berserk_boots",
        () -> new ArmorItem(ModArmorMaterials.BERSERK, ArmorItem.Type.BOOTS, new Item.Properties()));

     public static final RegistryObject<Item> hat = ITEMS.register("hat",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> barbarian_chestplate = ITEMS.register("barbarian_chestplate",
        () -> new ArmorItem(ModArmorMaterials.barbarian, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> barbarian_leggings = ITEMS.register("barbarian_leggings",
        () -> new ArmorItem(ModArmorMaterials.barbarian, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> barbarian_boots = ITEMS.register("barbarian_boots",
        () -> new ArmorItem(ModArmorMaterials.barbarian, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> gats_cape = ITEMS.register("gats_cape",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> barbarian2_chestplate = ITEMS.register("barbarian2_chestplate",
        () -> new ArmorItem(ModArmorMaterials.barbarian2, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> barbarian2_leggings = ITEMS.register("barbarian2_leggings",
        () -> new ArmorItem(ModArmorMaterials.barbarian2, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> barbarian2_boots = ITEMS.register("barbarian2_boots",
        () -> new ArmorItem(ModArmorMaterials.barbarian2, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> barbarian_cape = ITEMS.register("barbarian_cape",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> mantle_chestplate = ITEMS.register("mantle_chestplate",
        () -> new ArmorItem(ModArmorMaterials.mantle, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> chainmail_chestplate = ITEMS.register("chainmail_chestplate",
        () -> new ArmorItem(ModArmorMaterials.chainmail, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> schierke_hat = ITEMS.register("schierke_hat",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> schierke_hat_with_hair = ITEMS.register("schierke_hat_with_hair",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> shlem = ITEMS.register("shlem",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> baabsma_chestplate = ITEMS.register("baabsma_chestplate",
        () -> new ArmorItem(ModArmorMaterials.baabsma, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> baabsma_leggings = ITEMS.register("baabsma_leggings",
        () -> new ArmorItem(ModArmorMaterials.baabsma, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> baabsma_boots = ITEMS.register("baabsma_boots",
        () -> new ArmorItem(ModArmorMaterials.baabsma, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> casca_chestplate = ITEMS.register("casca_chestplate",
        () -> new ArmorItem(ModArmorMaterials.casca, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> casca_leggings = ITEMS.register("casca_leggings",
        () -> new ArmorItem(ModArmorMaterials.casca, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> casca_boots = ITEMS.register("casca_boots",
        () -> new ArmorItem(ModArmorMaterials.casca, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> skullknight_chestplate = ITEMS.register("skullknight_chestplate",
        () -> new ArmorItem(ModArmorMaterials.skullknight, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> skullknight_leggings = ITEMS.register("skullknight_leggings",
        () -> new ArmorItem(ModArmorMaterials.skullknight, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> skullknight_boots = ITEMS.register("skullknight_boots",
        () -> new ArmorItem(ModArmorMaterials.skullknight, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> zoddarmor_chestplate = ITEMS.register("zoddarmor_chestplate",
        () -> new ArmorItem(ModArmorMaterials.zoddarmor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> zoddarmor_leggings = ITEMS.register("zoddarmor_leggings",
        () -> new ArmorItem(ModArmorMaterials.zoddarmor, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> zoddarmor_boots = ITEMS.register("zoddarmor_boots",
        () -> new ArmorItem(ModArmorMaterials.zoddarmor, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> skhelmet = ITEMS.register("skhelmet",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> new_year2026_helmet = ITEMS.register("new_year2026_helmet",
        () -> new ArmorItem(ModArmorMaterials.new_year2026, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> new_year2026_chestplate = ITEMS.register("new_year2026_chestplate",
        () -> new ArmorItem(ModArmorMaterials.new_year2026, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> new_year2026_leggings = ITEMS.register("new_year2026_leggings",
        () -> new ArmorItem(ModArmorMaterials.new_year2026, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> new_year2026_boots = ITEMS.register("new_year2026_boots",
        () -> new ArmorItem(ModArmorMaterials.new_year2026, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> dragonstone_helmet = ITEMS.register("dragonstone_helmet",
        () -> new ArmorItem(ModArmorMaterials.dragonstone, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> dragonstone_chestplate = ITEMS.register("dragonstone_chestplate",
        () -> new ArmorItem(ModArmorMaterials.dragonstone, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dragonstone_leggings = ITEMS.register("dragonstone_leggings",
        () -> new ArmorItem(ModArmorMaterials.dragonstone, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> dragonstone_boots = ITEMS.register("dragonstone_boots",
        () -> new ArmorItem(ModArmorMaterials.dragonstone, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> valentine_helmet = ITEMS.register("valentine_helmet",
        () -> new ArmorItem(ModArmorMaterials.valentine, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> valentine_chestplate = ITEMS.register("valentine_chestplate",
        () -> new ArmorItem(ModArmorMaterials.valentine, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> valentine_leggings = ITEMS.register("valentine_leggings",
        () -> new ArmorItem(ModArmorMaterials.valentine, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> valentine_boots = ITEMS.register("valentine_boots",
        () -> new ArmorItem(ModArmorMaterials.valentine, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> anklave = ITEMS.register("anklave",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> minuteman_power = ITEMS.register("minuteman_power",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> railroad_power = ITEMS.register("railroad_power",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> anklave_chestplate = ITEMS.register("anklave_chestplate",
        () -> new ArmorItem(ModArmorMaterials.anklave, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> anklave2_chestplate = ITEMS.register("anklave2_chestplate",
        () -> new ArmorItem(ModArmorMaterials.anklave2, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> anklave_leggings = ITEMS.register("anklave_leggings",
        () -> new ArmorItem(ModArmorMaterials.anklave, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> anklave_boots = ITEMS.register("anklave_boots",
        () -> new ArmorItem(ModArmorMaterials.anklave, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> brimstone = ITEMS.register("brimstone",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> sigareta = ITEMS.register("sigareta",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> hat_cyan = ITEMS.register("hat_cyan",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> hat_red = ITEMS.register("hat_red",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));
 
    public static final RegistryObject<Item> hat_pink = ITEMS.register("hat_pink",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> hat_blue = ITEMS.register("hat_blue",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> hat_lime = ITEMS.register("hat_lime",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> ysh = ITEMS.register("ysh",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> farmer_vil = ITEMS.register("farmer_vil",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> bandana = ITEMS.register("bandana",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> beebee = ITEMS.register("beebee",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> medic_mask = ITEMS.register("medic_mask",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> plague = ITEMS.register("plague",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> cavalier = ITEMS.register("cavalier",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> sniper_robo = ITEMS.register("sniper_robo",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> chepchik = ITEMS.register("chepchik",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> shuba = ITEMS.register("shuba",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> brodie = ITEMS.register("brodie",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> danger = ITEMS.register("danger",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> aravbegl = ITEMS.register("aravbegl",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> fez = ITEMS.register("fez",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> fox = ITEMS.register("fox",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> fox_hyper = ITEMS.register("fox_hyper",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> fedora_hat = ITEMS.register("fedora_hat",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> gas_mask = ITEMS.register("gas_mask",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> gas_mask_war = ITEMS.register("gas_mask_war",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> gas_resp = ITEMS.register("gas_resp",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> haz_mask = ITEMS.register("haz_mask",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> n_vision = ITEMS.register("n_vision",
        () -> new nightItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> spy_red = ITEMS.register("spy_red",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> grab = ITEMS.register("grab",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> apple_in_chicken_soup = ITEMS.register("apple_in_chicken_soup",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> resp = ITEMS.register("resp",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> nimb = ITEMS.register("nimb",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> japan_hat = ITEMS.register("japan_hat",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> horns = ITEMS.register("horns",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> headph = ITEMS.register("headph",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> faradey = ITEMS.register("faradey",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> ecto_goggles = ITEMS.register("ecto_goggles",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> pensne = ITEMS.register("pensne",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> dragonborn = ITEMS.register("dragonborn",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> lonten = ITEMS.register("lonten",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> railman = ITEMS.register("railman",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> svar = ITEMS.register("svar",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> kabuto = ITEMS.register("kabuto",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> kabuto_eddie = ITEMS.register("kabuto_eddie",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> kabuto_fear = ITEMS.register("kabuto_fear",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> shogun_kabuto = ITEMS.register("shogun_kabuto",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));
    
    public static final RegistryObject<Item> berlin_helm = ITEMS.register("berlin_helm",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> crosscher = ITEMS.register("crosscher",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> orlean = ITEMS.register("orlean",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> sparta = ITEMS.register("sparta",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> tevton_helm = ITEMS.register("tevton_helm",
        () -> new Custom3DHatItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> bushidou_chestplate = ITEMS.register("bushidou_chestplate",
        () -> new ArmorItem(ModArmorMaterials.bushidou, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> eddie_chestplate = ITEMS.register("eddie_chestplate",
        () -> new ArmorItem(ModArmorMaterials.eddie, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> shogun_chestplate = ITEMS.register("shogun_chestplate",
        () -> new ArmorItem(ModArmorMaterials.shogun, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> suneate_leggings = ITEMS.register("suneate_leggings",
        () -> new ArmorItem(ModArmorMaterials.suneate, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> kusadzuri_boots = ITEMS.register("kusadzuri_boots",
        () -> new ArmorItem(ModArmorMaterials.kusadzuri, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> fartukl_leggings = ITEMS.register("fartukl_leggings",
        () -> new ArmorItem(ModArmorMaterials.fartukl, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> fartuk_leggings = ITEMS.register("fartuk_leggings",
        () -> new ArmorItem(ModArmorMaterials.fartuk, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> orange_sweater_chestplate = ITEMS.register("orange_sweater_chestplate",
        () -> new ArmorItem(ModArmorMaterials.orange_sweater, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dark_chestplate = ITEMS.register("dark_chestplate",
        () -> new ArmorItem(ModArmorMaterials.dark, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dark_leggings = ITEMS.register("dark_leggings",
        () -> new ArmorItem(ModArmorMaterials.dark, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> dark_boots = ITEMS.register("dark_boots",
        () -> new ArmorItem(ModArmorMaterials.dark, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> so_sekiro = ITEMS.register("so_sekiro", 
        () -> new SosekiroArmorItem(ArmorMaterials.IRON, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> armored_chemical_helmet = ITEMS.register("armored_chemical_helmet",
            () -> new ArmoredChemicalItem(ModArmorMaterials.armored_chemical, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> armored_chemical_chestplate = ITEMS.register("armored_chemical_chestplate",
            () -> new ArmoredChemicalItem(ModArmorMaterials.armored_chemical, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> armored_chemical_leggings = ITEMS.register("armored_chemical_leggings",
            () -> new ArmoredChemicalItem(ModArmorMaterials.armored_chemical, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> armored_chemical_boots = ITEMS.register("armored_chemical_boots",
            () -> new ArmoredChemicalItem(ModArmorMaterials.armored_chemical, ArmorItem.Type.BOOTS, new Item.Properties()));

    // --- DIAMOND SETS ---
    public static final RegistryObject<Item> diamond_mage_helmet = ITEMS.register("diamond_mage_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "diamond_mage"));
    public static final RegistryObject<Item> diamond_mage_chestplate = ITEMS.register("diamond_mage_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "diamond_mage"));
    public static final RegistryObject<Item> diamond_mage_leggings = ITEMS.register("diamond_mage_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "diamond_mage"));
    public static final RegistryObject<Item> diamond_mage_boots = ITEMS.register("diamond_mage_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "diamond_mage"));

    public static final RegistryObject<Item> diamond_rogue_helmet = ITEMS.register("diamond_rogue_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "diamond_rogue"));
    public static final RegistryObject<Item> diamond_rogue_chestplate = ITEMS.register("diamond_rogue_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "diamond_rogue"));
    public static final RegistryObject<Item> diamond_rogue_leggings = ITEMS.register("diamond_rogue_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "diamond_rogue"));
    public static final RegistryObject<Item> diamond_rogue_boots = ITEMS.register("diamond_rogue_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "diamond_rogue"));

    public static final RegistryObject<Item> diamond_tank_helmet = ITEMS.register("diamond_tank_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "diamond_tank"));
    public static final RegistryObject<Item> diamond_tank_chestplate = ITEMS.register("diamond_tank_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "diamond_tank"));
    public static final RegistryObject<Item> diamond_tank_leggings = ITEMS.register("diamond_tank_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "diamond_tank"));
    public static final RegistryObject<Item> diamond_tank_boots = ITEMS.register("diamond_tank_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "diamond_tank"));

    public static final RegistryObject<Item> diamond_warrior_helmet = ITEMS.register("diamond_warrior_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "diamond_warrior"));
    public static final RegistryObject<Item> diamond_warrior_chestplate = ITEMS.register("diamond_warrior_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "diamond_warrior"));
    public static final RegistryObject<Item> diamond_warrior_leggings = ITEMS.register("diamond_warrior_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "diamond_warrior"));
    public static final RegistryObject<Item> diamond_warrior_boots = ITEMS.register("diamond_warrior_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "diamond_warrior"));

    // --- DRAGONSTEEL SETS ---
    public static final RegistryObject<Item> dragonsteel_mage_helmet = ITEMS.register("dragonsteel_mage_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "dragonsteel_mage"));
    public static final RegistryObject<Item> dragonsteel_mage_chestplate = ITEMS.register("dragonsteel_mage_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "dragonsteel_mage"));
    public static final RegistryObject<Item> dragonsteel_mage_leggings = ITEMS.register("dragonsteel_mage_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "dragonsteel_mage"));
    public static final RegistryObject<Item> dragonsteel_mage_boots = ITEMS.register("dragonsteel_mage_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "dragonsteel_mage"));

    public static final RegistryObject<Item> dragonsteel_rogue_helmet = ITEMS.register("dragonsteel_rogue_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "dragonsteel_rogue"));
    public static final RegistryObject<Item> dragonsteel_rogue_chestplate = ITEMS.register("dragonsteel_rogue_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "dragonsteel_rogue"));
    public static final RegistryObject<Item> dragonsteel_rogue_leggings = ITEMS.register("dragonsteel_rogue_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "dragonsteel_rogue"));
    public static final RegistryObject<Item> dragonsteel_rogue_boots = ITEMS.register("dragonsteel_rogue_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "dragonsteel_rogue"));

    public static final RegistryObject<Item> dragonsteel_tank_helmet = ITEMS.register("dragonsteel_tank_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "dragonsteel_tank"));
    public static final RegistryObject<Item> dragonsteel_tank_chestplate = ITEMS.register("dragonsteel_tank_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "dragonsteel_tank"));
    public static final RegistryObject<Item> dragonsteel_tank_leggings = ITEMS.register("dragonsteel_tank_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "dragonsteel_tank"));
    public static final RegistryObject<Item> dragonsteel_tank_boots = ITEMS.register("dragonsteel_tank_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "dragonsteel_tank"));

    public static final RegistryObject<Item> dragonsteel_warrior_helmet = ITEMS.register("dragonsteel_warrior_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "dragonsteel_warrior"));
    public static final RegistryObject<Item> dragonsteel_warrior_chestplate = ITEMS.register("dragonsteel_warrior_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "dragonsteel_warrior"));
    public static final RegistryObject<Item> dragonsteel_warrior_leggings = ITEMS.register("dragonsteel_warrior_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "dragonsteel_warrior"));
    public static final RegistryObject<Item> dragonsteel_warrior_boots = ITEMS.register("dragonsteel_warrior_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "dragonsteel_warrior"));

    // --- ETHEREAL SETS ---
    public static final RegistryObject<Item> ethereal_mage_helmet = ITEMS.register("ethereal_mage_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ethereal_mage"));
    public static final RegistryObject<Item> ethereal_mage_chestplate = ITEMS.register("ethereal_mage_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ethereal_mage"));
    public static final RegistryObject<Item> ethereal_mage_leggings = ITEMS.register("ethereal_mage_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ethereal_mage"));
    public static final RegistryObject<Item> ethereal_mage_boots = ITEMS.register("ethereal_mage_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ethereal_mage"));

    public static final RegistryObject<Item> ethereal_rogue_helmet = ITEMS.register("ethereal_rogue_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ethereal_rogue"));
    public static final RegistryObject<Item> ethereal_rogue_chestplate = ITEMS.register("ethereal_rogue_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ethereal_rogue"));
    public static final RegistryObject<Item> ethereal_rogue_leggings = ITEMS.register("ethereal_rogue_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ethereal_rogue"));
    public static final RegistryObject<Item> ethereal_rogue_boots = ITEMS.register("ethereal_rogue_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ethereal_rogue"));

    public static final RegistryObject<Item> ethereal_tank_helmet = ITEMS.register("ethereal_tank_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ethereal_tank"));
    public static final RegistryObject<Item> ethereal_tank_chestplate = ITEMS.register("ethereal_tank_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ethereal_tank"));
    public static final RegistryObject<Item> ethereal_tank_leggings = ITEMS.register("ethereal_tank_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ethereal_tank"));
    public static final RegistryObject<Item> ethereal_tank_boots = ITEMS.register("ethereal_tank_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ethereal_tank"));

    public static final RegistryObject<Item> ethereal_warrior_helmet = ITEMS.register("ethereal_warrior_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ethereal_warrior"));
    public static final RegistryObject<Item> ethereal_warrior_chestplate = ITEMS.register("ethereal_warrior_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ethereal_warrior"));
    public static final RegistryObject<Item> ethereal_warrior_leggings = ITEMS.register("ethereal_warrior_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ethereal_warrior"));
    public static final RegistryObject<Item> ethereal_warrior_boots = ITEMS.register("ethereal_warrior_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ethereal_warrior"));

    // --- GOLDEN SETS ---
    public static final RegistryObject<Item> golden_mage_helmet = ITEMS.register("golden_mage_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "golden_mage"));
    public static final RegistryObject<Item> golden_mage_chestplate = ITEMS.register("golden_mage_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "golden_mage"));
    public static final RegistryObject<Item> golden_mage_leggings = ITEMS.register("golden_mage_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "golden_mage"));
    public static final RegistryObject<Item> golden_mage_boots = ITEMS.register("golden_mage_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "golden_mage"));

    public static final RegistryObject<Item> golden_rogue_helmet = ITEMS.register("golden_rogue_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "golden_rogue"));
    public static final RegistryObject<Item> golden_rogue_chestplate = ITEMS.register("golden_rogue_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "golden_rogue"));
    public static final RegistryObject<Item> golden_rogue_leggings = ITEMS.register("golden_rogue_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "golden_rogue"));
    public static final RegistryObject<Item> golden_rogue_boots = ITEMS.register("golden_rogue_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "golden_rogue"));

    public static final RegistryObject<Item> golden_tank_helmet = ITEMS.register("golden_tank_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "golden_tank"));
    public static final RegistryObject<Item> golden_tank_chestplate = ITEMS.register("golden_tank_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "golden_tank"));
    public static final RegistryObject<Item> golden_tank_leggings = ITEMS.register("golden_tank_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "golden_tank"));
    public static final RegistryObject<Item> golden_tank_boots = ITEMS.register("golden_tank_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "golden_tank"));

    public static final RegistryObject<Item> golden_warrior_helmet = ITEMS.register("golden_warrior_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "golden_warrior"));
    public static final RegistryObject<Item> golden_warrior_chestplate = ITEMS.register("golden_warrior_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "golden_warrior"));
    public static final RegistryObject<Item> golden_warrior_leggings = ITEMS.register("golden_warrior_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "golden_warrior"));
    public static final RegistryObject<Item> golden_warrior_boots = ITEMS.register("golden_warrior_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "golden_warrior"));

    // --- ICE SETS ---
    public static final RegistryObject<Item> ice_mage_helmet = ITEMS.register("ice_mage_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ice_mage"));
    public static final RegistryObject<Item> ice_mage_chestplate = ITEMS.register("ice_mage_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ice_mage"));
    public static final RegistryObject<Item> ice_mage_leggings = ITEMS.register("ice_mage_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ice_mage"));
    public static final RegistryObject<Item> ice_mage_boots = ITEMS.register("ice_mage_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ice_mage"));

    public static final RegistryObject<Item> ice_rogue_helmet = ITEMS.register("ice_rogue_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ice_rogue"));
    public static final RegistryObject<Item> ice_rogue_chestplate = ITEMS.register("ice_rogue_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ice_rogue"));
    public static final RegistryObject<Item> ice_rogue_leggings = ITEMS.register("ice_rogue_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ice_rogue"));
    public static final RegistryObject<Item> ice_rogue_boots = ITEMS.register("ice_rogue_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ice_rogue"));

    public static final RegistryObject<Item> ice_tank_helmet = ITEMS.register("ice_tank_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ice_tank"));
    public static final RegistryObject<Item> ice_tank_chestplate = ITEMS.register("ice_tank_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ice_tank"));
    public static final RegistryObject<Item> ice_tank_leggings = ITEMS.register("ice_tank_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ice_tank"));
    public static final RegistryObject<Item> ice_tank_boots = ITEMS.register("ice_tank_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ice_tank"));

    public static final RegistryObject<Item> ice_warrior_helmet = ITEMS.register("ice_warrior_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "ice_warrior"));
    public static final RegistryObject<Item> ice_warrior_chestplate = ITEMS.register("ice_warrior_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "ice_warrior"));
    public static final RegistryObject<Item> ice_warrior_leggings = ITEMS.register("ice_warrior_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "ice_warrior"));
    public static final RegistryObject<Item> ice_warrior_boots = ITEMS.register("ice_warrior_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "ice_warrior"));

    // --- IRON SETS ---
    public static final RegistryObject<Item> iron_mage_helmet = ITEMS.register("iron_mage_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "iron_mage"));
    public static final RegistryObject<Item> iron_mage_chestplate = ITEMS.register("iron_mage_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "iron_mage"));
    public static final RegistryObject<Item> iron_mage_leggings = ITEMS.register("iron_mage_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "iron_mage"));
    public static final RegistryObject<Item> iron_mage_boots = ITEMS.register("iron_mage_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "iron_mage"));

    public static final RegistryObject<Item> iron_rogue_helmet = ITEMS.register("iron_rogue_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "iron_rogue"));
    public static final RegistryObject<Item> iron_rogue_chestplate = ITEMS.register("iron_rogue_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "iron_rogue"));
    public static final RegistryObject<Item> iron_rogue_leggings = ITEMS.register("iron_rogue_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "iron_rogue"));
    public static final RegistryObject<Item> iron_rogue_boots = ITEMS.register("iron_rogue_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "iron_rogue"));

    public static final RegistryObject<Item> iron_tank_helmet = ITEMS.register("iron_tank_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "iron_tank"));
    public static final RegistryObject<Item> iron_tank_chestplate = ITEMS.register("iron_tank_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "iron_tank"));
    public static final RegistryObject<Item> iron_tank_leggings = ITEMS.register("iron_tank_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "iron_tank"));
    public static final RegistryObject<Item> iron_tank_boots = ITEMS.register("iron_tank_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "iron_tank"));

    public static final RegistryObject<Item> iron_warrior_helmet = ITEMS.register("iron_warrior_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "iron_warrior"));
    public static final RegistryObject<Item> iron_warrior_chestplate = ITEMS.register("iron_warrior_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "iron_warrior"));
    public static final RegistryObject<Item> iron_warrior_leggings = ITEMS.register("iron_warrior_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "iron_warrior"));
    public static final RegistryObject<Item> iron_warrior_boots = ITEMS.register("iron_warrior_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "iron_warrior"));

    // --- NETHERITE SETS ---
    public static final RegistryObject<Item> netherite_mage_helmet = ITEMS.register("netherite_mage_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "netherite_mage"));
    public static final RegistryObject<Item> netherite_mage_chestplate = ITEMS.register("netherite_mage_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "netherite_mage"));
    public static final RegistryObject<Item> netherite_mage_leggings = ITEMS.register("netherite_mage_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "netherite_mage"));
    public static final RegistryObject<Item> netherite_mage_boots = ITEMS.register("netherite_mage_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "netherite_mage"));

    public static final RegistryObject<Item> netherite_rogue_helmet = ITEMS.register("netherite_rogue_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "netherite_rogue"));
    public static final RegistryObject<Item> netherite_rogue_chestplate = ITEMS.register("netherite_rogue_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "netherite_rogue"));
    public static final RegistryObject<Item> netherite_rogue_leggings = ITEMS.register("netherite_rogue_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "netherite_rogue"));
    public static final RegistryObject<Item> netherite_rogue_boots = ITEMS.register("netherite_rogue_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "netherite_rogue"));

    public static final RegistryObject<Item> netherite_tank_helmet = ITEMS.register("netherite_tank_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "netherite_tank"));
    public static final RegistryObject<Item> netherite_tank_chestplate = ITEMS.register("netherite_tank_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "netherite_tank"));
    public static final RegistryObject<Item> netherite_tank_leggings = ITEMS.register("netherite_tank_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "netherite_tank"));
    public static final RegistryObject<Item> netherite_tank_boots = ITEMS.register("netherite_tank_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "netherite_tank"));

    public static final RegistryObject<Item> netherite_warrior_helmet = ITEMS.register("netherite_warrior_helmet",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.HELMET, new Item.Properties(), "netherite_warrior"));
    public static final RegistryObject<Item> netherite_warrior_chestplate = ITEMS.register("netherite_warrior_chestplate",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "netherite_warrior"));
    public static final RegistryObject<Item> netherite_warrior_leggings = ITEMS.register("netherite_warrior_leggings",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.LEGGINGS, new Item.Properties(), "netherite_warrior"));
    public static final RegistryObject<Item> netherite_warrior_boots = ITEMS.register("netherite_warrior_boots",
            () -> new UniversalArmorItem(ModArmorMaterials.magic, ArmorItem.Type.BOOTS, new Item.Properties(), "netherite_warrior"));

        public static final RegistryObject<Item> doom_helmet = ITEMS.register("doom_helmet",
            () -> new DoomItem(ModArmorMaterials.doom, ArmorItem.Type.HELMET, new Item.Properties()));

        public static final RegistryObject<Item> doom_chestplate = ITEMS.register("doom_chestplate",
            () -> new DoomItem(ModArmorMaterials.doom, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

        public static final RegistryObject<Item> doom_leggings = ITEMS.register("doom_leggings",
            () -> new DoomItem(ModArmorMaterials.doom, ArmorItem.Type.LEGGINGS, new Item.Properties()));

        public static final RegistryObject<Item> doom_boots = ITEMS.register("doom_boots",
            () -> new DoomItem(ModArmorMaterials.doom, ArmorItem.Type.BOOTS, new Item.Properties()));

        public static final RegistryObject<Item> epsilon_armor = ITEMS.register("epsilonarmor",
            () -> new CustomGeoArmorItem(ArmorMaterials.IRON, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1), "epsilonarmor"));

        public static final RegistryObject<Item> epsilon_gasmask = ITEMS.register("epsilongasmask",
            () -> new CustomGeoArmorItem(ArmorMaterials.IRON, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "epsilongasmask"));

        public static final RegistryObject<Item> epsilon_balloon = ITEMS.register("epsilonballoon",
            () -> new CustomGeoArmorItem(ArmorMaterials.IRON, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1), "epsilonballoon", true));

    // --- ИМПОРТИРОВАННАЯ БРОНЯ (servermod_armors) ---
        public static final RegistryObject<Item> dwarven_armor_helmet = ITEMS.register("dwarven_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_armor_chestplate = ITEMS.register("dwarven_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_armor_boots = ITEMS.register("dwarven_armor_boots",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_armor, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> blue_knight_armor_chestplate = ITEMS.register("blue_knight_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.blue_knight_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> blackplate_helmet = ITEMS.register("blackplate_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.blackplate, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> blackplate_chestplate = ITEMS.register("blackplate_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.blackplate, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> blackknightgear_helmet = ITEMS.register("blackknightgear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.blackknightgear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> blackknightgear_chestplate = ITEMS.register("blackknightgear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.blackknightgear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> crusader_gear_helmet = ITEMS.register("crusader_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.crusader_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> crusader_gear_chestplate = ITEMS.register("crusader_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.crusader_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> platearmor_helmet = ITEMS.register("platearmor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.platearmor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> platearmor_chestplate = ITEMS.register("platearmor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.platearmor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> platearmor_leggings = ITEMS.register("platearmor_leggings",
        () -> new ImportedArmorItem(ModArmorMaterials.platearmor, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> platearmor_boots = ITEMS.register("platearmor_boots",
        () -> new ImportedArmorItem(ModArmorMaterials.platearmor, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> platearmor_2_helmet = ITEMS.register("platearmor_2_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.platearmor_2, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> platearmor_2_chestplate = ITEMS.register("platearmor_2_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.platearmor_2, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> battered_armor_helmet = ITEMS.register("battered_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.battered_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> battered_armor_chestplate = ITEMS.register("battered_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.battered_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> battered_armor_leggings = ITEMS.register("battered_armor_leggings",
        () -> new ImportedArmorItem(ModArmorMaterials.battered_armor, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> battered_armor_boots = ITEMS.register("battered_armor_boots",
        () -> new ImportedArmorItem(ModArmorMaterials.battered_armor, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> orcish_armor_helmet = ITEMS.register("orcish_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.orcish_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> orcish_armor_chestplate = ITEMS.register("orcish_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.orcish_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> orcish_armor_boots = ITEMS.register("orcish_armor_boots",
        () -> new ImportedArmorItem(ModArmorMaterials.orcish_armor, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> orcish_infantry_armor_helmet = ITEMS.register("orcish_infantry_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.orcish_infantry_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> orcishgear_3_helmet = ITEMS.register("orcishgear_3_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.orcishgear_3, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> orcishgear_3_chestplate = ITEMS.register("orcishgear_3_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.orcishgear_3, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> fox_hide_armor_helmet = ITEMS.register("fox_hide_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.fox_hide_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> fox_hide_armor_chestplate = ITEMS.register("fox_hide_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.fox_hide_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> wolf_hide_armor_helmet = ITEMS.register("wolf_hide_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.wolf_hide_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> wolf_hide_armor_chestplate = ITEMS.register("wolf_hide_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.wolf_hide_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> snow_wolf_hide_armor_helmet = ITEMS.register("snow_wolf_hide_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.snow_wolf_hide_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> snow_wolf_hide_armor_chestplate = ITEMS.register("snow_wolf_hide_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.snow_wolf_hide_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> hound_armor_helmet = ITEMS.register("hound_armor_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.hound_armor, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> hound_armor_chestplate = ITEMS.register("hound_armor_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.hound_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dark_gear_helmet = ITEMS.register("dark_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.dark_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> dark_gear_chestplate = ITEMS.register("dark_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.dark_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> darkhood_helmet = ITEMS.register("darkhood_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.darkhood, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> nightingale_gear_helmet = ITEMS.register("nightingale_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.nightingale_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> nightingale_gear_chestplate = ITEMS.register("nightingale_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.nightingale_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> ranger_gear_chestplate = ITEMS.register("ranger_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.ranger_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> hunter_gear_chestplate = ITEMS.register("hunter_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.hunter_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> traveler_gear_chestplate = ITEMS.register("traveler_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.traveler_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> gambeson_helmet = ITEMS.register("gambeson_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.gambeson, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> gambeson_chestplate = ITEMS.register("gambeson_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.gambeson, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> lannistersoildergear_helmet = ITEMS.register("lannistersoildergear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.lannistersoildergear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> lannistersoildergear_chestplate = ITEMS.register("lannistersoildergear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.lannistersoildergear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> norman_gear_helmet = ITEMS.register("norman_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.norman_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> norman_gear_chestplate = ITEMS.register("norman_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.norman_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> vassal_knight_gear_helmet = ITEMS.register("vassal_knight_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.vassal_knight_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> vassal_knight_gear_chestplate = ITEMS.register("vassal_knight_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.vassal_knight_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> elligant_malumclothes_helmet = ITEMS.register("elligant_malumclothes_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.elligant_malumclothes, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> elligant_malumclothes_chestplate = ITEMS.register("elligant_malumclothes_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.elligant_malumclothes, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> the_grey_wizard_gear_helmet = ITEMS.register("the_grey_wizard_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.the_grey_wizard_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> the_grey_wizard_gear_chestplate = ITEMS.register("the_grey_wizard_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.the_grey_wizard_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> the_grey_wizard_gear_leggings = ITEMS.register("the_grey_wizard_gear_leggings",
        () -> new ImportedArmorItem(ModArmorMaterials.the_grey_wizard_gear, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> old_wiz_gear_helmet = ITEMS.register("old_wiz_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.old_wiz_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> old_wiz_gear_chestplate = ITEMS.register("old_wiz_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.old_wiz_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> old_wiz_gear_leggings = ITEMS.register("old_wiz_gear_leggings",
        () -> new ImportedArmorItem(ModArmorMaterials.old_wiz_gear, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> mystic_gear_helmet = ITEMS.register("mystic_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.mystic_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> mystic_gear_chestplate = ITEMS.register("mystic_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.mystic_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> sorcerer_gear_helmet = ITEMS.register("sorcerer_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.sorcerer_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> sorcerer_gear_chestplate = ITEMS.register("sorcerer_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.sorcerer_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_gear_2_helmet = ITEMS.register("dwarven_gear_2_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_gear_2, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_gear_2_chestplate = ITEMS.register("dwarven_gear_2_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_gear_2, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_gear_2_boots = ITEMS.register("dwarven_gear_2_boots",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_gear_2, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_adventurer_gear_helmet = ITEMS.register("dwarven_adventurer_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_adventurer_gear, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_adventurer_gear_chestplate = ITEMS.register("dwarven_adventurer_gear_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_adventurer_gear, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> dwarven_adventurer_gear_boots = ITEMS.register("dwarven_adventurer_gear_boots",
        () -> new ImportedArmorItem(ModArmorMaterials.dwarven_adventurer_gear, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> greenplate_chestplate = ITEMS.register("greenplate_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.greenplate, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> redplate_chestplate = ITEMS.register("redplate_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.redplate, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> orcish_hood_chestplate = ITEMS.register("orcish_hood_chestplate",
        () -> new ImportedArmorItem(ModArmorMaterials.orcish_hood, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> theif_gear_helmet = ITEMS.register("theif_gear_helmet",
        () -> new ImportedArmorItem(ModArmorMaterials.theif_gear, ArmorItem.Type.HELMET, new Item.Properties()));


    // --- CAKES COSMETICS ITEMS ---
    public static final RegistryObject<Item> cakes_bandolier = ITEMS.register("cakes_bandolier",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1), "bandolier", "models/armor/bandolier", true));
    public static final RegistryObject<Item> cakes_captain_hat = ITEMS.register("cakes_captain_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "captain_hat", "models/armor/captain_hat", true));
    public static final RegistryObject<Item> cakes_cowboy_hat = ITEMS.register("cakes_cowboy_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "cowboy_hat", "models/armor/cowboy_hat", true));
    public static final RegistryObject<Item> cakes_holstered_belt = ITEMS.register("cakes_holstered_belt",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1), "holstered_belt", "models/armor/holstered_belt", true));
    public static final RegistryObject<Item> cakes_horns = ITEMS.register("cakes_horns",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "horns", "models/armor/horns", true));
    public static final RegistryObject<Item> cakes_sombrero = ITEMS.register("cakes_sombrero",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "sombrero", "models/armor/sombrero", true));
    public static final RegistryObject<Item> cakes_top_hat = ITEMS.register("cakes_top_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "top_hat", "models/armor/top_hat", true));
    public static final RegistryObject<Item> cakes_wizards_hat = ITEMS.register("cakes_wizards_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "wizards_hat", "models/armor/wizards_hat", true));
    public static final RegistryObject<Item> cakes_straw_hat = ITEMS.register("cakes_straw_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "straw_hat", "models/armor/straw_hat", true));
    public static final RegistryObject<Item> cakes_arrow_quiver = ITEMS.register("cakes_arrow_quiver",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1), "arrow_quiver", "models/armor/arrow_quiver", true));
    public static final RegistryObject<Item> cakes_dragon_skull = ITEMS.register("cakes_dragon_skull",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "dragon_skull", "models/armor/dragon_skull", true));
    public static final RegistryObject<Item> cakes_pirate_hat = ITEMS.register("cakes_pirate_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "pirate_hat", "models/armor/pirate_hat", true));
    public static final RegistryObject<Item> cakes_skull = ITEMS.register("cakes_skull",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "skull", "models/armor/skull", true));
    public static final RegistryObject<Item> cakes_wings = ITEMS.register("cakes_wings",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1), "wings", "models/armor/wings", true));
    public static final RegistryObject<Item> cakes_cakeman_plushie = ITEMS.register("cakes_cakeman_plushie",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "cakeman_plushie", "models/armor/cakeman_plushie", true));
    public static final RegistryObject<Item> cakes_kasa_hat = ITEMS.register("cakes_kasa_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "kasa_hat", "models/armor/kasa_hat", true));
    public static final RegistryObject<Item> cakes_sheathed_katana = ITEMS.register("cakes_sheathed_katana",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1), "sheathed_katana", "models/armor/sheathed_katana", true));
    public static final RegistryObject<Item> cakes_top_hat_hat = ITEMS.register("cakes_top_hat_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "top_hat_hat", "models/armor/top_hat", true));
    public static final RegistryObject<Item> cakes_hermes_boots = ITEMS.register("cakes_hermes_boots",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1), "hermes_boots", "models/armor/hermes_boots", true));
    public static final RegistryObject<Item> cakes_pumpkin_hat = ITEMS.register("cakes_pumpkin_hat",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "pumpkin_hat", "models/armor/pumpkin_hat", true));
    public static final RegistryObject<Item> cakes_pickelhaube = ITEMS.register("cakes_pickelhaube",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "pickelhaube", "models/armor/pickelhaube", true));
    public static final RegistryObject<Item> cakes_crown = ITEMS.register("cakes_crown",
        () -> new CustomGeoArmorItem(ModArmorMaterials.cakeMat, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1), "crown", "models/armor/crown", true));

    public static final RegistryObject<Item> dote_armour_helmet = ITEMS.register("dote_armour_helmet", () -> new ImportedArmorItem(ModArmorMaterials.dote_armour, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> dote_armour_chestplate = ITEMS.register("dote_armour_chestplate", () -> new ImportedArmorItem(ModArmorMaterials.dote_armour, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> dote_armour_leggings = ITEMS.register("dote_armour_leggings", () -> new ImportedArmorItem(ModArmorMaterials.dote_armour, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> dote_armour_boots = ITEMS.register("dote_armour_boots", () -> new ImportedArmorItem(ModArmorMaterials.dote_armour, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> conqueror_of_hearts_helmet = ITEMS.register("conqueror_of_hearts_helmet", () -> new ImportedArmorItem(ModArmorMaterials.conqueror_of_hearts, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> conqueror_of_hearts_chestplate = ITEMS.register("conqueror_of_hearts_chestplate", () -> new ImportedArmorItem(ModArmorMaterials.conqueror_of_hearts, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> conqueror_of_hearts_leggings = ITEMS.register("conqueror_of_hearts_leggings", () -> new ImportedArmorItem(ModArmorMaterials.conqueror_of_hearts, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> conqueror_of_hearts_boots = ITEMS.register("conqueror_of_hearts_boots", () -> new ImportedArmorItem(ModArmorMaterials.conqueror_of_hearts, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> colossus_helmet = ITEMS.register("colossus_helmet", () -> new ImportedArmorItem(ModArmorMaterials.colossus, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> colossus_chestplate = ITEMS.register("colossus_chestplate", () -> new ImportedArmorItem(ModArmorMaterials.colossus, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> colossus_leggings = ITEMS.register("colossus_leggings", () -> new ImportedArmorItem(ModArmorMaterials.colossus, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> colossus_boots = ITEMS.register("colossus_boots", () -> new ImportedArmorItem(ModArmorMaterials.colossus, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> ancient_overlord_helmet = ITEMS.register("ancient_overlord_helmet", () -> new ImportedArmorItem(ModArmorMaterials.ancient_overlord, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ancient_overlord_chestplate = ITEMS.register("ancient_overlord_chestplate", () -> new ImportedArmorItem(ModArmorMaterials.ancient_overlord, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> ancient_overlord_leggings = ITEMS.register("ancient_overlord_leggings", () -> new ImportedArmorItem(ModArmorMaterials.ancient_overlord, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> ancient_overlord_boots = ITEMS.register("ancient_overlord_boots", () -> new ImportedArmorItem(ModArmorMaterials.ancient_overlord, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> harbinger_of_the_plague_helmet = ITEMS.register("harbinger_of_the_plague_helmet", () -> new ImportedArmorItem(ModArmorMaterials.harbinger_of_the_plague, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> harbinger_of_the_plague_chestplate = ITEMS.register("harbinger_of_the_plague_chestplate", () -> new ImportedArmorItem(ModArmorMaterials.harbinger_of_the_plague, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> harbinger_of_the_plague_leggings = ITEMS.register("harbinger_of_the_plague_leggings", () -> new ImportedArmorItem(ModArmorMaterials.harbinger_of_the_plague, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> harbinger_of_the_plague_boots = ITEMS.register("harbinger_of_the_plague_boots", () -> new ImportedArmorItem(ModArmorMaterials.harbinger_of_the_plague, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> stranger_helmet = ITEMS.register("stranger_helmet", () -> new ImportedArmorItem(ModArmorMaterials.stranger, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> stranger_chestplate = ITEMS.register("stranger_chestplate", () -> new ImportedArmorItem(ModArmorMaterials.stranger, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> stranger_leggings = ITEMS.register("stranger_leggings", () -> new ImportedArmorItem(ModArmorMaterials.stranger, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> stranger_boots = ITEMS.register("stranger_boots", () -> new ImportedArmorItem(ModArmorMaterials.stranger, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> twilight_marksman_helmet = ITEMS.register("twilight_marksman_helmet", () -> new ImportedArmorItem(ModArmorMaterials.twilight_marksman, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> twilight_marksman_chestplate = ITEMS.register("twilight_marksman_chestplate", () -> new ImportedArmorItem(ModArmorMaterials.twilight_marksman, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> twilight_marksman_leggings = ITEMS.register("twilight_marksman_leggings", () -> new ImportedArmorItem(ModArmorMaterials.twilight_marksman, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> twilight_marksman_boots = ITEMS.register("twilight_marksman_boots", () -> new ImportedArmorItem(ModArmorMaterials.twilight_marksman, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> conquerer_helmet = ITEMS.register("conquerer_helmet",
            () -> new ConquererHelmetItem(ModArmorMaterials.conquerer, ArmorItem.Type.HELMET, new Item.Properties().fireResistant()));

    public static final RegistryObject<Item> crimson_helmet = ITEMS.register("crimson_helmet",
            () -> new ArmorItem(ModArmorMaterials.crimson, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> crimson_chestplate = ITEMS.register("crimson_chestplate",
            () -> new ArmorItem(ModArmorMaterials.crimson, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> crimson_leggings = ITEMS.register("crimson_leggings",
            () -> new ArmorItem(ModArmorMaterials.crimson, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> crimson_boots = ITEMS.register("crimson_boots",
            () -> new ArmorItem(ModArmorMaterials.crimson, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> smitten_armor_helmet = ITEMS.register("smitten_armor_helmet",
            () -> new SmittenArmorItem(ModArmorMaterials.smitten_armor, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> smitten_armor_chestplate = ITEMS.register("smitten_armor_chestplate",
            () -> new SmittenArmorItem(ModArmorMaterials.smitten_armor, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> smitten_armor_leggings = ITEMS.register("smitten_armor_leggings",
            () -> new SmittenArmorItem(ModArmorMaterials.smitten_armor, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> smitten_armor_boots = ITEMS.register("smitten_armor_boots",
            () -> new SmittenArmorItem(ModArmorMaterials.smitten_armor, ArmorItem.Type.BOOTS, new Item.Properties()));

    // === CLOTHING SETS ===
    public static final RegistryObject<Item> armorer_goggles = ITEMS.register("armorer_goggles",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "armorer"));
    public static final RegistryObject<Item> armorer_apron = ITEMS.register("armorer_apron",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "armorer"));
    public static final RegistryObject<Item> butcher_headband = ITEMS.register("butcher_headband",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "butcher"));
    public static final RegistryObject<Item> butcher_apron = ITEMS.register("butcher_apron",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "butcher"));
    public static final RegistryObject<Item> cartographer_monocle = ITEMS.register("cartographer_monocle",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "cartographer"));
    public static final RegistryObject<Item> cartographer_harness = ITEMS.register("cartographer_harness",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "cartographer"));
    public static final RegistryObject<Item> cleric_collar = ITEMS.register("cleric_collar",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "cleric"));
    public static final RegistryObject<Item> cleric_robe = ITEMS.register("cleric_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "cleric"));
    public static final RegistryObject<Item> farmer_hat = ITEMS.register("farmer_hat",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "farmer"));
    public static final RegistryObject<Item> farmer_belt = ITEMS.register("farmer_belt",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "farmer"));
    public static final RegistryObject<Item> fisherman_hat = ITEMS.register("fisherman_hat",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "fisherman"));
    public static final RegistryObject<Item> fisherman_vest = ITEMS.register("fisherman_vest",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "fisherman"));
    public static final RegistryObject<Item> fisherman_leggings = ITEMS.register("fisherman_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "fisherman"));
    public static final RegistryObject<Item> fletcher_hat = ITEMS.register("fletcher_hat",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "fletcher"));
    public static final RegistryObject<Item> fletcher_belt = ITEMS.register("fletcher_belt",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "fletcher"));
    public static final RegistryObject<Item> leatherworker_apron = ITEMS.register("leatherworker_apron",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "leatherworker"));
    public static final RegistryObject<Item> librarian_headwear = ITEMS.register("librarian_headwear",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "librarian"));
    public static final RegistryObject<Item> librarian_toga = ITEMS.register("librarian_toga",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "librarian"));
    public static final RegistryObject<Item> mason_apron = ITEMS.register("mason_apron",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "mason"));
    public static final RegistryObject<Item> nitwit_robe = ITEMS.register("nitwit_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "nitwit"));
    public static final RegistryObject<Item> nitwit_leggings = ITEMS.register("nitwit_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "nitwit"));
    public static final RegistryObject<Item> shepherd_hat = ITEMS.register("shepherd_hat",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "shepherd"));
    public static final RegistryObject<Item> shepherd_vest = ITEMS.register("shepherd_vest",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "shepherd"));
    public static final RegistryObject<Item> toolsmith_apron = ITEMS.register("toolsmith_apron",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "toolsmith"));
    public static final RegistryObject<Item> weaponsmith_eyepatch = ITEMS.register("weaponsmith_eyepatch",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "weaponsmith"));
    public static final RegistryObject<Item> weaponsmith_apron = ITEMS.register("weaponsmith_apron",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "weaponsmith"));
    public static final RegistryObject<Item> villager_head = ITEMS.register("villager_head",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(),
                    "minecraft:textures/entity/villager/villager.png", VillagerClothingItem.ModelType.MASK_64));
    public static final RegistryObject<Item> legacy_farmer_robe = ITEMS.register("legacy_farmer_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "legacy_farmer"));
    public static final RegistryObject<Item> legacy_farmer_leggings = ITEMS.register("legacy_farmer_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "legacy_farmer"));
    public static final RegistryObject<Item> legacy_librarian_robe = ITEMS.register("legacy_librarian_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "legacy_librarian"));
    public static final RegistryObject<Item> legacy_librarian_leggings = ITEMS.register("legacy_librarian_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "legacy_librarian"));
    public static final RegistryObject<Item> legacy_nitwit_robe = ITEMS.register("legacy_nitwit_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "legacy_nitwit"));
    public static final RegistryObject<Item> legacy_nitwit_leggings = ITEMS.register("legacy_nitwit_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "legacy_nitwit"));
    public static final RegistryObject<Item> legacy_priest_robe = ITEMS.register("legacy_priest_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "legacy_priest"));
    public static final RegistryObject<Item> legacy_priest_leggings = ITEMS.register("legacy_priest_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "legacy_priest"));
    public static final RegistryObject<Item> wandering_trader_hood = ITEMS.register("wandering_trader_hood",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(), "wandering_trader"));
    public static final RegistryObject<Item> wandering_trader_robe = ITEMS.register("wandering_trader_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "wandering_trader"));
    public static final RegistryObject<Item> wandering_trader_leggings = ITEMS.register("wandering_trader_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "wandering_trader"));
    public static final RegistryObject<Item> iron_golem_head = ITEMS.register("iron_golem_head",
            () -> new VillagerClothingItem(ModArmorMaterials.iron_golem_clothing, ArmorItem.Type.HELMET, new Item.Properties(),
                    "minecraft:textures/entity/iron_golem/iron_golem.png", VillagerClothingItem.ModelType.MASK_128));
    public static final RegistryObject<Item> iron_golem_chestplate = ITEMS.register("iron_golem_chestplate",
            () -> new VillagerClothingItem(ModArmorMaterials.iron_golem_clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "iron_golem"));
    public static final RegistryObject<Item> iron_golem_leggings = ITEMS.register("iron_golem_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.iron_golem_clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "iron_golem"));
    public static final RegistryObject<Item> illager_head = ITEMS.register("illager_head",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(),
                    "minecraft:textures/entity/illager/pillager.png", VillagerClothingItem.ModelType.MASK_64));
    public static final RegistryObject<Item> evoker_robe = ITEMS.register("evoker_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "evoker"));
    public static final RegistryObject<Item> evoker_leggings = ITEMS.register("evoker_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "evoker"));
    public static final RegistryObject<Item> pillager_jacket = ITEMS.register("pillager_jacket",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "pillager"));
    public static final RegistryObject<Item> pillager_leggings = ITEMS.register("pillager_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "pillager"));
    public static final RegistryObject<Item> vindicator_jacket = ITEMS.register("vindicator_jacket",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "vindicator"));
    public static final RegistryObject<Item> vindicator_leggings = ITEMS.register("vindicator_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "vindicator"));
    public static final RegistryObject<Item> witch_hat = ITEMS.register("witch_hat",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(),
                    ServermodAddon.MOD_ID + ":textures/entities/clothing/witch_hat.png", VillagerClothingItem.ModelType.WITCH_HAT));
    public static final RegistryObject<Item> witch_robe = ITEMS.register("witch_robe",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "witch"));
    public static final RegistryObject<Item> witch_leggings = ITEMS.register("witch_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "witch"));
    public static final RegistryObject<Item> santa_hat = ITEMS.register("santa_hat",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.HELMET, new Item.Properties(),
                    ServermodAddon.MOD_ID + ":textures/entities/clothing/santa_hat.png", VillagerClothingItem.ModelType.SANTA_HAT));
    public static final RegistryObject<Item> santa_coat = ITEMS.register("santa_coat",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.CHESTPLATE, new Item.Properties(), "santa"));
    public static final RegistryObject<Item> santa_leggings = ITEMS.register("santa_leggings",
            () -> new VillagerClothingItem(ModArmorMaterials.clothing, ArmorItem.Type.LEGGINGS, new Item.Properties(), "santa"));

    // === MEDIEVAL PLATE & CHAINMAIL SETS ===
    public static final RegistryObject<Item> banicent_helmet = ITEMS.register("banicent_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.banicent, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> clothes_leggings = ITEMS.register("clothes_leggings",
            () -> new ImportedArmorItem(ModArmorMaterials.clothes, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> clothes_boots = ITEMS.register("clothes_boots",
            () -> new ImportedArmorItem(ModArmorMaterials.clothes, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> cupol_helmet = ITEMS.register("cupol_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.cupol, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> gothc_helmet = ITEMS.register("gothc_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.gothc, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> gothc_chestplate = ITEMS.register("gothc_chestplate",
            () -> new ImportedArmorItem(ModArmorMaterials.gothc, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> gothc_leggings = ITEMS.register("gothc_leggings",
            () -> new ImportedArmorItem(ModArmorMaterials.gothc, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> gothc_boots = ITEMS.register("gothc_boots",
            () -> new ImportedArmorItem(ModArmorMaterials.gothc, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> koif_helmet = ITEMS.register("koif_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.koif, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> milan_helmet = ITEMS.register("milan_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.milan, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> milan_chestplate = ITEMS.register("milan_chestplate",
            () -> new ImportedArmorItem(ModArmorMaterials.milan, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> milan_leggings = ITEMS.register("milan_leggings",
            () -> new ImportedArmorItem(ModArmorMaterials.milan, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> milan_boots = ITEMS.register("milan_boots",
            () -> new ImportedArmorItem(ModArmorMaterials.milan, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> russ_helmet = ITEMS.register("russ_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.russ, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> russ_chestplate = ITEMS.register("russ_chestplate",
            () -> new ImportedArmorItem(ModArmorMaterials.russ, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> russ_leggings = ITEMS.register("russ_leggings",
            () -> new ImportedArmorItem(ModArmorMaterials.russ, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> shishac_helmet = ITEMS.register("shishac_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.shishac, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> steganka_helmet = ITEMS.register("steganka_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.steganka, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> steganka_chestplate = ITEMS.register("steganka_chestplate",
            () -> new ImportedArmorItem(ModArmorMaterials.steganka, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> steganka_leggings = ITEMS.register("steganka_leggings",
            () -> new ImportedArmorItem(ModArmorMaterials.steganka, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> tevton_helmet = ITEMS.register("tevton_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.tevton, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> tevton_chestplate = ITEMS.register("tevton_chestplate",
            () -> new ImportedArmorItem(ModArmorMaterials.tevton, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> tevton_leggings = ITEMS.register("tevton_leggings",
            () -> new ImportedArmorItem(ModArmorMaterials.tevton, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> tevton_boots = ITEMS.register("tevton_boots",
            () -> new ImportedArmorItem(ModArmorMaterials.tevton, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> ushcuinik_helmet = ITEMS.register("ushcuinik_helmet",
            () -> new ImportedArmorItem(ModArmorMaterials.ushcuinik, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ushcuinik_chestplate = ITEMS.register("ushcuinik_chestplate",
            () -> new ImportedArmorItem(ModArmorMaterials.ushcuinik, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    // === SAMURAI & NINJA ARMOR ===
    private static final List<RegistryObject<Item>> SAMURAI_ARMOR = new ArrayList<>();

    private static RegistryObject<Item> regSamurai(String id, ModArmorMaterials mat, ArmorItem.Type type, String geo, String tex, boolean fireResistant) {
        RegistryObject<Item> item = ITEMS.register(id, () -> new SamuraiGeoArmorItem(
                mat, type, fireResistant ? new Item.Properties().fireResistant() : new Item.Properties(), geo, tex));
        SAMURAI_ARMOR.add(item);
        return item;
    }

    public static final RegistryObject<Item> iron_samurai_helmet = regSamurai("iron_samurai_helmet", ModArmorMaterials.samurai_iron, ArmorItem.Type.HELMET, "samurai_armor_new", "iron_samurai_armor_textures", false);
    public static final RegistryObject<Item> iron_samurai_chestplate = regSamurai("iron_samurai_chestplate", ModArmorMaterials.samurai_iron, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "iron_samurai_armor_textures", false);
    public static final RegistryObject<Item> iron_samurai_leggings = regSamurai("iron_samurai_leggings", ModArmorMaterials.samurai_iron, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "iron_samurai_armor_textures", false);
    public static final RegistryObject<Item> iron_samurai_boots = regSamurai("iron_samurai_boots", ModArmorMaterials.samurai_iron, ArmorItem.Type.BOOTS, "samurai_armor_new", "iron_samurai_armor_textures", false);
    public static final RegistryObject<Item> iron_samurai_helmet_light = regSamurai("iron_samurai_helmet_light", ModArmorMaterials.samurai_iron, ArmorItem.Type.HELMET, "samurai_armor_light", "iron_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> iron_samurai_chestplate_light = regSamurai("iron_samurai_chestplate_light", ModArmorMaterials.samurai_iron, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "iron_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> iron_samurai_leggings_light = regSamurai("iron_samurai_leggings_light", ModArmorMaterials.samurai_iron, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "iron_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> iron_samurai_boots_light = regSamurai("iron_samurai_boots_light", ModArmorMaterials.samurai_iron, ArmorItem.Type.BOOTS, "samurai_armor_light", "iron_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> iron_samurai_helmet_master = regSamurai("iron_samurai_helmet_master", ModArmorMaterials.samurai_iron_master, ArmorItem.Type.HELMET, "samurai_armor_master", "iron_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> iron_samurai_chestplate_master = regSamurai("iron_samurai_chestplate_master", ModArmorMaterials.samurai_iron_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "iron_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> iron_samurai_leggings_master = regSamurai("iron_samurai_leggings_master", ModArmorMaterials.samurai_iron_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "iron_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> iron_samurai_boots_master = regSamurai("iron_samurai_boots_master", ModArmorMaterials.samurai_iron_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "iron_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> white_samurai_helmet = regSamurai("white_samurai_helmet", ModArmorMaterials.samurai_silver, ArmorItem.Type.HELMET, "samurai_armor_new", "white_samurai_armor_textures", false);
    public static final RegistryObject<Item> white_samurai_chestplate = regSamurai("white_samurai_chestplate", ModArmorMaterials.samurai_silver, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "white_samurai_armor_textures", false);
    public static final RegistryObject<Item> white_samurai_leggings = regSamurai("white_samurai_leggings", ModArmorMaterials.samurai_silver, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "white_samurai_armor_textures", false);
    public static final RegistryObject<Item> white_samurai_boots = regSamurai("white_samurai_boots", ModArmorMaterials.samurai_silver, ArmorItem.Type.BOOTS, "samurai_armor_new", "white_samurai_armor_textures", false);
    public static final RegistryObject<Item> white_samurai_helmet_light = regSamurai("white_samurai_helmet_light", ModArmorMaterials.samurai_silver, ArmorItem.Type.HELMET, "samurai_armor_light", "white_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> white_samurai_chestplate_light = regSamurai("white_samurai_chestplate_light", ModArmorMaterials.samurai_silver, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "white_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> white_samurai_leggings_light = regSamurai("white_samurai_leggings_light", ModArmorMaterials.samurai_silver, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "white_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> white_samurai_boots_light = regSamurai("white_samurai_boots_light", ModArmorMaterials.samurai_silver, ArmorItem.Type.BOOTS, "samurai_armor_light", "white_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> white_samurai_helmet_master = regSamurai("white_samurai_helmet_master", ModArmorMaterials.samurai_silver_master, ArmorItem.Type.HELMET, "samurai_armor_master", "white_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> white_samurai_chestplate_master = regSamurai("white_samurai_chestplate_master", ModArmorMaterials.samurai_silver_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "white_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> white_samurai_leggings_master = regSamurai("white_samurai_leggings_master", ModArmorMaterials.samurai_silver_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "white_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> white_samurai_boots_master = regSamurai("white_samurai_boots_master", ModArmorMaterials.samurai_silver_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "white_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gold_samurai_helmet = regSamurai("gold_samurai_helmet", ModArmorMaterials.samurai_gold, ArmorItem.Type.HELMET, "samurai_armor_new", "gold_samurai_armor_textures", false);
    public static final RegistryObject<Item> gold_samurai_chestplate = regSamurai("gold_samurai_chestplate", ModArmorMaterials.samurai_gold, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "gold_samurai_armor_textures", false);
    public static final RegistryObject<Item> gold_samurai_leggings = regSamurai("gold_samurai_leggings", ModArmorMaterials.samurai_gold, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "gold_samurai_armor_textures", false);
    public static final RegistryObject<Item> gold_samurai_boots = regSamurai("gold_samurai_boots", ModArmorMaterials.samurai_gold, ArmorItem.Type.BOOTS, "samurai_armor_new", "gold_samurai_armor_textures", false);
    public static final RegistryObject<Item> gold_samurai_helmet_light = regSamurai("gold_samurai_helmet_light", ModArmorMaterials.samurai_gold, ArmorItem.Type.HELMET, "samurai_armor_light", "gold_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gold_samurai_chestplate_light = regSamurai("gold_samurai_chestplate_light", ModArmorMaterials.samurai_gold, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "gold_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gold_samurai_leggings_light = regSamurai("gold_samurai_leggings_light", ModArmorMaterials.samurai_gold, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "gold_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gold_samurai_boots_light = regSamurai("gold_samurai_boots_light", ModArmorMaterials.samurai_gold, ArmorItem.Type.BOOTS, "samurai_armor_light", "gold_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gold_samurai_helmet_master = regSamurai("gold_samurai_helmet_master", ModArmorMaterials.samurai_gold_master, ArmorItem.Type.HELMET, "samurai_armor_master", "gold_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gold_samurai_chestplate_master = regSamurai("gold_samurai_chestplate_master", ModArmorMaterials.samurai_gold_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "gold_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gold_samurai_leggings_master = regSamurai("gold_samurai_leggings_master", ModArmorMaterials.samurai_gold_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "gold_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gold_samurai_boots_master = regSamurai("gold_samurai_boots_master", ModArmorMaterials.samurai_gold_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "gold_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> diamond_samurai_helmet = regSamurai("diamond_samurai_helmet", ModArmorMaterials.samurai_diamond, ArmorItem.Type.HELMET, "samurai_armor_new", "diamond_samurai_armor_textures", false);
    public static final RegistryObject<Item> diamond_samurai_chestplate = regSamurai("diamond_samurai_chestplate", ModArmorMaterials.samurai_diamond, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "diamond_samurai_armor_textures", false);
    public static final RegistryObject<Item> diamond_samurai_leggings = regSamurai("diamond_samurai_leggings", ModArmorMaterials.samurai_diamond, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "diamond_samurai_armor_textures", false);
    public static final RegistryObject<Item> diamond_samurai_boots = regSamurai("diamond_samurai_boots", ModArmorMaterials.samurai_diamond, ArmorItem.Type.BOOTS, "samurai_armor_new", "diamond_samurai_armor_textures", false);
    public static final RegistryObject<Item> diamond_samurai_helmet_light = regSamurai("diamond_samurai_helmet_light", ModArmorMaterials.samurai_diamond, ArmorItem.Type.HELMET, "samurai_armor_light", "diamond_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> diamond_samurai_chestplate_light = regSamurai("diamond_samurai_chestplate_light", ModArmorMaterials.samurai_diamond, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "diamond_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> diamond_samurai_leggings_light = regSamurai("diamond_samurai_leggings_light", ModArmorMaterials.samurai_diamond, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "diamond_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> diamond_samurai_boots_light = regSamurai("diamond_samurai_boots_light", ModArmorMaterials.samurai_diamond, ArmorItem.Type.BOOTS, "samurai_armor_light", "diamond_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> diamond_samurai_helmet_master = regSamurai("diamond_samurai_helmet_master", ModArmorMaterials.samurai_diamond_master, ArmorItem.Type.HELMET, "samurai_armor_master", "diamond_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> diamond_samurai_chestplate_master = regSamurai("diamond_samurai_chestplate_master", ModArmorMaterials.samurai_diamond_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "diamond_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> diamond_samurai_leggings_master = regSamurai("diamond_samurai_leggings_master", ModArmorMaterials.samurai_diamond_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "diamond_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> diamond_samurai_boots_master = regSamurai("diamond_samurai_boots_master", ModArmorMaterials.samurai_diamond_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "diamond_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> netherite_samurai_helmet = regSamurai("netherite_samurai_helmet", ModArmorMaterials.samurai_netherite, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "netherite_samurai_armor_textures", true);
    public static final RegistryObject<Item> netherite_samurai_chestplate = regSamurai("netherite_samurai_chestplate", ModArmorMaterials.samurai_netherite, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "netherite_samurai_armor_textures", true);
    public static final RegistryObject<Item> netherite_samurai_leggings = regSamurai("netherite_samurai_leggings", ModArmorMaterials.samurai_netherite, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "netherite_samurai_armor_textures", true);
    public static final RegistryObject<Item> netherite_samurai_boots = regSamurai("netherite_samurai_boots", ModArmorMaterials.samurai_netherite, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "netherite_samurai_armor_textures", true);
    public static final RegistryObject<Item> netherite_samurai_helmet_light = regSamurai("netherite_samurai_helmet_light", ModArmorMaterials.samurai_netherite, ArmorItem.Type.HELMET, "samurai_armor_light", "netherite_samurai_armor_light_textures", true);
    public static final RegistryObject<Item> netherite_samurai_chestplate_light = regSamurai("netherite_samurai_chestplate_light", ModArmorMaterials.samurai_netherite, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "netherite_samurai_armor_light_textures", true);
    public static final RegistryObject<Item> netherite_samurai_leggings_light = regSamurai("netherite_samurai_leggings_light", ModArmorMaterials.samurai_netherite, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "netherite_samurai_armor_light_textures", true);
    public static final RegistryObject<Item> netherite_samurai_boots_light = regSamurai("netherite_samurai_boots_light", ModArmorMaterials.samurai_netherite, ArmorItem.Type.BOOTS, "samurai_armor_light", "netherite_samurai_armor_light_textures", true);
    public static final RegistryObject<Item> netherite_samurai_helmet_master = regSamurai("netherite_samurai_helmet_master", ModArmorMaterials.samurai_netherite_master, ArmorItem.Type.HELMET, "samurai_armor_master", "netherite_samurai_armor_master_textures", true);
    public static final RegistryObject<Item> netherite_samurai_chestplate_master = regSamurai("netherite_samurai_chestplate_master", ModArmorMaterials.samurai_netherite_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "netherite_samurai_armor_master_textures", true);
    public static final RegistryObject<Item> netherite_samurai_leggings_master = regSamurai("netherite_samurai_leggings_master", ModArmorMaterials.samurai_netherite_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "netherite_samurai_armor_master_textures", true);
    public static final RegistryObject<Item> netherite_samurai_boots_master = regSamurai("netherite_samurai_boots_master", ModArmorMaterials.samurai_netherite_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "netherite_samurai_armor_master_textures", true);
    public static final RegistryObject<Item> red_samurai_helmet = regSamurai("red_samurai_helmet", ModArmorMaterials.samurai_ruby, ArmorItem.Type.HELMET, "samurai_armor_new", "red_samurai_armor_textures", false);
    public static final RegistryObject<Item> red_samurai_chestplate = regSamurai("red_samurai_chestplate", ModArmorMaterials.samurai_ruby, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "red_samurai_armor_textures", false);
    public static final RegistryObject<Item> red_samurai_leggings = regSamurai("red_samurai_leggings", ModArmorMaterials.samurai_ruby, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "red_samurai_armor_textures", false);
    public static final RegistryObject<Item> red_samurai_boots = regSamurai("red_samurai_boots", ModArmorMaterials.samurai_ruby, ArmorItem.Type.BOOTS, "samurai_armor_new", "red_samurai_armor_textures", false);
    public static final RegistryObject<Item> red_samurai_helmet_light = regSamurai("red_samurai_helmet_light", ModArmorMaterials.samurai_ruby, ArmorItem.Type.HELMET, "samurai_armor_light", "red_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> red_samurai_chestplate_light = regSamurai("red_samurai_chestplate_light", ModArmorMaterials.samurai_ruby, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "red_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> red_samurai_leggings_light = regSamurai("red_samurai_leggings_light", ModArmorMaterials.samurai_ruby, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "red_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> red_samurai_boots_light = regSamurai("red_samurai_boots_light", ModArmorMaterials.samurai_ruby, ArmorItem.Type.BOOTS, "samurai_armor_light", "red_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> red_samurai_helmet_master = regSamurai("red_samurai_helmet_master", ModArmorMaterials.samurai_ruby_master, ArmorItem.Type.HELMET, "samurai_armor_master", "red_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> red_samurai_chestplate_master = regSamurai("red_samurai_chestplate_master", ModArmorMaterials.samurai_ruby_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "red_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> red_samurai_leggings_master = regSamurai("red_samurai_leggings_master", ModArmorMaterials.samurai_ruby_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "red_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> red_samurai_boots_master = regSamurai("red_samurai_boots_master", ModArmorMaterials.samurai_ruby_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "red_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> blue_samurai_helmet = regSamurai("blue_samurai_helmet", ModArmorMaterials.samurai_aqua, ArmorItem.Type.HELMET, "samurai_armor_new", "blue_samurai_armor_textures", false);
    public static final RegistryObject<Item> blue_samurai_chestplate = regSamurai("blue_samurai_chestplate", ModArmorMaterials.samurai_aqua, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "blue_samurai_armor_textures", false);
    public static final RegistryObject<Item> blue_samurai_leggings = regSamurai("blue_samurai_leggings", ModArmorMaterials.samurai_aqua, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "blue_samurai_armor_textures", false);
    public static final RegistryObject<Item> blue_samurai_boots = regSamurai("blue_samurai_boots", ModArmorMaterials.samurai_aqua, ArmorItem.Type.BOOTS, "samurai_armor_new", "blue_samurai_armor_textures", false);
    public static final RegistryObject<Item> blue_samurai_helmet_light = regSamurai("blue_samurai_helmet_light", ModArmorMaterials.samurai_aqua, ArmorItem.Type.HELMET, "samurai_armor_light", "blue_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> blue_samurai_chestplate_light = regSamurai("blue_samurai_chestplate_light", ModArmorMaterials.samurai_aqua, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "blue_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> blue_samurai_leggings_light = regSamurai("blue_samurai_leggings_light", ModArmorMaterials.samurai_aqua, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "blue_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> blue_samurai_boots_light = regSamurai("blue_samurai_boots_light", ModArmorMaterials.samurai_aqua, ArmorItem.Type.BOOTS, "samurai_armor_light", "blue_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> blue_samurai_helmet_master = regSamurai("blue_samurai_helmet_master", ModArmorMaterials.samurai_aqua_master, ArmorItem.Type.HELMET, "samurai_armor_master", "blue_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> blue_samurai_chestplate_master = regSamurai("blue_samurai_chestplate_master", ModArmorMaterials.samurai_aqua_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "blue_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> blue_samurai_leggings_master = regSamurai("blue_samurai_leggings_master", ModArmorMaterials.samurai_aqua_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "blue_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> blue_samurai_boots_master = regSamurai("blue_samurai_boots_master", ModArmorMaterials.samurai_aqua_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "blue_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> green_samurai_helmet = regSamurai("green_samurai_helmet", ModArmorMaterials.samurai_jade, ArmorItem.Type.HELMET, "samurai_armor_new", "green_samurai_armor_textures", false);
    public static final RegistryObject<Item> green_samurai_chestplate = regSamurai("green_samurai_chestplate", ModArmorMaterials.samurai_jade, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "green_samurai_armor_textures", false);
    public static final RegistryObject<Item> green_samurai_leggings = regSamurai("green_samurai_leggings", ModArmorMaterials.samurai_jade, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "green_samurai_armor_textures", false);
    public static final RegistryObject<Item> green_samurai_boots = regSamurai("green_samurai_boots", ModArmorMaterials.samurai_jade, ArmorItem.Type.BOOTS, "samurai_armor_new", "green_samurai_armor_textures", false);
    public static final RegistryObject<Item> green_samurai_helmet_light = regSamurai("green_samurai_helmet_light", ModArmorMaterials.samurai_jade, ArmorItem.Type.HELMET, "samurai_armor_light", "green_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> green_samurai_chestplate_light = regSamurai("green_samurai_chestplate_light", ModArmorMaterials.samurai_jade, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "green_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> green_samurai_leggings_light = regSamurai("green_samurai_leggings_light", ModArmorMaterials.samurai_jade, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "green_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> green_samurai_boots_light = regSamurai("green_samurai_boots_light", ModArmorMaterials.samurai_jade, ArmorItem.Type.BOOTS, "samurai_armor_light", "green_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> green_samurai_helmet_master = regSamurai("green_samurai_helmet_master", ModArmorMaterials.samurai_jade_master, ArmorItem.Type.HELMET, "samurai_armor_master", "green_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> green_samurai_chestplate_master = regSamurai("green_samurai_chestplate_master", ModArmorMaterials.samurai_jade_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "green_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> green_samurai_leggings_master = regSamurai("green_samurai_leggings_master", ModArmorMaterials.samurai_jade_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "green_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> green_samurai_boots_master = regSamurai("green_samurai_boots_master", ModArmorMaterials.samurai_jade_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "green_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gray_samurai_helmet = regSamurai("gray_samurai_helmet", ModArmorMaterials.samurai_onyx, ArmorItem.Type.HELMET, "samurai_armor_new", "gray_samurai_armor_textures", false);
    public static final RegistryObject<Item> gray_samurai_chestplate = regSamurai("gray_samurai_chestplate", ModArmorMaterials.samurai_onyx, ArmorItem.Type.CHESTPLATE, "samurai_armor_new", "gray_samurai_armor_textures", false);
    public static final RegistryObject<Item> gray_samurai_leggings = regSamurai("gray_samurai_leggings", ModArmorMaterials.samurai_onyx, ArmorItem.Type.LEGGINGS, "samurai_armor_new", "gray_samurai_armor_textures", false);
    public static final RegistryObject<Item> gray_samurai_boots = regSamurai("gray_samurai_boots", ModArmorMaterials.samurai_onyx, ArmorItem.Type.BOOTS, "samurai_armor_new", "gray_samurai_armor_textures", false);
    public static final RegistryObject<Item> gray_samurai_helmet_light = regSamurai("gray_samurai_helmet_light", ModArmorMaterials.samurai_onyx, ArmorItem.Type.HELMET, "samurai_armor_light", "gray_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gray_samurai_chestplate_light = regSamurai("gray_samurai_chestplate_light", ModArmorMaterials.samurai_onyx, ArmorItem.Type.CHESTPLATE, "samurai_armor_light", "gray_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gray_samurai_leggings_light = regSamurai("gray_samurai_leggings_light", ModArmorMaterials.samurai_onyx, ArmorItem.Type.LEGGINGS, "samurai_armor_light", "gray_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gray_samurai_boots_light = regSamurai("gray_samurai_boots_light", ModArmorMaterials.samurai_onyx, ArmorItem.Type.BOOTS, "samurai_armor_light", "gray_samurai_armor_light_textures", false);
    public static final RegistryObject<Item> gray_samurai_helmet_master = regSamurai("gray_samurai_helmet_master", ModArmorMaterials.samurai_onyx_master, ArmorItem.Type.HELMET, "samurai_armor_master", "gray_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gray_samurai_chestplate_master = regSamurai("gray_samurai_chestplate_master", ModArmorMaterials.samurai_onyx_master, ArmorItem.Type.CHESTPLATE, "samurai_armor_master", "gray_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gray_samurai_leggings_master = regSamurai("gray_samurai_leggings_master", ModArmorMaterials.samurai_onyx_master, ArmorItem.Type.LEGGINGS, "samurai_armor_master", "gray_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> gray_samurai_boots_master = regSamurai("gray_samurai_boots_master", ModArmorMaterials.samurai_onyx_master, ArmorItem.Type.BOOTS, "samurai_armor_master", "gray_samurai_armor_master_textures", false);
    public static final RegistryObject<Item> amethyst_samurai_helmet = regSamurai("amethyst_samurai_helmet", ModArmorMaterials.samurai_amethyst, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "amethyst_samurai_armor_textures_new", false);
    public static final RegistryObject<Item> amethyst_samurai_chestplate = regSamurai("amethyst_samurai_chestplate", ModArmorMaterials.samurai_amethyst, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "amethyst_samurai_armor_textures_new", false);
    public static final RegistryObject<Item> amethyst_samurai_leggings = regSamurai("amethyst_samurai_leggings", ModArmorMaterials.samurai_amethyst, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "amethyst_samurai_armor_textures_new", false);
    public static final RegistryObject<Item> amethyst_samurai_boots = regSamurai("amethyst_samurai_boots", ModArmorMaterials.samurai_amethyst, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "amethyst_samurai_armor_textures_new", false);
    public static final RegistryObject<Item> quartz_samurai_helmet = regSamurai("quartz_samurai_helmet", ModArmorMaterials.samurai_quartz, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "quartz_samurai_armor_textures", false);
    public static final RegistryObject<Item> quartz_samurai_chestplate = regSamurai("quartz_samurai_chestplate", ModArmorMaterials.samurai_quartz, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "quartz_samurai_armor_textures", false);
    public static final RegistryObject<Item> quartz_samurai_leggings = regSamurai("quartz_samurai_leggings", ModArmorMaterials.samurai_quartz, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "quartz_samurai_armor_textures", false);
    public static final RegistryObject<Item> quartz_samurai_boots = regSamurai("quartz_samurai_boots", ModArmorMaterials.samurai_quartz, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "quartz_samurai_armor_textures", false);
    public static final RegistryObject<Item> neptunium_samurai_helmet = regSamurai("neptunium_samurai_helmet", ModArmorMaterials.samurai_neptun, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "neptunium_samurai_armor_textures", false);
    public static final RegistryObject<Item> neptunium_samurai_chestplate = regSamurai("neptunium_samurai_chestplate", ModArmorMaterials.samurai_neptun, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "neptunium_samurai_armor_textures", false);
    public static final RegistryObject<Item> neptunium_samurai_leggings = regSamurai("neptunium_samurai_leggings", ModArmorMaterials.samurai_neptun, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "neptunium_samurai_armor_textures", false);
    public static final RegistryObject<Item> neptunium_samurai_boots = regSamurai("neptunium_samurai_boots", ModArmorMaterials.samurai_neptun, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "neptunium_samurai_armor_textures", false);
    public static final RegistryObject<Item> mage_samurai_helmet = regSamurai("mage_samurai_helmet", ModArmorMaterials.samurai_mage, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "mage_samurai_armor_textures", false);
    public static final RegistryObject<Item> mage_samurai_chestplate = regSamurai("mage_samurai_chestplate", ModArmorMaterials.samurai_mage, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "mage_samurai_armor_textures", false);
    public static final RegistryObject<Item> mage_samurai_leggings = regSamurai("mage_samurai_leggings", ModArmorMaterials.samurai_mage, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "mage_samurai_armor_textures", false);
    public static final RegistryObject<Item> mage_samurai_boots = regSamurai("mage_samurai_boots", ModArmorMaterials.samurai_mage, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "mage_samurai_armor_textures", false);
    public static final RegistryObject<Item> living_samurai_helmet = regSamurai("living_samurai_helmet", ModArmorMaterials.samurai_living, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "living_samurai_armor_textures", false);
    public static final RegistryObject<Item> living_samurai_chestplate = regSamurai("living_samurai_chestplate", ModArmorMaterials.samurai_living, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "living_samurai_armor_textures", false);
    public static final RegistryObject<Item> living_samurai_leggings = regSamurai("living_samurai_leggings", ModArmorMaterials.samurai_living, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "living_samurai_armor_textures", false);
    public static final RegistryObject<Item> living_samurai_boots = regSamurai("living_samurai_boots", ModArmorMaterials.samurai_living, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "living_samurai_armor_textures", false);
    public static final RegistryObject<Item> brass_samurai_helmet = regSamurai("brass_samurai_helmet", ModArmorMaterials.samurai_brass, ArmorItem.Type.HELMET, "create_samurai_armor", "goggle_create_samurai_armor_textures", false);
    public static final RegistryObject<Item> brass_samurai_chestplate = regSamurai("brass_samurai_chestplate", ModArmorMaterials.samurai_brass, ArmorItem.Type.CHESTPLATE, "create_samurai_armor", "goggle_create_samurai_armor_textures", false);
    public static final RegistryObject<Item> brass_samurai_leggings = regSamurai("brass_samurai_leggings", ModArmorMaterials.samurai_brass, ArmorItem.Type.LEGGINGS, "create_samurai_armor", "goggle_create_samurai_armor_textures", false);
    public static final RegistryObject<Item> brass_samurai_boots = regSamurai("brass_samurai_boots", ModArmorMaterials.samurai_brass, ArmorItem.Type.BOOTS, "create_samurai_armor", "goggle_create_samurai_armor_textures", false);
    public static final RegistryObject<Item> sculk_samurai_helmet = regSamurai("sculk_samurai_helmet", ModArmorMaterials.samurai_sculk, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "sculk_samurai_armor_textures", true);
    public static final RegistryObject<Item> sculk_samurai_chestplate = regSamurai("sculk_samurai_chestplate", ModArmorMaterials.samurai_sculk, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "sculk_samurai_armor_textures", true);
    public static final RegistryObject<Item> sculk_samurai_leggings = regSamurai("sculk_samurai_leggings", ModArmorMaterials.samurai_sculk, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "sculk_samurai_armor_textures", true);
    public static final RegistryObject<Item> sculk_samurai_boots = regSamurai("sculk_samurai_boots", ModArmorMaterials.samurai_sculk, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "sculk_samurai_armor_textures", true);
    public static final RegistryObject<Item> etyrite_samurai_helmet = regSamurai("etyrite_samurai_helmet", ModArmorMaterials.samurai_etyrite, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "etyrite_samurai_armor_textures_gray", true);
    public static final RegistryObject<Item> etyrite_samurai_chestplate = regSamurai("etyrite_samurai_chestplate", ModArmorMaterials.samurai_etyrite, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "etyrite_samurai_armor_textures_gray", true);
    public static final RegistryObject<Item> etyrite_samurai_leggings = regSamurai("etyrite_samurai_leggings", ModArmorMaterials.samurai_etyrite, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "etyrite_samurai_armor_textures_gray", true);
    public static final RegistryObject<Item> etyrite_samurai_boots = regSamurai("etyrite_samurai_boots", ModArmorMaterials.samurai_etyrite, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "etyrite_samurai_armor_textures_gray", true);
    public static final RegistryObject<Item> tyr_samurai_helmet = regSamurai("tyr_samurai_helmet", ModArmorMaterials.samurai_tyr, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "tyr_samurai_armor_textures", true);
    public static final RegistryObject<Item> tyr_samurai_chestplate = regSamurai("tyr_samurai_chestplate", ModArmorMaterials.samurai_tyr, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "tyr_samurai_armor_textures", true);
    public static final RegistryObject<Item> tyr_samurai_leggings = regSamurai("tyr_samurai_leggings", ModArmorMaterials.samurai_tyr, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "tyr_samurai_armor_textures", true);
    public static final RegistryObject<Item> tyr_samurai_boots = regSamurai("tyr_samurai_boots", ModArmorMaterials.samurai_tyr, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "tyr_samurai_armor_textures", true);
    public static final RegistryObject<Item> draco_samurai_helmet = regSamurai("draco_samurai_helmet", ModArmorMaterials.samurai_draco, ArmorItem.Type.HELMET, "two_sword_samurai_armor", "draco_samurai_armor_textures", true);
    public static final RegistryObject<Item> draco_samurai_chestplate = regSamurai("draco_samurai_chestplate", ModArmorMaterials.samurai_draco, ArmorItem.Type.CHESTPLATE, "two_sword_samurai_armor", "draco_samurai_armor_textures", true);
    public static final RegistryObject<Item> draco_samurai_leggings = regSamurai("draco_samurai_leggings", ModArmorMaterials.samurai_draco, ArmorItem.Type.LEGGINGS, "two_sword_samurai_armor", "draco_samurai_armor_textures", true);
    public static final RegistryObject<Item> draco_samurai_boots = regSamurai("draco_samurai_boots", ModArmorMaterials.samurai_draco, ArmorItem.Type.BOOTS, "two_sword_samurai_armor", "draco_samurai_armor_textures", true);
    public static final RegistryObject<Item> steel_helmet = regSamurai("steel_helmet", ModArmorMaterials.samurai_steel, ArmorItem.Type.HELMET, "steel_armor_new", "steel_armor_textures", false);
    public static final RegistryObject<Item> steel_chestplate = regSamurai("steel_chestplate", ModArmorMaterials.samurai_steel, ArmorItem.Type.CHESTPLATE, "steel_armor_new", "steel_armor_textures", false);
    public static final RegistryObject<Item> steel_leggings = regSamurai("steel_leggings", ModArmorMaterials.samurai_steel, ArmorItem.Type.LEGGINGS, "steel_armor_new", "steel_armor_textures", false);
    public static final RegistryObject<Item> steel_boots = regSamurai("steel_boots", ModArmorMaterials.samurai_steel, ArmorItem.Type.BOOTS, "steel_armor_new", "steel_armor_textures", false);
    public static final RegistryObject<Item> iron_ninja_helmet = regSamurai("iron_ninja_helmet", ModArmorMaterials.ninja_iron, ArmorItem.Type.HELMET, "ninja_armor", "ninja_iron_armor_textures", false);
    public static final RegistryObject<Item> iron_ninja_chestplate = regSamurai("iron_ninja_chestplate", ModArmorMaterials.ninja_iron, ArmorItem.Type.CHESTPLATE, "ninja_armor", "ninja_iron_armor_textures", false);
    public static final RegistryObject<Item> iron_ninja_boots = regSamurai("iron_ninja_boots", ModArmorMaterials.ninja_iron, ArmorItem.Type.BOOTS, "ninja_armor", "ninja_iron_armor_textures", false);
    public static final RegistryObject<Item> steel_ninja_helmet = regSamurai("steel_ninja_helmet", ModArmorMaterials.ninja_steel, ArmorItem.Type.HELMET, "ninja_armor", "ninja_steel_armor_textures", false);
    public static final RegistryObject<Item> steel_ninja_chestplate = regSamurai("steel_ninja_chestplate", ModArmorMaterials.ninja_steel, ArmorItem.Type.CHESTPLATE, "ninja_armor", "ninja_steel_armor_textures", false);
    public static final RegistryObject<Item> steel_ninja_boots = regSamurai("steel_ninja_boots", ModArmorMaterials.ninja_steel, ArmorItem.Type.BOOTS, "ninja_armor", "ninja_steel_armor_textures", false);
    public static final RegistryObject<Item> gold_ninja_helmet = regSamurai("gold_ninja_helmet", ModArmorMaterials.ninja_gold, ArmorItem.Type.HELMET, "ninja_armor", "ninja_gold_armor_textures", false);
    public static final RegistryObject<Item> gold_ninja_chestplate = regSamurai("gold_ninja_chestplate", ModArmorMaterials.ninja_gold, ArmorItem.Type.CHESTPLATE, "ninja_armor", "ninja_gold_armor_textures", false);
    public static final RegistryObject<Item> gold_ninja_boots = regSamurai("gold_ninja_boots", ModArmorMaterials.ninja_gold, ArmorItem.Type.BOOTS, "ninja_armor", "ninja_gold_armor_textures", false);
    public static final RegistryObject<Item> diamond_ninja_helmet = regSamurai("diamond_ninja_helmet", ModArmorMaterials.ninja_diamond, ArmorItem.Type.HELMET, "ninja_armor", "ninja_diamond_armor_textures", false);
    public static final RegistryObject<Item> diamond_ninja_chestplate = regSamurai("diamond_ninja_chestplate", ModArmorMaterials.ninja_diamond, ArmorItem.Type.CHESTPLATE, "ninja_armor", "ninja_diamond_armor_textures", false);
    public static final RegistryObject<Item> diamond_ninja_boots = regSamurai("diamond_ninja_boots", ModArmorMaterials.ninja_diamond, ArmorItem.Type.BOOTS, "ninja_armor", "ninja_diamond_armor_textures", false);
    public static final RegistryObject<Item> netherite_ninja_helmet = regSamurai("netherite_ninja_helmet", ModArmorMaterials.ninja_netherite, ArmorItem.Type.HELMET, "ninja_armor", "ninja_netherite_armor_textures", true);
    public static final RegistryObject<Item> netherite_ninja_chestplate = regSamurai("netherite_ninja_chestplate", ModArmorMaterials.ninja_netherite, ArmorItem.Type.CHESTPLATE, "ninja_armor", "ninja_netherite_armor_textures", true);
    public static final RegistryObject<Item> netherite_ninja_boots = regSamurai("netherite_ninja_boots", ModArmorMaterials.ninja_netherite, ArmorItem.Type.BOOTS, "ninja_armor", "ninja_netherite_armor_textures", true);
    public static final RegistryObject<Item> ninja_leggings = regSamurai("ninja_leggings", ModArmorMaterials.ninja_iron, ArmorItem.Type.LEGGINGS, "ninja_armor", "ninja_iron_armor_textures", false);
    public static final RegistryObject<Item> kimono = regSamurai("kimono", ModArmorMaterials.samurai_cloth, ArmorItem.Type.CHESTPLATE, "kimono", "kimono_textures", false);
    public static final RegistryObject<Item> samurai_straw_hat = regSamurai("samurai_straw_hat", ModArmorMaterials.samurai_straw, ArmorItem.Type.HELMET, "straw_hat", "straw_hat_armor_textures", false);
    public static final RegistryObject<Item> oni_mask = regSamurai("oni_mask", ModArmorMaterials.samurai_cloth, ArmorItem.Type.HELMET, "oni_mask", "oni_mask", false);
    public static final RegistryObject<Item> kitsune_mask = regSamurai("kitsune_mask", ModArmorMaterials.samurai_cloth, ArmorItem.Type.HELMET, "kitsune_mask", "kitsune_mask", false);


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);

        // заполняем список импортированной брони для вкладки творчества
                IMPORTED_ARMOR.add(dwarven_armor_helmet);
        IMPORTED_ARMOR.add(dwarven_armor_chestplate);
        IMPORTED_ARMOR.add(dwarven_armor_boots);
        IMPORTED_ARMOR.add(blue_knight_armor_chestplate);
        IMPORTED_ARMOR.add(blackplate_helmet);
        IMPORTED_ARMOR.add(blackplate_chestplate);
        IMPORTED_ARMOR.add(blackknightgear_helmet);
        IMPORTED_ARMOR.add(blackknightgear_chestplate);
        IMPORTED_ARMOR.add(crusader_gear_helmet);
        IMPORTED_ARMOR.add(crusader_gear_chestplate);
        IMPORTED_ARMOR.add(platearmor_helmet);
        IMPORTED_ARMOR.add(platearmor_chestplate);
        IMPORTED_ARMOR.add(platearmor_leggings);
        IMPORTED_ARMOR.add(platearmor_boots);
        IMPORTED_ARMOR.add(platearmor_2_helmet);
        IMPORTED_ARMOR.add(platearmor_2_chestplate);
        IMPORTED_ARMOR.add(battered_armor_helmet);
        IMPORTED_ARMOR.add(battered_armor_chestplate);
        IMPORTED_ARMOR.add(battered_armor_leggings);
        IMPORTED_ARMOR.add(battered_armor_boots);
        IMPORTED_ARMOR.add(orcish_armor_helmet);
        IMPORTED_ARMOR.add(orcish_armor_chestplate);
        IMPORTED_ARMOR.add(orcish_armor_boots);
        IMPORTED_ARMOR.add(orcish_infantry_armor_helmet);
        IMPORTED_ARMOR.add(orcishgear_3_helmet);
        IMPORTED_ARMOR.add(orcishgear_3_chestplate);
        IMPORTED_ARMOR.add(fox_hide_armor_helmet);
        IMPORTED_ARMOR.add(fox_hide_armor_chestplate);
        IMPORTED_ARMOR.add(wolf_hide_armor_helmet);
        IMPORTED_ARMOR.add(wolf_hide_armor_chestplate);
        IMPORTED_ARMOR.add(snow_wolf_hide_armor_helmet);
        IMPORTED_ARMOR.add(snow_wolf_hide_armor_chestplate);
        IMPORTED_ARMOR.add(hound_armor_helmet);
        IMPORTED_ARMOR.add(hound_armor_chestplate);
        IMPORTED_ARMOR.add(dark_gear_helmet);
        IMPORTED_ARMOR.add(dark_gear_chestplate);
        IMPORTED_ARMOR.add(darkhood_helmet);
        IMPORTED_ARMOR.add(nightingale_gear_helmet);
        IMPORTED_ARMOR.add(nightingale_gear_chestplate);
        IMPORTED_ARMOR.add(ranger_gear_chestplate);
        IMPORTED_ARMOR.add(hunter_gear_chestplate);
        IMPORTED_ARMOR.add(traveler_gear_chestplate);
        IMPORTED_ARMOR.add(gambeson_helmet);
        IMPORTED_ARMOR.add(gambeson_chestplate);
        IMPORTED_ARMOR.add(lannistersoildergear_helmet);
        IMPORTED_ARMOR.add(lannistersoildergear_chestplate);
        IMPORTED_ARMOR.add(norman_gear_helmet);
        IMPORTED_ARMOR.add(norman_gear_chestplate);
        IMPORTED_ARMOR.add(vassal_knight_gear_helmet);
        IMPORTED_ARMOR.add(vassal_knight_gear_chestplate);
        IMPORTED_ARMOR.add(elligant_malumclothes_helmet);
        IMPORTED_ARMOR.add(elligant_malumclothes_chestplate);
        IMPORTED_ARMOR.add(the_grey_wizard_gear_helmet);
        IMPORTED_ARMOR.add(the_grey_wizard_gear_chestplate);
        IMPORTED_ARMOR.add(the_grey_wizard_gear_leggings);
        IMPORTED_ARMOR.add(old_wiz_gear_helmet);
        IMPORTED_ARMOR.add(old_wiz_gear_chestplate);
        IMPORTED_ARMOR.add(old_wiz_gear_leggings);
        IMPORTED_ARMOR.add(mystic_gear_helmet);
        IMPORTED_ARMOR.add(mystic_gear_chestplate);
        IMPORTED_ARMOR.add(sorcerer_gear_helmet);
        IMPORTED_ARMOR.add(sorcerer_gear_chestplate);
        IMPORTED_ARMOR.add(dwarven_gear_2_helmet);
        IMPORTED_ARMOR.add(dwarven_gear_2_chestplate);
        IMPORTED_ARMOR.add(dwarven_gear_2_boots);
        IMPORTED_ARMOR.add(dwarven_adventurer_gear_helmet);
        IMPORTED_ARMOR.add(dwarven_adventurer_gear_chestplate);
        IMPORTED_ARMOR.add(dwarven_adventurer_gear_boots);
        IMPORTED_ARMOR.add(greenplate_chestplate);
        IMPORTED_ARMOR.add(redplate_chestplate);
        IMPORTED_ARMOR.add(orcish_hood_chestplate);
        IMPORTED_ARMOR.add(theif_gear_helmet);

        IMPORTED_ARMOR.add(dote_armour_helmet);
        IMPORTED_ARMOR.add(dote_armour_chestplate);
        IMPORTED_ARMOR.add(dote_armour_leggings);
        IMPORTED_ARMOR.add(dote_armour_boots);
        IMPORTED_ARMOR.add(conqueror_of_hearts_helmet);
        IMPORTED_ARMOR.add(conqueror_of_hearts_chestplate);
        IMPORTED_ARMOR.add(conqueror_of_hearts_leggings);
        IMPORTED_ARMOR.add(conqueror_of_hearts_boots);
        IMPORTED_ARMOR.add(colossus_helmet);
        IMPORTED_ARMOR.add(colossus_chestplate);
        IMPORTED_ARMOR.add(colossus_leggings);
        IMPORTED_ARMOR.add(colossus_boots);
        IMPORTED_ARMOR.add(ancient_overlord_helmet);
        IMPORTED_ARMOR.add(ancient_overlord_chestplate);
        IMPORTED_ARMOR.add(ancient_overlord_leggings);
        IMPORTED_ARMOR.add(ancient_overlord_boots);
        IMPORTED_ARMOR.add(harbinger_of_the_plague_helmet);
        IMPORTED_ARMOR.add(harbinger_of_the_plague_chestplate);
        IMPORTED_ARMOR.add(harbinger_of_the_plague_leggings);
        IMPORTED_ARMOR.add(harbinger_of_the_plague_boots);
        IMPORTED_ARMOR.add(stranger_helmet);
        IMPORTED_ARMOR.add(stranger_chestplate);
        IMPORTED_ARMOR.add(stranger_leggings);
        IMPORTED_ARMOR.add(stranger_boots);
        IMPORTED_ARMOR.add(twilight_marksman_helmet);
        IMPORTED_ARMOR.add(twilight_marksman_chestplate);
        IMPORTED_ARMOR.add(twilight_marksman_leggings);
        IMPORTED_ARMOR.add(twilight_marksman_boots);
        IMPORTED_ARMOR.add(conquerer_helmet);
        IMPORTED_ARMOR.add(crimson_helmet);
        IMPORTED_ARMOR.add(crimson_chestplate);
        IMPORTED_ARMOR.add(crimson_leggings);
        IMPORTED_ARMOR.add(crimson_boots);
        IMPORTED_ARMOR.add(smitten_armor_helmet);
        IMPORTED_ARMOR.add(smitten_armor_chestplate);
        IMPORTED_ARMOR.add(smitten_armor_leggings);
        IMPORTED_ARMOR.add(smitten_armor_boots);

        // === CLOTHING SETS ===
        IMPORTED_ARMOR.add(armorer_goggles);
        IMPORTED_ARMOR.add(armorer_apron);
        IMPORTED_ARMOR.add(butcher_headband);
        IMPORTED_ARMOR.add(butcher_apron);
        IMPORTED_ARMOR.add(cartographer_monocle);
        IMPORTED_ARMOR.add(cartographer_harness);
        IMPORTED_ARMOR.add(cleric_collar);
        IMPORTED_ARMOR.add(cleric_robe);
        IMPORTED_ARMOR.add(farmer_hat);
        IMPORTED_ARMOR.add(farmer_belt);
        IMPORTED_ARMOR.add(fisherman_hat);
        IMPORTED_ARMOR.add(fisherman_vest);
        IMPORTED_ARMOR.add(fisherman_leggings);
        IMPORTED_ARMOR.add(fletcher_hat);
        IMPORTED_ARMOR.add(fletcher_belt);
        IMPORTED_ARMOR.add(leatherworker_apron);
        IMPORTED_ARMOR.add(librarian_headwear);
        IMPORTED_ARMOR.add(librarian_toga);
        IMPORTED_ARMOR.add(mason_apron);
        IMPORTED_ARMOR.add(nitwit_robe);
        IMPORTED_ARMOR.add(nitwit_leggings);
        IMPORTED_ARMOR.add(shepherd_hat);
        IMPORTED_ARMOR.add(shepherd_vest);
        IMPORTED_ARMOR.add(toolsmith_apron);
        IMPORTED_ARMOR.add(weaponsmith_eyepatch);
        IMPORTED_ARMOR.add(weaponsmith_apron);
        IMPORTED_ARMOR.add(villager_head);
        IMPORTED_ARMOR.add(legacy_farmer_robe);
        IMPORTED_ARMOR.add(legacy_farmer_leggings);
        IMPORTED_ARMOR.add(legacy_librarian_robe);
        IMPORTED_ARMOR.add(legacy_librarian_leggings);
        IMPORTED_ARMOR.add(legacy_nitwit_robe);
        IMPORTED_ARMOR.add(legacy_nitwit_leggings);
        IMPORTED_ARMOR.add(legacy_priest_robe);
        IMPORTED_ARMOR.add(legacy_priest_leggings);
        IMPORTED_ARMOR.add(wandering_trader_hood);
        IMPORTED_ARMOR.add(wandering_trader_robe);
        IMPORTED_ARMOR.add(wandering_trader_leggings);
        IMPORTED_ARMOR.add(iron_golem_head);
        IMPORTED_ARMOR.add(iron_golem_chestplate);
        IMPORTED_ARMOR.add(iron_golem_leggings);
        IMPORTED_ARMOR.add(illager_head);
        IMPORTED_ARMOR.add(evoker_robe);
        IMPORTED_ARMOR.add(evoker_leggings);
        IMPORTED_ARMOR.add(pillager_jacket);
        IMPORTED_ARMOR.add(pillager_leggings);
        IMPORTED_ARMOR.add(vindicator_jacket);
        IMPORTED_ARMOR.add(vindicator_leggings);
        IMPORTED_ARMOR.add(witch_hat);
        IMPORTED_ARMOR.add(witch_robe);
        IMPORTED_ARMOR.add(witch_leggings);
        IMPORTED_ARMOR.add(santa_hat);
        IMPORTED_ARMOR.add(santa_coat);
        IMPORTED_ARMOR.add(santa_leggings);

        // === MEDIEVAL PLATE & CHAINMAIL SETS ===
        IMPORTED_ARMOR.add(banicent_helmet);
        IMPORTED_ARMOR.add(clothes_leggings);
        IMPORTED_ARMOR.add(clothes_boots);
        IMPORTED_ARMOR.add(cupol_helmet);
        IMPORTED_ARMOR.add(gothc_helmet);
        IMPORTED_ARMOR.add(gothc_chestplate);
        IMPORTED_ARMOR.add(gothc_leggings);
        IMPORTED_ARMOR.add(gothc_boots);
        IMPORTED_ARMOR.add(koif_helmet);
        IMPORTED_ARMOR.add(milan_helmet);
        IMPORTED_ARMOR.add(milan_chestplate);
        IMPORTED_ARMOR.add(milan_leggings);
        IMPORTED_ARMOR.add(milan_boots);
        IMPORTED_ARMOR.add(russ_helmet);
        IMPORTED_ARMOR.add(russ_chestplate);
        IMPORTED_ARMOR.add(russ_leggings);
        IMPORTED_ARMOR.add(shishac_helmet);
        IMPORTED_ARMOR.add(steganka_helmet);
        IMPORTED_ARMOR.add(steganka_chestplate);
        IMPORTED_ARMOR.add(steganka_leggings);
        IMPORTED_ARMOR.add(tevton_helmet);
        IMPORTED_ARMOR.add(tevton_chestplate);
        IMPORTED_ARMOR.add(tevton_leggings);
        IMPORTED_ARMOR.add(tevton_boots);
        IMPORTED_ARMOR.add(ushcuinik_helmet);
        IMPORTED_ARMOR.add(ushcuinik_chestplate);
        IMPORTED_ARMOR.addAll(SAMURAI_ARMOR);

        // === CAKES COSMETICS ===
        IMPORTED_ARMOR.add(cakes_bandolier);
        IMPORTED_ARMOR.add(cakes_captain_hat);
        IMPORTED_ARMOR.add(cakes_cowboy_hat);
        IMPORTED_ARMOR.add(cakes_holstered_belt);
        IMPORTED_ARMOR.add(cakes_horns);
        IMPORTED_ARMOR.add(cakes_sombrero);
        IMPORTED_ARMOR.add(cakes_top_hat);
        IMPORTED_ARMOR.add(cakes_wizards_hat);
        IMPORTED_ARMOR.add(cakes_straw_hat);
        IMPORTED_ARMOR.add(cakes_arrow_quiver);
        IMPORTED_ARMOR.add(cakes_dragon_skull);
        IMPORTED_ARMOR.add(cakes_pirate_hat);
        IMPORTED_ARMOR.add(cakes_skull);
        IMPORTED_ARMOR.add(cakes_wings);
        IMPORTED_ARMOR.add(cakes_cakeman_plushie);
        IMPORTED_ARMOR.add(cakes_kasa_hat);
        IMPORTED_ARMOR.add(cakes_sheathed_katana);
        IMPORTED_ARMOR.add(cakes_top_hat_hat);
        IMPORTED_ARMOR.add(cakes_hermes_boots);
        IMPORTED_ARMOR.add(cakes_pumpkin_hat);
        IMPORTED_ARMOR.add(cakes_pickelhaube);
        IMPORTED_ARMOR.add(cakes_crown);

        // === MAGIC_ARMOR (строки 392-649) ===
        MAGIC_ARMOR.add(diamond_mage_helmet);
        MAGIC_ARMOR.add(diamond_mage_chestplate);
        MAGIC_ARMOR.add(diamond_mage_leggings);
        MAGIC_ARMOR.add(diamond_mage_boots);
        MAGIC_ARMOR.add(diamond_rogue_helmet);
        MAGIC_ARMOR.add(diamond_rogue_chestplate);
        MAGIC_ARMOR.add(diamond_rogue_leggings);
        MAGIC_ARMOR.add(diamond_rogue_boots);
        MAGIC_ARMOR.add(diamond_tank_helmet);
        MAGIC_ARMOR.add(diamond_tank_chestplate);
        MAGIC_ARMOR.add(diamond_tank_leggings);
        MAGIC_ARMOR.add(diamond_tank_boots);
        MAGIC_ARMOR.add(diamond_warrior_helmet);
        MAGIC_ARMOR.add(diamond_warrior_chestplate);
        MAGIC_ARMOR.add(diamond_warrior_leggings);
        MAGIC_ARMOR.add(diamond_warrior_boots);
        MAGIC_ARMOR.add(dragonsteel_mage_helmet);
        MAGIC_ARMOR.add(dragonsteel_mage_chestplate);
        MAGIC_ARMOR.add(dragonsteel_mage_leggings);
        MAGIC_ARMOR.add(dragonsteel_mage_boots);
        MAGIC_ARMOR.add(dragonsteel_rogue_helmet);
        MAGIC_ARMOR.add(dragonsteel_rogue_chestplate);
        MAGIC_ARMOR.add(dragonsteel_rogue_leggings);
        MAGIC_ARMOR.add(dragonsteel_rogue_boots);
        MAGIC_ARMOR.add(dragonsteel_tank_helmet);
        MAGIC_ARMOR.add(dragonsteel_tank_chestplate);
        MAGIC_ARMOR.add(dragonsteel_tank_leggings);
        MAGIC_ARMOR.add(dragonsteel_tank_boots);
        MAGIC_ARMOR.add(dragonsteel_warrior_helmet);
        MAGIC_ARMOR.add(dragonsteel_warrior_chestplate);
        MAGIC_ARMOR.add(dragonsteel_warrior_leggings);
        MAGIC_ARMOR.add(dragonsteel_warrior_boots);
        MAGIC_ARMOR.add(ethereal_mage_helmet);
        MAGIC_ARMOR.add(ethereal_mage_chestplate);
        MAGIC_ARMOR.add(ethereal_mage_leggings);
        MAGIC_ARMOR.add(ethereal_mage_boots);
        MAGIC_ARMOR.add(ethereal_rogue_helmet);
        MAGIC_ARMOR.add(ethereal_rogue_chestplate);
        MAGIC_ARMOR.add(ethereal_rogue_leggings);
        MAGIC_ARMOR.add(ethereal_rogue_boots);
        MAGIC_ARMOR.add(ethereal_tank_helmet);
        MAGIC_ARMOR.add(ethereal_tank_chestplate);
        MAGIC_ARMOR.add(ethereal_tank_leggings);
        MAGIC_ARMOR.add(ethereal_tank_boots);
        MAGIC_ARMOR.add(ethereal_warrior_helmet);
        MAGIC_ARMOR.add(ethereal_warrior_chestplate);
        MAGIC_ARMOR.add(ethereal_warrior_leggings);
        MAGIC_ARMOR.add(ethereal_warrior_boots);
        MAGIC_ARMOR.add(golden_mage_helmet);
        MAGIC_ARMOR.add(golden_mage_chestplate);
        MAGIC_ARMOR.add(golden_mage_leggings);
        MAGIC_ARMOR.add(golden_mage_boots);
        MAGIC_ARMOR.add(golden_rogue_helmet);
        MAGIC_ARMOR.add(golden_rogue_chestplate);
        MAGIC_ARMOR.add(golden_rogue_leggings);
        MAGIC_ARMOR.add(golden_rogue_boots);
        MAGIC_ARMOR.add(golden_tank_helmet);
        MAGIC_ARMOR.add(golden_tank_chestplate);
        MAGIC_ARMOR.add(golden_tank_leggings);
        MAGIC_ARMOR.add(golden_tank_boots);
        MAGIC_ARMOR.add(golden_warrior_helmet);
        MAGIC_ARMOR.add(golden_warrior_chestplate);
        MAGIC_ARMOR.add(golden_warrior_leggings);
        MAGIC_ARMOR.add(golden_warrior_boots);
        MAGIC_ARMOR.add(ice_mage_helmet);
        MAGIC_ARMOR.add(ice_mage_chestplate);
        MAGIC_ARMOR.add(ice_mage_leggings);
        MAGIC_ARMOR.add(ice_mage_boots);
        MAGIC_ARMOR.add(ice_rogue_helmet);
        MAGIC_ARMOR.add(ice_rogue_chestplate);
        MAGIC_ARMOR.add(ice_rogue_leggings);
        MAGIC_ARMOR.add(ice_rogue_boots);
        MAGIC_ARMOR.add(ice_tank_helmet);
        MAGIC_ARMOR.add(ice_tank_chestplate);
        MAGIC_ARMOR.add(ice_tank_leggings);
        MAGIC_ARMOR.add(ice_tank_boots);
        MAGIC_ARMOR.add(ice_warrior_helmet);
        MAGIC_ARMOR.add(ice_warrior_chestplate);
        MAGIC_ARMOR.add(ice_warrior_leggings);
        MAGIC_ARMOR.add(ice_warrior_boots);
        MAGIC_ARMOR.add(iron_mage_helmet);
        MAGIC_ARMOR.add(iron_mage_chestplate);
        MAGIC_ARMOR.add(iron_mage_leggings);
        MAGIC_ARMOR.add(iron_mage_boots);
        MAGIC_ARMOR.add(iron_rogue_helmet);
        MAGIC_ARMOR.add(iron_rogue_chestplate);
        MAGIC_ARMOR.add(iron_rogue_leggings);
        MAGIC_ARMOR.add(iron_rogue_boots);
        MAGIC_ARMOR.add(iron_tank_helmet);
        MAGIC_ARMOR.add(iron_tank_chestplate);
        MAGIC_ARMOR.add(iron_tank_leggings);
        MAGIC_ARMOR.add(iron_tank_boots);
        MAGIC_ARMOR.add(iron_warrior_helmet);
        MAGIC_ARMOR.add(iron_warrior_chestplate);
        MAGIC_ARMOR.add(iron_warrior_leggings);
        MAGIC_ARMOR.add(iron_warrior_boots);
        MAGIC_ARMOR.add(netherite_mage_helmet);
        MAGIC_ARMOR.add(netherite_mage_chestplate);
        MAGIC_ARMOR.add(netherite_mage_leggings);
        MAGIC_ARMOR.add(netherite_mage_boots);
        MAGIC_ARMOR.add(netherite_rogue_helmet);
        MAGIC_ARMOR.add(netherite_rogue_chestplate);
        MAGIC_ARMOR.add(netherite_rogue_leggings);
        MAGIC_ARMOR.add(netherite_rogue_boots);
        MAGIC_ARMOR.add(netherite_tank_helmet);
        MAGIC_ARMOR.add(netherite_tank_chestplate);
        MAGIC_ARMOR.add(netherite_tank_leggings);
        MAGIC_ARMOR.add(netherite_tank_boots);
        MAGIC_ARMOR.add(netherite_warrior_helmet);
        MAGIC_ARMOR.add(netherite_warrior_chestplate);
        MAGIC_ARMOR.add(netherite_warrior_leggings);
        MAGIC_ARMOR.add(netherite_warrior_boots);
    }
}
