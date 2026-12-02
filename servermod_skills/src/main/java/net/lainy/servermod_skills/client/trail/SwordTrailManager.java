package net.lainy.servermod_skills.client.trail;

import net.lainy.servermod_skills.client.anim.CharacterPose;
import net.lainy.servermod_skills.client.anim.PlayerAnimationManager;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.*;

/**
 * Records high-frequency 3D world-space sword blade segments (hilt -> tip)
 * from the active SAO Sword Skill kinematics so rendered Slash Trails follow
 * the exact trajectory of the sword in both single and dual-wielding styles.
 */
@OnlyIn(Dist.CLIENT)
public final class SwordTrailManager {
    /** Lifetime of each trail ribbon sample in nanoseconds (~520 ms for rich multi-hit anime arcs). */
    public static final long TRAIL_LIFETIME_NANOS = 520_000_000L;
    private static final int MAX_NODES_PER_STROKE = 64;
    private static final double MIN_TIP_MOVE_SQ = 0.0014;

    public record TrailNode(
            Vec3 base,
            Vec3 tip,
            long createdNanos,
            float r,
            float g,
            float b,
            boolean finalStrike
    ) {}

    public static final class TrailStroke {
        final List<TrailNode> nodes = new ArrayList<>(32);
        boolean closed = false;
    }

    private record HandKey(int entityId, boolean offHand) {}

    private static final Map<HandKey, Deque<TrailStroke>> ACTIVE_STROKES = new HashMap<>();
    private static final Set<HandKey> WAS_DRAWING = new HashSet<>();
    private static final Map<HandKey, Float> LAST_ELAPSED_TICKS = new HashMap<>();

    private SwordTrailManager() {
    }

    public static void samplePlayerTrails(AbstractClientPlayer player, float partialTick) {
        int entityId = player.getId();
        PlayerAnimationManager.ActivePlayerAnim anim = PlayerAnimationManager.getActiveAnim(entityId);
        CharacterPose.SampledPose sampled = PlayerAnimationManager.sampleCurrentPose(entityId, partialTick);

        HandKey mainKey = new HandKey(entityId, false);
        HandKey offKey = new HandKey(entityId, true);

        if (anim == null || sampled == null || sampled.blendWeight() <= 0.05f) {
            closeStroke(mainKey);
            closeStroke(offKey);
            return;
        }

        int colorHex = anim.trailColorHex();
        float r = ((colorHex >> 16) & 0xFF) / 255.0f;
        float g = ((colorHex >> 8) & 0xFF) / 255.0f;
        float b = (colorHex & 0xFF) / 255.0f;

        // Use secondaryColorHex when provided (e.g. Dark Repulser #40FFF2 vs Elucidator #00A2FF)
        float offR;
        float offG;
        float offB;
        if (anim.secondaryColorHex() != 0xFFFFFF && anim.secondaryColorHex() != colorHex) {
            int sec = anim.secondaryColorHex();
            offR = ((sec >> 16) & 0xFF) / 255.0f;
            offG = ((sec >> 8) & 0xFF) / 255.0f;
            offB = (sec & 0xFF) / 255.0f;
        } else {
            offR = Mth.clamp(r * 0.65f + 0.12f, 0f, 1f);
            offG = Mth.clamp(g * 0.92f + 0.14f, 0f, 1f);
            offB = Mth.clamp(b * 0.95f + 0.22f, 0f, 1f);
        }

        if (sampled.mainTrailActive()) {
            recordHandNode(player, sampled, anim, partialTick, false, mainKey, r, g, b);
        } else {
            closeStroke(mainKey);
        }

        if (anim.dualWielding() && sampled.offTrailActive()) {
            recordHandNode(player, sampled, anim, partialTick, true, offKey, offR, offG, offB);
        } else {
            closeStroke(offKey);
        }
    }

