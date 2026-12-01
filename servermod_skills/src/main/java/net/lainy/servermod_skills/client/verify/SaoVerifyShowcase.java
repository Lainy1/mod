package net.lainy.servermod_skills.client.verify;

import com.mojang.blaze3d.platform.NativeImage;
import net.lainy.servermod_skills.ServerModSkills;
import net.lainy.servermod_skills.capability.PlayerSkillsCapability;
import net.lainy.servermod_skills.client.anim.WeaponStanceManager;
import net.lainy.servermod_skills.network.ModNetwork;
import net.lainy.servermod_skills.network.ToggleCombatStanceC2SPacket;
import net.lainy.servermod_skills.skill.SkillExecutionManager;
import net.lainy.servermod_skills.skill.SwordSkill;
import net.lainy.servermod_skills.skill.SwordSkillRegistry;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.presets.WorldPresets;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Automated non-interactive SAO visual showcase runner activated ONLY when
 * env SAO_VERIFY_SHOWCASE=1 or -Dsao.verify.showcase=true is set.
 * Loads/creates a flat creative world, cycles through all 9 stances and key
 * Sword Skills in 3rd-person view, saves framebuffer PNGs to
 * run/screenshots/verify_showcase/, and exits cleanly.
 */
@Mod.EventBusSubscriber(modid = ServerModSkills.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class SaoVerifyShowcase {
    private static final Logger LOGGER = LoggerFactory.getLogger(SaoVerifyShowcase.class);
    private static final String WORLD_NAME = "sao_verify_world";
    private static final boolean ENABLED =
            "1".equals(System.getenv("SAO_VERIFY_SHOWCASE")) || Boolean.getBoolean("sao.verify.showcase");

    private record ShotStep(String fileName, int waitTicks, Runnable action) {}

    private static boolean worldBootTriggered = false;
    private static int titleWaitTicks = 0;
    private static boolean sequenceBuilt = false;
    private static int stepIdx = 0;
    private static int stepTick = 0;
    private static boolean stepActionRan = false;
    private static String pendingScreenshotName = null;
    private static boolean finished = false;
    private static final List<ShotStep> STEPS = new ArrayList<>();

    private static double anchorX, anchorY, anchorZ;
    private static Husk targetDummy;

    private SaoVerifyShowcase() {
    }

    @SubscribeEvent
    public static void onScreenRender(ScreenEvent.Render.Post event) {
        if (!ENABLED || worldBootTriggered || !(event.getScreen() instanceof TitleScreen)) {
            return;
        }
        titleWaitTicks++;
        if (titleWaitTicks < 20) {
            return;
        }
        worldBootTriggered = true;
        Minecraft mc = Minecraft.getInstance();
        LOGGER.info("[SAO-VERIFY] Opening flat showcase world '{}'...", WORLD_NAME);
        if (mc.getLevelSource().levelExists(WORLD_NAME)) {
            mc.createWorldOpenFlows().loadLevel(mc.screen, WORLD_NAME);
        } else {
            LevelSettings settings = new LevelSettings(
                    WORLD_NAME,
                    GameType.CREATIVE,
                    false,
                    Difficulty.PEACEFUL,
                    true,
                    new GameRules(),
                    WorldDataConfiguration.DEFAULT
            );
            WorldOptions options = new WorldOptions(0L, false, false);
            mc.createWorldOpenFlows().createFreshLevel(
                    WORLD_NAME,
                    settings,
                    options,
                    reg -> reg.registryOrThrow(Registries.WORLD_PRESET)
                            .getHolderOrThrow(WorldPresets.FLAT)
                            .value()
                            .createWorldDimensions()
            );
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (!ENABLED || finished || event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.getSingleplayerServer() == null || mc.screen != null) {
            return;
        }
        if (pendingScreenshotName != null) {
            return;
        }

        if (!sequenceBuilt) {
            buildSequence(mc);
            sequenceBuilt = true;
            stepIdx = 0;
            stepTick = 0;
            stepActionRan = false;
            return;
        }

        if (stepIdx >= STEPS.size()) {
            finished = true;
            LOGGER.info("[SAO-VERIFY] Showcase complete: {} screenshots saved.", STEPS.size());
            mc.stop();
            return;
        }

        ShotStep current = STEPS.get(stepIdx);
        if (!stepActionRan) {
            stepActionRan = true;
            current.action().run();
            stepTick = 0;
        }

        stepTick++;
        if (stepTick >= current.waitTicks()) {
            if (current.fileName() != null) {
                pendingScreenshotName = current.fileName();
            } else {
                stepIdx++;
                stepActionRan = false;
            }
        }
    }

    @SubscribeEvent
    public static void onRenderTick(TickEvent.RenderTickEvent event) {
        if (!ENABLED || event.phase != TickEvent.Phase.END || pendingScreenshotName == null) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        String shotName = pendingScreenshotName;
        pendingScreenshotName = null;
        try {
            File outDir = new File(mc.gameDirectory, "screenshots/verify_showcase");
            if (!outDir.exists()) {
                outDir.mkdirs();
            }
            File outFile = new File(outDir, shotName);
            try (NativeImage img = Screenshot.takeScreenshot(mc.getMainRenderTarget())) {
                img.writeToFile(outFile);
            }
            LOGGER.info("[SAO-VERIFY] Saved screenshot -> {}", outFile.getAbsolutePath());
        } catch (Throwable t) {
            LOGGER.error("[SAO-VERIFY] Failed to save screenshot {}: {}", shotName, t.getMessage());
        }
        stepIdx++;
        stepActionRan = false;
    }

    private static void buildSequence(Minecraft mc) {
        STEPS.clear();

        // 0. World setup
        STEPS.add(new ShotStep(null, 25, () -> runOnServer(mc, (srv, sp) -> {
            srv.getCommands().performPrefixedCommand(sp.createCommandSourceStack(), "time set noon");
            srv.getCommands().performPrefixedCommand(sp.createCommandSourceStack(), "weather clear");
            srv.getCommands().performPrefixedCommand(sp.createCommandSourceStack(), "gamerule doDaylightCycle false");
            srv.getCommands().performPrefixedCommand(sp.createCommandSourceStack(), "gamerule doMobSpawning false");
            srv.getCommands().performPrefixedCommand(sp.createCommandSourceStack(), "sao_max");
            anchorX = sp.getX();
            anchorY = sp.getY();
            anchorZ = sp.getZ();
            resetPlayerPose(mc, sp, 0.0f, 6.0f);
            mc.options.hideGui = false;
            mc.options.setCameraType(CameraType.THIRD_PERSON_FRONT);
        })));

        // Stances 1..9 (100% real weapons from servermod_weapons + bare-handed Martial Arts)
        STEPS.add(new ShotStep("01_stance_one_handed.png", 14, () -> equipAndReset(mc, "servermod_weapons:elucidator", null, -12f)));
        STEPS.add(new ShotStep("02_stance_curved_sword.png", 14, () -> equipAndReset(mc, "servermod_weapons:isidoro_cutlass", null, -12f)));
        STEPS.add(new ShotStep("03_stance_battle_axe.png", 14, () -> equipAndReset(mc, "servermod_weapons:zodd_axe", null, -12f)));
        STEPS.add(new ShotStep("04_stance_greatsword.png", 14, () -> equipAndReset(mc, "servermod_weapons:great_sword", null, -14f)));
        STEPS.add(new ShotStep("05_stance_rapier.png", 14, () -> equipAndReset(mc, "servermod_weapons:shining_light", null, -16f)));
        STEPS.add(new ShotStep("06_stance_dagger.png", 14, () -> equipAndReset(mc, "servermod_weapons:silver_blade", null, -12f)));
        STEPS.add(new ShotStep("07_stance_martial_arts.png", 14, () -> {
            equipAndReset(mc, (Item) null, null, -12f);
            if (mc.player != null) {
                WeaponStanceManager.setBareHandStanceEnabled(mc.player.getId(), true);
                ModNetwork.sendToServer(new ToggleCombatStanceC2SPacket(true));
            }
        }));
        STEPS.add(new ShotStep("08_stance_katana_sheathed.png", 14, () -> {
            if (mc.player != null) {
                WeaponStanceManager.setBareHandStanceEnabled(mc.player.getId(), false);
                ModNetwork.sendToServer(new ToggleCombatStanceC2SPacket(false));
            }
            equipAndReset(mc, "servermod_weapons:katana", null, -24f);
        }));
        // Clear previous stance before entering Dual Blades so 0.40s X-cross opens cleanly from t = 0.0s
        STEPS.add(new ShotStep(null, 5, () -> equipAndReset(mc, (Item) null, null, 0f)));
        // Dual Blades 0.40s X-cross entry (capture peak at 5 ticks = ~3 ticks client render inside X-cross!) and settled stance
        STEPS.add(new ShotStep("09_stance_dual_blades_cross.png", 5, () ->
                equipAndReset(mc, "servermod_weapons:elucidator", "servermod_weapons:dark_repulser", 0f)));
        STEPS.add(new ShotStep("10_stance_dual_blades_idle.png", 14, () ->
                runOnServer(mc, (srv, sp) -> resetPlayerPose(mc, sp, -14f, 6.0f))));

        // Spawn dummy slightly off-center (+X) so hits connect and spawn shards without hiding the player
        STEPS.add(new ShotStep(null, 4, () -> runOnServer(mc, (srv, sp) -> spawnOrResetDummy(sp.serverLevel()))));

        // Signature Sword Skills using real servermod_weapons items
        STEPS.add(new ShotStep("11_skill_vorpal_strike.png", 8, () ->
                triggerSkill(mc, "servermod_weapons:elucidator", null, WeaponCategory.ONE_HANDED_SWORD, "vorpal_strike", 0f)));
        STEPS.add(new ShotStep(null, 18, () -> {}));

        STEPS.add(new ShotStep("12_skill_rapier_star_splash.png", 10, () ->
                triggerSkill(mc, "servermod_weapons:shining_light", null, WeaponCategory.RAPIER, "star_splash", -12f)));
        STEPS.add(new ShotStep(null, 24, () -> {}));

        STEPS.add(new ShotStep("13_skill_katana_flash_draw.png", 7, () ->
                triggerSkill(mc, "servermod_weapons:katana", null, WeaponCategory.KATANA, "flash_draw", -20f)));
        STEPS.add(new ShotStep(null, 18, () -> {}));

        STEPS.add(new ShotStep("14_skill_dual_premotion.png", 3, () ->
                triggerSkill(mc, "servermod_weapons:elucidator", "servermod_weapons:dark_repulser", WeaponCategory.DUAL_BLADES, "starburst_stream", -10f)));
        STEPS.add(new ShotStep("15_skill_starburst_stream.png", 26, () -> {}));
        STEPS.add(new ShotStep(null, 55, () -> {}));

        STEPS.add(new ShotStep("16_skill_the_eclipse_finisher.png", 68, () ->
                triggerSkill(mc, "servermod_weapons:elucidator", "servermod_weapons:dark_repulser", WeaponCategory.DUAL_BLADES, "the_eclipse", 0f)));
        STEPS.add(new ShotStep(null, 30, () -> {}));

        STEPS.add(new ShotStep("17_skill_cross_slash.png", 6, () ->
                triggerSkill(mc, "servermod_weapons:elucidator", "servermod_weapons:dark_repulser", WeaponCategory.DUAL_BLADES, "cross_slash", 0f)));
        STEPS.add(new ShotStep(null, 20, () -> {}));

        STEPS.add(new ShotStep("18_liberator_set_guard.png", 14, () -> {
            runOnServer(mc, (srv, sp) -> {
                if (targetDummy != null && targetDummy.isAlive()) {
                    targetDummy.discard();
                    targetDummy = null;
                }
            });
            equipAndReset(mc, "servermod_weapons:liberator", "servermod_weapons:liberator_shield", -14f);
        }));
    }

    private static void equipAndReset(Minecraft mc, String mainId, String offId, float yaw) {
        Item main = mainId != null ? ForgeRegistries.ITEMS.getValue(new ResourceLocation(mainId)) : null;
        Item off = offId != null ? ForgeRegistries.ITEMS.getValue(new ResourceLocation(offId)) : null;
        equipAndReset(mc, main, off, yaw);
    }

    private static void equipAndReset(Minecraft mc, Item main, Item off, float yaw) {
        runOnServer(mc, (srv, sp) -> {
            sp.setItemInHand(InteractionHand.MAIN_HAND, main != null ? new ItemStack(main) : ItemStack.EMPTY);
            sp.setItemInHand(InteractionHand.OFF_HAND, off != null ? new ItemStack(off) : ItemStack.EMPTY);
            resetPlayerPose(mc, sp, yaw, 6.0f);
        });
    }

    private static void triggerSkill(
            Minecraft mc,
            String mainId,
            String offId,
            WeaponCategory cat,
            String skillId,
            float yaw
    ) {
        Item main = mainId != null ? ForgeRegistries.ITEMS.getValue(new ResourceLocation(mainId)) : null;
        Item off = offId != null ? ForgeRegistries.ITEMS.getValue(new ResourceLocation(offId)) : null;
        triggerSkill(mc, main, off, cat, skillId, yaw);
    }

    private static void triggerSkill(
            Minecraft mc,
            Item main,
            Item off,
            WeaponCategory cat,
            String skillId,
            float yaw
    ) {
        runOnServer(mc, (srv, sp) -> {
            sp.setItemInHand(InteractionHand.MAIN_HAND, main != null ? new ItemStack(main) : ItemStack.EMPTY);
            sp.setItemInHand(InteractionHand.OFF_HAND, off != null ? new ItemStack(off) : ItemStack.EMPTY);
            resetPlayerPose(mc, sp, yaw, 6.0f);
            spawnOrResetDummy(sp.serverLevel());
            List<SwordSkill> list = SwordSkillRegistry.getSkillsForCategory(cat);
            int idx = 0;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).id().equals(skillId)) {
                    idx = i;
                    break;
                }
            }
            final int finalIdx = idx;
            sp.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
                data.maximizeAll();
                data.setSelectedSkillIndex(cat, finalIdx);
                PlayerSkillsCapability.syncToClient(sp);
            });
            SkillExecutionManager.tryExecuteActiveSkill(sp);
        });
    }

    private static void resetPlayerPose(Minecraft mc, ServerPlayer sp, float yaw, float pitch) {
        sp.setDeltaMovement(0, 0, 0);
        sp.teleportTo(anchorX, anchorY, anchorZ);
        sp.setYRot(yaw);
        sp.setYHeadRot(yaw);
        sp.setYBodyRot(yaw);
        sp.setXRot(pitch);
        sp.hurtMarked = true;
        mc.execute(() -> mc.gui.getChat().clearMessages(true));
        if (mc.player != null) {
            mc.player.setYRot(yaw);
            mc.player.yHeadRot = yaw;
            mc.player.yBodyRot = yaw;
            mc.player.setXRot(pitch);
        }
    }

    private static void spawnOrResetDummy(ServerLevel level) {
        if (targetDummy == null || !targetDummy.isAlive()) {
            targetDummy = EntityType.HUSK.create(level);
            if (targetDummy != null) {
                targetDummy.setNoAi(true);
                targetDummy.setSilent(true);
                if (targetDummy.getAttribute(Attributes.MAX_HEALTH) != null) {
                    targetDummy.getAttribute(Attributes.MAX_HEALTH).setBaseValue(2048.0);
                }
                targetDummy.setHealth(2048.0f);
                level.addFreshEntity(targetDummy);
            }
        }
        if (targetDummy != null) {
            targetDummy.setHealth(2048.0f);
            targetDummy.setDeltaMovement(0, 0, 0);
            targetDummy.setPos(anchorX + 0.95, anchorY, anchorZ + 2.05);
        }
    }

    @FunctionalInterface
    private interface ServerAction {
        void run(MinecraftServer server, ServerPlayer player);
    }

    private static void runOnServer(Minecraft mc, ServerAction action) {
        MinecraftServer srv = mc.getSingleplayerServer();
        if (srv == null || mc.player == null) {
            return;
        }
        srv.execute(() -> {
            ServerPlayer sp = srv.getPlayerList().getPlayer(mc.player.getUUID());
            if (sp != null) {
                action.run(srv, sp);
            }
        });
    }
}
