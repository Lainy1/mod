package net.lainy.servermod_skills.client;

import net.lainy.servermod_skills.ServerModSkills;
import net.lainy.servermod_skills.capability.PlayerSkillsData;
import net.lainy.servermod_skills.client.anim.CharacterPose;
import net.lainy.servermod_skills.client.anim.KatanaWaistLayer;
import net.lainy.servermod_skills.client.anim.MartialAuraLayer;
import net.lainy.servermod_skills.client.anim.PlayerAnimationManager;
import net.lainy.servermod_skills.client.anim.SaoAnimationPhase;
import net.lainy.servermod_skills.client.anim.WeaponStanceManager;
import net.lainy.servermod_skills.client.gui.SkillTreeScreen;
import net.lainy.servermod_skills.network.CycleSwordSkillC2SPacket;
import net.lainy.servermod_skills.network.ModNetwork;
import net.lainy.servermod_skills.network.ToggleCombatStanceC2SPacket;
import net.lainy.servermod_skills.network.UseSwordSkillC2SPacket;
import net.lainy.servermod_skills.particle.ModParticles;
import net.lainy.servermod_skills.particle.SaoSlashParticle;
import net.lainy.servermod_skills.particle.SlashParticleOptions;
import net.lainy.servermod_skills.skill.SwordSkill;
import net.lainy.servermod_skills.skill.SwordSkillRegistry;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.Input;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.MovementInputUpdateEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

public final class ClientEvents {
    private ClientEvents() {
    }