    private static void recordHandNode(
            AbstractClientPlayer player,
            CharacterPose.SampledPose sampled,
            PlayerAnimationManager.ActivePlayerAnim anim,
            float partialTick,
            boolean offHand,
            HandKey key,
            float r, float g, float b
    ) {
        boolean isThrust = (anim.animationId().startsWith("rapier_") && !"rapier_folium".equals(anim.animationId()))
                || "dagger_rapid_bite".equals(anim.animationId())
                || "dual_crimson_splash".equals(anim.animationId())
                || "martial_flash_strike".equals(anim.animationId())
                || "martial_embracer".equals(anim.animationId())
                || "thrust_linear".equals(anim.animationId())
                || "vorpal_strike".equals(anim.animationId())
                || "one_hand_vorpal_strike".equals(anim.animationId())
                || "one_hand_rage_spike".equals(anim.animationId());
        boolean kickingLeg = !offHand && ("martial_suigetsu".equals(anim.animationId())
                || "martial_moon_wheel".equals(anim.animationId())
                || "martial_gengetsu".equals(anim.animationId()));

        float elapsedTicks = (player.level().getGameTime() - anim.startGameTick()) + partialTick;
        Deque<TrailStroke> strokes = ACTIVE_STROKES.computeIfAbsent(key, k -> new ArrayDeque<>());
        boolean openingStroke = !WAS_DRAWING.contains(key) || strokes.isEmpty() || strokes.peekLast().closed;
        TrailStroke current;
        if (openingStroke) {
            current = new TrailStroke();
            strokes.addLast(current);
            while (strokes.size() > 8) {
                strokes.pollFirst();
            }
            WAS_DRAWING.add(key);
        } else {
            current = strokes.peekLast();
        }

        // Sub-sample rapid strikes so fast swings (<1.5 ticks) and lower FPS still emit curved Catmull-Rom arcs
        long nowNanos = System.nanoTime();
        Float prevElapsedObj = openingStroke ? null : LAST_ELAPSED_TICKS.get(key);
        float startElapsed = prevElapsedObj != null
                ? Math.max(0f, prevElapsedObj)
                : Math.max(0f, elapsedTicks - 0.85f);
        float dtTicks = elapsedTicks - startElapsed;
        int subSteps = (openingStroke || dtTicks > 0.25f) ? Mth.clamp((int) Math.ceil(dtTicks / 0.22f), 2, 5) : 1;

        for (int s = 1; s <= subSteps; s++) {
            float sampleElapsed = (s == subSteps) ? elapsedTicks : Mth.lerp((float) s / (float) subSteps, startElapsed, elapsedTicks);
            CharacterPose.SampledPose subPose = (s == subSteps)
                    ? sampled
                    : PlayerAnimationManager.samplePoseAt(anim, sampleElapsed);
            if (subPose == null || subPose.blendWeight() <= 0.05f) {
                continue;
            }
            boolean subActive = offHand ? subPose.offTrailActive() : subPose.mainTrailActive();
            if (s < subSteps && !subActive && !openingStroke) {
                continue;
            }
            float subPartial = partialTick - (elapsedTicks - sampleElapsed);
            Vec3[] bladeSeg = computeWorldBladeSegment(
                    player, subPose, anim, subPartial, offHand,
                    anim.bladeLength(), isThrust, kickingLeg
            );
            Vec3 base = bladeSeg[0];
            Vec3 tip = bladeSeg[1];

            if (!current.nodes.isEmpty()) {
                TrailNode prev = current.nodes.get(current.nodes.size() - 1);
                if (prev.tip().distanceToSqr(tip) < MIN_TIP_MOVE_SQ) {
                    continue;
                }
            }
            long sampleNanos = nowNanos - Math.round((elapsedTicks - sampleElapsed) * 50_000_000.0);
            current.nodes.add(new TrailNode(base, tip, sampleNanos, r, g, b, subPose.isFinalStrike()));
            if (current.nodes.size() > MAX_NODES_PER_STROKE) {
                current.nodes.remove(0);
            }
        }
        LAST_ELAPSED_TICKS.put(key, elapsedTicks);
    }

    private static void closeStroke(HandKey key) {
        WAS_DRAWING.remove(key);
        LAST_ELAPSED_TICKS.remove(key);
        Deque<TrailStroke> strokes = ACTIVE_STROKES.get(key);
        if (strokes != null && !strokes.isEmpty()) {
            strokes.peekLast().closed = true;
        }
    }

