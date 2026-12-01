package net.lainy.servermodarmors.compat;

import com.mojang.logging.LogUtils;
import net.lainy.servermodarmors.ServermodAddon;
import net.lainy.servermodarmors.item.VillagerClothingItem;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.Set;

/**
 * Optional soft-compatibility bridge for Wildfire's Female Gender Mod ("wildfire_gender").
 * Uses reflection and dynamic proxies so servermod_armors compiles and runs cleanly
 * even when wildfire_gender is not installed.
 */
public final class WildfireGenderCompat {
    public static final String WILDFIRE_MOD_ID = "wildfire_gender";
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final ResourceLocation CAPABILITY_KEY =
            new ResourceLocation(ServermodAddon.MOD_ID, "wildfire_gender_armor");
    private static final StackWalker STACK_WALKER = StackWalker.getInstance();

    private static final Set<String> NON_COVERING_CHEST_ACCESSORIES = Set.of(
            "epsilonballoon",
            "cakes_bandolier",
            "cakes_holstered_belt",
            "cakes_arrow_quiver",
            "cakes_wings",
            "cakes_sheathed_katana"
    );

    private static final Set<String> CLOTH_ARMOR_IDS = Set.of(
            "barbarian_chestplate",
            "barbarian2_chestplate",
            "mantle_chestplate",
            "orange_sweater_chestplate",
            "kimono",
            "fox_hide_armor_chestplate",
            "wolf_hide_armor_chestplate",
            "snow_wolf_hide_armor_chestplate",
            "orcish_hood_chestplate",
            "nightingale_gear_chestplate",
            "ranger_gear_chestplate",
            "hunter_gear_chestplate",
            "traveler_gear_chestplate",
            "gambeson_chestplate",
            "elligant_malumclothes_chestplate",
            "the_grey_wizard_gear_chestplate",
            "old_wiz_gear_chestplate",
            "mystic_gear_chestplate",
            "sorcerer_gear_chestplate",
            "steganka_chestplate",
            "iron_ninja_chestplate",
            "steel_ninja_chestplate",
            "gold_ninja_chestplate"
    );

    private static final Set<String> MEDIUM_ARMOR_IDS = Set.of(
            "chainmail_chestplate",
            "baabsma_chestplate",
            "casca_chestplate",
            "zoddarmor_chestplate",
            "new_year2026_chestplate",
            "valentine_chestplate",
            "orcish_armor_chestplate",
            "orcishgear_3_chestplate",
            "hound_armor_chestplate",
            "lannistersoildergear_chestplate",
            "norman_gear_chestplate",
            "vassal_knight_gear_chestplate",
            "harbinger_of_the_plague_chestplate",
            "stranger_chestplate",
            "twilight_marksman_chestplate",
            "russ_chestplate",
            "tevton_chestplate",
            "ushcuinik_chestplate",
            "iron_samurai_chestplate",
            "white_samurai_chestplate",
            "gold_samurai_chestplate",
            "steel_chestplate",
            "diamond_ninja_chestplate"
    );

    private static volatile boolean wildfireLoaded;
    private static volatile boolean initialized;
    private static volatile boolean available;
    private static Capability<?> genderArmorCapability;

    private static LazyOptional<Object> presetNoCover;
    private static LazyOptional<Object> presetCloth;
    private static LazyOptional<Object> presetMedium;
    private static LazyOptional<Object> presetHeavy;

    private WildfireGenderCompat() {
    }

    public static void register() {
        wildfireLoaded = ModList.get().isLoaded(WILDFIRE_MOD_ID);
        if (!wildfireLoaded) {
            return;
        }
        MinecraftForge.EVENT_BUS.addGenericListener(ItemStack.class, WildfireGenderCompat::onAttachItemCapabilities);
    }

    public static boolean isLoaded() {
        return wildfireLoaded;
    }

    public static boolean isCalledFromWildfireGender() {
        if (!wildfireLoaded) {
            return false;
        }
        return STACK_WALKER.walk(frames -> frames.limit(8)
                .anyMatch(frame -> frame.getClassName().startsWith("com.wildfire.")));
    }