    @Mod.EventBusSubscriber(modid = ServerModSkills.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static final class ModBusEvents {
        @SubscribeEvent
        public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
            event.register(ModKeyBindings.USE_SKILL);
            event.register(ModKeyBindings.CYCLE_SKILL);
            event.register(ModKeyBindings.OPEN_SKILL_TREE);
            event.register(ModKeyBindings.TOGGLE_STANCE);
        }

        @SubscribeEvent
        public static void onRegisterParticles(RegisterParticleProvidersEvent event) {
            event.registerSpriteSet(ModParticles.SAO_SLASH_TRAIL.get(), SaoSlashParticle.Provider::new);
        }

        @SubscribeEvent
        public static void onRegisterOverlays(RegisterGuiOverlaysEvent event) {
            event.registerAboveAll("sao_skill_hud", SAO_HUD_OVERLAY);
        }

        @SubscribeEvent
        public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
            for (String skin : event.getSkins()) {
                PlayerRenderer renderer = event.getSkin(skin);
                if (renderer != null) {
                    renderer.addLayer(new KatanaWaistLayer(renderer));
                    renderer.addLayer(new MartialAuraLayer(renderer));
                }
            }
        }
    }

    @Mod.EventBusSubscriber(modid = ServerModSkills.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static final class ForgeBusEvents {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.START) {
                return;
            }
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null) {
                if (PlayerAnimationManager.isPlaying(mc.player.getId())) {
                    mc.player.swinging = false;
                    mc.player.swingTime = 0;
                    mc.player.attackAnim = 0.0F;
                    mc.player.oAttackAnim = 0.0F;
                }
                if (mc.level != null) {
                    emitStanceMotionParticles(mc);
                }
                if ((mc.player.tickCount & 63) == 0) {
                    WeaponStanceManager.pruneDisconnected();
                }
            }
        }

        private static void emitStanceMotionParticles(Minecraft mc) {
            for (Player player : mc.level.players()) {
                WeaponStanceManager.SampledStance sampled = WeaponStanceManager.peekStance(player, 0.5f);
                if (sampled == null) {
                    continue;
                }
                WeaponCategory cat = sampled.stance().category();
                float yawRad = player.yBodyRot * Mth.DEG_TO_RAD;
                double forwardX = -Mth.sin(yawRad);
                double forwardZ = Mth.cos(yawRad);
                double rightX = -Mth.cos(yawRad);
                double rightZ = -Mth.sin(yawRad);

                // Section 2.9: Thin aerodynamic particle trails from both swept-back blades during Kirito sprint
                if (cat == WeaponCategory.DUAL_BLADES && sampled.sprintWeight() > 0.45f && (player.tickCount & 1) == 0) {
                    double baseY = player.getY() + 0.78;
                    mc.level.addParticle(
                            new SlashParticleOptions(0.14f, 0.62f, 1.0f, 0.36f),
                            player.getX() + rightX * 0.46 - forwardX * 0.55,
                            baseY,
                            player.getZ() + rightZ * 0.46 - forwardZ * 0.55,
                            -forwardX * 0.04, 0.01, -forwardZ * 0.04
                    );
                    mc.level.addParticle(
                            new SlashParticleOptions(0.45f, 0.92f, 1.0f, 0.36f),
                            player.getX() - rightX * 0.46 - forwardX * 0.55,
                            baseY,
                            player.getZ() - rightZ * 0.46 - forwardZ * 0.55,
                            -forwardX * 0.04, 0.01, -forwardZ * 0.04
                    );
                }

                // Section 2.3: Rare dust/spark particles beneath Battle Axe head when turning in place
                if (cat == WeaponCategory.TWO_HANDED_BATTLE_AXE && sampled.walkWeight() < 0.25f) {
                    float yawDelta = Math.abs(Mth.wrapDegrees(player.yBodyRot - player.yBodyRotO));
                    if (yawDelta > 1.8f && (player.tickCount % 3) == 0 && mc.level.random.nextFloat() < 0.55f) {
                        double px = player.getX() + rightX * 0.42 + forwardX * 0.72;
                        double py = player.getY() + 0.06;
                        double pz = player.getZ() + rightZ * 0.42 + forwardZ * 0.72;
                        Vec3 vel = new Vec3((mc.level.random.nextDouble() - 0.5) * 0.04, 0.025, (mc.level.random.nextDouble() - 0.5) * 0.04);
                        mc.level.addParticle(ParticleTypes.SMOKE, px, py, pz, vel.x, vel.y, vel.z);
                        if (mc.level.random.nextFloat() < 0.45f) {
                            mc.level.addParticle(new SlashParticleOptions(1.0f, 0.55f, 0.16f, 0.26f), px, py + 0.03, pz, vel.x * 1.4, 0.04, vel.z * 1.4);
                        }
                    }
                }
            }
        }

        @SubscribeEvent
        public static void onAttackInput(InputEvent.InteractionKeyMappingTriggered event) {
            if (!event.isAttack()) {
                return;
            }
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.level == null || mc.screen != null
                    || mc.player.isSpectator() || mc.player.isUsingItem()) {
                return;
            }

            if (PlayerAnimationManager.isPlaying(mc.player.getId())) {
                event.setCanceled(true);
                event.setSwingHand(false);
                mc.player.swinging = false;
                mc.player.attackAnim = 0.0F;
                return;
            }

            WeaponCategory category = WeaponCategory.resolveActiveCategory(mc.player);
            if (category == null) {
                return;
            }
            if (category == WeaponCategory.MARTIAL_ARTS
                    && mc.player.getMainHandItem().isEmpty()
                    && !WeaponStanceManager.isBareHandStanceEnabled(mc.player.getId())) {
                return;
            }

            List<SwordSkill> skills = SwordSkillRegistry.getSkillsForCategory(category);
            if (skills.isEmpty()) {
                return;
            }

            PlayerSkillsData data = ClientSkillsCache.get();
            int idx = Math.floorMod(data.getSelectedSkillIndex(category), skills.size());
            SwordSkill active = skills.get(idx);
            if (data.getMasteryLevel(category) < active.requiredMasteryLevel()) {
                return;
            }
            if (data.isOnCooldown(active.id(), mc.level.getGameTime())) {
                return;
            }

            event.setCanceled(true);
            event.setSwingHand(false);
            mc.player.swinging = false;
            mc.player.swingTime = 0;
            mc.player.attackAnim = 0.0F;
            mc.player.oAttackAnim = 0.0F;
            ModNetwork.sendToServer(new UseSwordSkillC2SPacket());
        }

        @SubscribeEvent
        public static void onAttackEntity(AttackEntityEvent event) {
            if (event.getEntity().level().isClientSide
                    && PlayerAnimationManager.isPlaying(event.getEntity().getId())) {
                event.setCanceled(true);
            }
        }

        @SubscribeEvent
        public static void onMovementInputUpdate(MovementInputUpdateEvent event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || event.getEntity() != mc.player) {
                return;
            }
            CharacterPose.SampledPose sampled = PlayerAnimationManager.sampleCurrentPose(mc.player.getId(), 0.5f);
            if (sampled != null && (sampled.phase() == SaoAnimationPhase.PRE_MOTION
                    || sampled.phase() == SaoAnimationPhase.SKILL_EXECUTION)) {
                Input input = event.getInput();
                input.forwardImpulse = 0.0f;
                input.leftImpulse = 0.0f;
                input.up = false;
                input.down = false;
                input.left = false;
                input.right = false;
                input.jumping = false;
            }
        }

        @SubscribeEvent
        public static void onComputeCameraAngles(ViewportEvent.ComputeCameraAngles event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || !mc.options.getCameraType().isFirstPerson()) {
                return;
            }
            PlayerAnimationManager.ActivePlayerAnim anim = PlayerAnimationManager.getActiveAnim(mc.player.getId());
            CharacterPose.SampledPose sampled = PlayerAnimationManager.sampleCurrentPose(
                    mc.player.getId(), (float) event.getPartialTick()
            );
            if (anim != null && sampled != null && anim.dualWielding()
                    && sampled.phase() == SaoAnimationPhase.SKILL_EXECUTION) {
                float rollDeg = Mth.clamp(sampled.pose().bodyY() * 4.0f, -3.5f, 3.5f) * sampled.blendWeight();
                event.setRoll(event.getRoll() + rollDeg);
            }
        }

        @SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.screen != null) {
                return;
            }
            if (ModKeyBindings.USE_SKILL.consumeClick()) {
                ModNetwork.sendToServer(new UseSwordSkillC2SPacket());
                if (mc.player.getMainHandItem().isEmpty()) {
                    WeaponStanceManager.triggerBareHandCombatLinger(mc.player.getId());
                }
            }
            if (ModKeyBindings.CYCLE_SKILL.consumeClick()) {
                ModNetwork.sendToServer(new CycleSwordSkillC2SPacket(1));
            }
            if (ModKeyBindings.OPEN_SKILL_TREE.consumeClick()) {
                mc.setScreen(new SkillTreeScreen());
            }
            if (ModKeyBindings.TOGGLE_STANCE.consumeClick()) {
                boolean next = !WeaponStanceManager.isBareHandStanceEnabled(mc.player.getId());
                WeaponStanceManager.setBareHandStanceEnabled(mc.player.getId(), next);
                ModNetwork.sendToServer(new ToggleCombatStanceC2SPacket(next));
            }
        }
    }

    private static final IGuiOverlay SAO_HUD_OVERLAY = (gui, guiGraphics, partialTick, width, height) -> {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.options.hideGui) {
            return;
        }
        WeaponCategory category = WeaponCategory.resolveActiveCategory(player);
        if (category == null) {
            return;
        }
        List<SwordSkill> skills = SwordSkillRegistry.getSkillsForCategory(category);
        if (skills.isEmpty()) {
            return;
        }

        PlayerSkillsData data = ClientSkillsCache.get();
        int idx = Math.floorMod(data.getSelectedSkillIndex(category), skills.size());
        SwordSkill active = skills.get(idx);
        int mastery = data.getMasteryLevel(category);
        int xp = data.getMasteryXp(category);
        int xpReq = PlayerSkillsData.getXpRequiredForNextLevel(mastery);

        int x = 10;
        int y = height - 40;
        renderHudPanel(guiGraphics, mc, x, y, category, active, mastery, xp, xpReq);
    };

    private static void renderHudPanel(GuiGraphics g, Minecraft mc, int x, int y,
                                       WeaponCategory category, SwordSkill active,
                                       int mastery, int xp, int xpReq) {
        String headerText = category.getDisplayName().getString() + " Lv." + mastery;
        String skillText = active.getDisplayName().getString();
        String hitsText = active.defensive() ? "DEF" : (active.hitCount() + " HIT");

        int minContentWidth = Math.max(
                mc.font.width(headerText),
                mc.font.width(skillText) + mc.font.width(hitsText) + 10
        );
        int panelWidth = Math.max(134, Math.min(182, minContentWidth + 14));
        int panelHeight = 36;
        float hudScale = 0.82f;

        g.pose().pushPose();
        g.pose().translate(x, y, 0.0f);
        g.pose().scale(hudScale, hudScale, 1.0f);

        g.fill(0, 0, panelWidth, panelHeight, 0xBB0B1120);
        g.renderOutline(0, 0, panelWidth, panelHeight, 0xFF38BDF8);

        g.drawString(mc.font, headerText, 6, 4, 0xFF94A3B8, false);
        g.drawString(mc.font, skillText, 6, 15, 0xFFF8FAFC, true);
        g.drawString(mc.font, hitsText, panelWidth - mc.font.width(hitsText) - 6, 15, 0xFF38BDF8, false);

        // Compact Mastery XP bar
        int barW = panelWidth - 12;
        int fillW = (int) (barW * Math.min(1.0f, (float) xp / Math.max(1, xpReq)));
        g.fill(6, 28, 6 + barW, 31, 0xFF1E293B);
        g.fill(6, 28, 6 + fillW, 31, 0xFF38BDF8);

        g.pose().popPose();
    }
}