    /**
     * Exact forward kinematics matching HumanoidModel + PlayerBodyRenderHandler:
     * transforms the held weapon's hilt and tip from arm-local coordinates into world space.
     */
    public static Vec3[] computeWorldBladeSegment(
            AbstractClientPlayer player,
            CharacterPose pose,
            float blendWeight,
            float partialTick,
            boolean offHand,
            float bladeLength,
            boolean rapierThrust
    ) {
        return computeWorldBladeSegment(player, pose, blendWeight, partialTick, offHand, bladeLength, rapierThrust, false);
    }

    public static Vec3[] computeWorldBladeSegment(
            AbstractClientPlayer player,
            CharacterPose pose,
            float blendWeight,
            float partialTick,
            boolean offHand,
            float bladeLength,
            boolean rapierThrust,
            boolean kickingLeg
    ) {
        return computeWorldBladeSegment(player, null, null, pose, blendWeight, partialTick, offHand, bladeLength, rapierThrust, kickingLeg);
    }

    public static Vec3[] computeWorldBladeSegment(
            AbstractClientPlayer player,
            CharacterPose.SampledPose sampled,
            PlayerAnimationManager.ActivePlayerAnim activeAnim,
            float partialTick,
            boolean offHand,
            float bladeLength,
            boolean rapierThrust,
            boolean kickingLeg
    ) {
        return computeWorldBladeSegment(player, sampled, activeAnim, sampled.pose(), sampled.blendWeight(), partialTick, offHand, bladeLength, rapierThrust, kickingLeg);
    }

