package net.lainy.servermod_skills.network;

import net.lainy.servermod_skills.capability.PlayerSkillsCapability;
import net.lainy.servermod_skills.skill.SwordSkill;
import net.lainy.servermod_skills.skill.SwordSkillRegistry;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.List;
import java.util.function.Supplier;

public class CycleSwordSkillC2SPacket {
    private final int direction;

    public CycleSwordSkillC2SPacket(int direction) {
        this.direction = direction;
    }

    public CycleSwordSkillC2SPacket(FriendlyByteBuf buf) {
        this.direction = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(direction);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player == null) {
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
            player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
                int nextIdx = Math.floorMod(data.getSelectedSkillIndex(category) + direction, skills.size());
                data.setSelectedSkillIndex(category, nextIdx);
                SwordSkill selected = skills.get(nextIdx);
                player.displayClientMessage(
                        Component.translatable("message.servermod_skills.skill_selected",
                                selected.getDisplayName(), selected.hitCount())
                                .withStyle(ChatFormatting.AQUA),
                        true
                );
                PlayerSkillsCapability.syncToClient(player);
            });
        });
        ctx.setPacketHandled(true);
        return true;
    }
}