    private static void ensureInitialized() {
        if (initialized) {
            return;
        }
        synchronized (WildfireGenderCompat.class) {
            if (initialized) {
                return;
            }
            try {
                Class<?> helperClass = Class.forName("com.wildfire.main.WildfireHelper");
                Class<?> armorInterface = Class.forName("com.wildfire.api.IGenderArmor");
                Field capField = helperClass.getField("GENDER_ARMOR_CAPABILITY");
                Object capObj = capField.get(null);
                if (capObj instanceof Capability<?> cap) {
                    genderArmorCapability = cap;
                    presetNoCover = LazyOptional.of(() -> createProxy(armorInterface, false, false, 0.0F, 0.0F));
                    presetCloth = LazyOptional.of(() -> createProxy(armorInterface, true, false, 0.3F, 0.45F));
                    presetMedium = LazyOptional.of(() -> createProxy(armorInterface, true, false, 0.65F, 0.2F));
                    presetHeavy = LazyOptional.of(() -> createProxy(armorInterface, true, false, 1.0F, 0.0F));
                    available = true;
                    initialized = true;
                    LOGGER.info("Enabled Wildfire's Female Gender Mod compatibility for {}", ServermodAddon.MOD_ID);
                }
            } catch (Throwable throwable) {
                LOGGER.warn("Could not initialize Wildfire's Female Gender Mod compatibility: {}", throwable.toString());
                available = false;
                initialized = true;
            }
        }
    }

    private static Object createProxy(Class<?> armorInterface, boolean coversBreasts, boolean alwaysHidesBreasts,
                                      float physicsResistance, float tightness) {
        return Proxy.newProxyInstance(
                armorInterface.getClassLoader(),
                new Class<?>[]{armorInterface},
                (proxy, method, args) -> switch (method.getName()) {
                    case "coversBreasts" -> coversBreasts;
                    case "alwaysHidesBreasts" -> alwaysHidesBreasts;
                    case "physicsResistance" -> physicsResistance;
                    case "tightness" -> tightness;
                    case "toString" -> "ServermodGenderArmor[covers=" + coversBreasts
                            + ", hides=" + alwaysHidesBreasts
                            + ", res=" + physicsResistance
                            + ", tight=" + tightness + "]";
                    case "hashCode" -> System.identityHashCode(proxy);
                    case "equals" -> proxy == (args != null && args.length > 0 ? args[0] : null);
                    default -> null;
                }
        );
    }

    private static void onAttachItemCapabilities(AttachCapabilitiesEvent<ItemStack> event) {
        ItemStack stack = event.getObject();
        if (stack == null || stack.isEmpty()) {
            return;
        }
        Item item = stack.getItem();
        if (!(item instanceof ArmorItem armorItem) || armorItem.getType() != ArmorItem.Type.CHESTPLATE) {
            return;
        }
        ResourceLocation itemId = ForgeRegistries.ITEMS.getKey(item);
        if (itemId == null || !ServermodAddon.MOD_ID.equals(itemId.getNamespace())) {
            return;
        }

        ensureInitialized();
        if (!available || genderArmorCapability == null) {
            return;
        }

        LazyOptional<Object> preset = resolvePreset(item, itemId.getPath());
        event.addCapability(CAPABILITY_KEY, new GenderArmorProvider(genderArmorCapability, preset));
    }

    private static LazyOptional<Object> resolvePreset(Item item, String path) {
        if (NON_COVERING_CHEST_ACCESSORIES.contains(path)) {
            return presetNoCover;
        }
        if (item instanceof VillagerClothingItem) {
            return "iron_golem_chestplate".equals(path) ? presetHeavy : presetCloth;
        }
        if (CLOTH_ARMOR_IDS.contains(path) || path.contains("_mage_") || path.contains("_rogue_")) {
            return presetCloth;
        }
        if (MEDIUM_ARMOR_IDS.contains(path) || path.endsWith("_chestplate_light")) {
            return presetMedium;
        }
        return presetHeavy;
    }

    private static final class GenderArmorProvider implements ICapabilityProvider {
        private final Capability<?> targetCapability;
        private final LazyOptional<Object> value;

        private GenderArmorProvider(Capability<?> targetCapability, LazyOptional<Object> value) {
            this.targetCapability = targetCapability;
            this.value = value;
        }

        @Override
        public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
            if (cap == this.targetCapability) {
                return this.value.cast();
            }
            return LazyOptional.empty();
        }
    }
}