    private static Vec3[] computeWorldBladeSegment(
            AbstractClientPlayer player,
            CharacterPose.SampledPose sampled,
            PlayerAnimationManager.ActivePlayerAnim activeAnimArg,
            CharacterPose pose,
            float blendWeight,
            float partialTick,
            boolean offHand,
            float bladeLength,
            boolean rapierThrust,
            boolean kickingLeg
    ) {
        double px = Mth.lerp(partialTick, player.xo, player.getX());
        double py = Mth.lerp(partialTick, player.yo, player.getY()) + pose.verticalLift() * blendWeight;
        double pz = Mth.lerp(partialTick, player.zo, player.getZ());

        float bodyYaw = Mth.rotLerp(partialTick, player.yBodyRotO, player.yBodyRot);
        PlayerAnimationManager.ActivePlayerAnim activeAnim = activeAnimArg != null
                ? activeAnimArg
                : PlayerAnimationManager.getActiveAnim(player.getId());
        boolean mirror = player.getMainArm() == net.minecraft.world.entity.HumanoidArm.LEFT
                && (activeAnim == null || !activeAnim.dualWielding());
        float rawSpin = mirror ? -pose.bodySpinDeg() : pose.bodySpinDeg();
        float nearestFullTurn = Math.round(rawSpin / 360.0f) * 360.0f;
        float spin = Mth.lerp(blendWeight, nearestFullTurn, rawSpin);
        // PlayerBodyRenderHandler adds +spin before setupRotations(180 - bodyYaw), so effective yaw is (bodyYaw - spin)
        float totalYawRad = (float) Math.toRadians(bodyYaw - spin);

        float leanRad = (float) Math.toRadians(pose.bodyLeanDeg() * blendWeight);

        if (kickingLeg) {
            float legX = pose.rightLegX() * blendWeight;
            float legY = (mirror ? -pose.rightLegY() : pose.rightLegY()) * blendWeight;
            float legZ = (mirror ? -pose.rightLegZ() : pose.rightLegZ()) * blendWeight;
            float sideSign = mirror ? 1.0f : -1.0f;
            float[] kneeSeg = rotateXYZ(0.0f, 0.34f, 0.0f, legX, legY, legZ);
            float[] footSeg = rotateXYZ(0.0f, 0.78f + bladeLength * 0.45f, 0.0f, legX, legY, legZ);
            Vec3 worldKnee = modelToWorld(0.12f * sideSign + kneeSeg[0], 0.75f + kneeSeg[1], kneeSeg[2], px, py, pz, totalYawRad, leanRad);
            Vec3 worldFoot = modelToWorld(0.12f * sideSign + footSeg[0], 0.75f + footSeg[1], footSeg[2], px, py, pz, totalYawRad, leanRad);
            return new Vec3[]{worldKnee, worldFoot};
        }

        boolean useLeftPose = mirror != offHand;
        float armX = (offHand ? pose.leftArmX() : pose.rightArmX()) * blendWeight;
        float armY = (mirror ? -(offHand ? pose.leftArmY() : pose.rightArmY()) : (offHand ? pose.leftArmY() : pose.rightArmY())) * blendWeight;
        float armZ = (mirror ? -(offHand ? pose.leftArmZ() : pose.rightArmZ()) : (offHand ? pose.leftArmZ() : pose.rightArmZ())) * blendWeight;

        // Include dynamic elbow flexion from PlayerSkillAnimRegistry.resolveExecutionBends
        float elbowBendRad = 0.0f;
        if (activeAnim != null) {
            net.lainy.servermod_skills.client.anim.WeaponStanceRegistry.LimbBends bends =
                    net.lainy.servermod_skills.client.anim.PlayerSkillAnimRegistry.resolveExecutionBends(
                            activeAnim.animationId(), activeAnim.stanceCategory());
            float elbowDeg = offHand ? bends.leftElbowDeg() : bends.rightElbowDeg();
            elbowBendRad = (float) Math.toRadians(elbowDeg) * blendWeight;
        }
        float armXEff = armX + elbowBendRad;

        // Resolve active ItemTransform rotation matching ItemInHandLayerMixin
        float itemRotXDeg = 0.0f;
        float itemRotYDeg = 0.0f;
        float itemRotZDeg = 0.0f;
        if (!offHand && activeAnim != null) {
            net.lainy.servermod_skills.weapon.WeaponCategory cat = activeAnim.stanceCategory() != null
                    ? activeAnim.stanceCategory()
                    : net.lainy.servermod_skills.weapon.WeaponCategory.resolveActiveCategory(player);
            net.lainy.servermod_skills.client.anim.WeaponStanceRegistry.WeaponStance st =
                    cat != null ? net.lainy.servermod_skills.client.anim.WeaponStanceRegistry.get(cat) : null;
            if (rapierThrust && st != null) {
                net.lainy.servermod_skills.client.anim.WeaponStanceRegistry.ItemTransform thrustItem =
                        switch (activeAnim.animationId()) {
                            case "dagger_rapid_bite", "one_hand_vorpal_strike", "vorpal_strike",
                                    "one_hand_rage_spike", "thrust_linear", "dual_crimson_splash" ->
                                    new net.lainy.servermod_skills.client.anim.WeaponStanceRegistry.ItemTransform(0.0f, 0.02f, -0.05f, -76f, 4f, 0f);
                            default -> st.mainHandItem();
                        };
                itemRotXDeg = thrustItem.rotXDeg();
                itemRotYDeg = thrustItem.rotYDeg();
                itemRotZDeg = thrustItem.rotZDeg();
            }
        }

        // Exact handheld blade direction in hand-local space:
        // theta = 10° - itemRotXDeg (0° = forward -Z, -90° = up -Y, +90° = down +Y)
        float thetaBase = (float) Math.toRadians(10.0f - itemRotXDeg);
        float[] bladeDir = rotateXYZ(
                0.0f,
                Mth.sin(thetaBase),
                -Mth.cos(thetaBase),
                0.0f,
                (float) Math.toRadians(-itemRotYDeg * (useLeftPose ? -1f : 1f)),
                (float) Math.toRadians(-itemRotZDeg * (useLeftPose ? -1f : 1f))
        );

        float hiltY = 0.58f;
        float hiltZ = -0.06f;
        float[] hiltArm = rotateXYZ(0.0f, hiltY, hiltZ, armXEff, armY, armZ);
        float[] tipArm = rotateXYZ(
                bladeDir[0] * bladeLength,
                hiltY + bladeDir[1] * bladeLength,
                hiltZ + bladeDir[2] * bladeLength,
                armXEff, armY, armZ
        );

        // Shoulder pivot in Minecraft model coordinates (+X = player left, +Y = down from 1.501, -Z = forward)
        float shoulderX = useLeftPose ? 0.34f : -0.34f;
        float bodyXRad = pose.bodyX() * blendWeight;
        float bodyYRad = (mirror ? -pose.bodyY() : pose.bodyY()) * blendWeight;
        float shoulderY = 0.14f + 0.61f * (1.0f - Mth.cos(bodyXRad));
        float shoulderZ = -0.61f * Mth.sin(bodyXRad);

        float cosBY = Mth.cos(bodyYRad);
        float sinBY = Mth.sin(bodyYRad);
        float twistedSX = shoulderX * cosBY + shoulderZ * sinBY;
        float twistedSZ = -shoulderX * sinBY + shoulderZ * cosBY;

        // Rotate arm vectors by torso twist (bodyY) so blade trail follows torso rotation
        float[] hiltBody = rotateXYZ(hiltArm[0], hiltArm[1], hiltArm[2], 0.0f, bodyYRad, 0.0f);
        float[] tipBody = rotateXYZ(tipArm[0], tipArm[1], tipArm[2], 0.0f, bodyYRad, 0.0f);

        Vec3 worldBase = modelToWorld(
                twistedSX + hiltBody[0], shoulderY + hiltBody[1], twistedSZ + hiltBody[2],
                px, py, pz, totalYawRad, leanRad
        );
        Vec3 worldTip = modelToWorld(
                twistedSX + tipBody[0], shoulderY + tipBody[1], twistedSZ + tipBody[2],
                px, py, pz, totalYawRad, leanRad
        );
        return new Vec3[]{worldBase, worldTip};
    }

    /** Applies rotations in Minecraft ModelPart order: X -> Y -> Z (Rz * Ry * Rx * v). */
    private static float[] rotateXYZ(float x, float y, float z, float rx, float ry, float rz) {
        // Rotate around X
        float cx = Mth.cos(rx), sx = Mth.sin(rx);
        float y1 = y * cx - z * sx;
        float z1 = y * sx + z * cx;
        float x1 = x;

        // Rotate around Y
        float cy = Mth.cos(ry), sy = Mth.sin(ry);
        float x2 = x1 * cy + z1 * sy;
        float z2 = -x1 * sy + z1 * cy;
        float y2 = y1;

        // Rotate around Z
        float cz = Mth.cos(rz), sz = Mth.sin(rz);
        float x3 = x2 * cz - y2 * sz;
        float y3 = x2 * sz + y2 * cz;
        return new float[]{x3, y3, z2};
    }

    private static Vec3 modelToWorld(
            float mx, float my, float mz,
            double px, double py, double pz,
            float yawRad, float leanRad
    ) {
        float rightLocal = -mx;
        float upLocal = 1.501f - my;
        float forwardLocal = -mz;

        // Apply forward body lean around hip height (0.75 blocks)
        float cosL = Mth.cos(leanRad);
        float sinL = Mth.sin(leanRad);
        float dy = upLocal - 0.75f;
        float leanedForward = forwardLocal * cosL + dy * sinL;
        float leanedUp = 0.75f + dy * cosL - forwardLocal * sinL;

        // World basis vectors from Minecraft yaw (0 = South +Z, 90 = West -X)
        float fx = -Mth.sin(yawRad);
        float fz = Mth.cos(yawRad);
        float rx = -Mth.cos(yawRad);
        float rz = -Mth.sin(yawRad);

        double wx = px + rightLocal * rx + leanedForward * fx;
        double wy = py + leanedUp;
        double wz = pz + rightLocal * rz + leanedForward * fz;
        return new Vec3(wx, wy, wz);
    }

    public static List<TrailStroke> collectActiveStrokesAndPrune(long nowNanos) {
        List<TrailStroke> result = new ArrayList<>();
        Iterator<Map.Entry<HandKey, Deque<TrailStroke>>> mapIt = ACTIVE_STROKES.entrySet().iterator();
        while (mapIt.hasNext()) {
            Deque<TrailStroke> strokes = mapIt.next().getValue();
            Iterator<TrailStroke> strokeIt = strokes.iterator();
            while (strokeIt.hasNext()) {
                TrailStroke stroke = strokeIt.next();
                stroke.nodes.removeIf(node -> (nowNanos - node.createdNanos()) > TRAIL_LIFETIME_NANOS);
                if (stroke.nodes.size() >= 2) {
                    result.add(stroke);
                } else if (stroke.closed && stroke.nodes.isEmpty()) {
                    strokeIt.remove();
                }
            }
            if (strokes.isEmpty()) {
                mapIt.remove();
            }
        }
        return result;
    }

    public static void clearAll() {
        ACTIVE_STROKES.clear();
        WAS_DRAWING.clear();
        LAST_ELAPSED_TICKS.clear();
    }
}
