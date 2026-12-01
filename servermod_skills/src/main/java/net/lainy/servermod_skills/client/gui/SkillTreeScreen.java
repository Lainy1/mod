package net.lainy.servermod_skills.client.gui;

import net.lainy.servermod_skills.capability.PlayerSkillsData;
import net.lainy.servermod_skills.client.ClientSkillsCache;
import net.lainy.servermod_skills.network.ModNetwork;
import net.lainy.servermod_skills.network.UnlockSkillNodeC2SPacket;
import net.lainy.servermod_skills.skilltree.SkillTreeNode;
import net.lainy.servermod_skills.skilltree.SkillTreeRegistry;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.ArrayList;
import java.util.List;

/**
 * Interactive GUI screen (bound to K) showing all 9 Weapon Mastery levels
 * and the 12-node Passive Skill Tree with live upgrade actions.
 */
@OnlyIn(Dist.CLIENT)
public class SkillTreeScreen extends Screen {
    private boolean showingSkillTree = true;
    private final List<Button> nodeButtons = new ArrayList<>();

    public SkillTreeScreen() {
        super(Component.translatable("screen.servermod_skills.title"));
    }

    @Override
    protected void init() {
        super.init();
        populateWidgets();
    }

    private void populateWidgets() {
        this.clearWidgets();
        this.nodeButtons.clear();

        int left = (this.width - 360) / 2;
        int top = (this.height - 230) / 2;

        this.addRenderableWidget(Button.builder(
                Component.translatable("screen.servermod_skills.tab_tree"),
                btn -> {
                    showingSkillTree = true;
                    populateWidgets();
                }
        ).bounds(left + 12, top + 12, 110, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.translatable("screen.servermod_skills.tab_mastery"),
                btn -> {
                    showingSkillTree = false;
                    populateWidgets();
                }
        ).bounds(left + 128, top + 12, 120, 20).build());

        if (showingSkillTree) {
            PlayerSkillsData data = ClientSkillsCache.get();
            for (SkillTreeNode node : SkillTreeRegistry.getAllNodes()) {
                int bx = left + 16 + node.gridX() * 84;
                int by = top + 56 + node.gridY() * 52;
                int rank = data.getNodeRank(node.id());
                boolean canUnlock = data.canUnlockNode(node.id());

                Button nodeBtn = Button.builder(
                        Component.literal(node.getDisplayName().getString() + " " + rank + "/" + node.maxRank()),
                        btn -> {
                            ModNetwork.sendToServer(new UnlockSkillNodeC2SPacket(node.id()));
                            populateWidgets();
                        }
                ).bounds(bx, by, 78, 36).build();
                nodeBtn.active = canUnlock;
                this.addRenderableWidget(nodeBtn);
                this.nodeButtons.add(nodeBtn);
            }
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g);

        int panelW = 360;
        int panelH = 230;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        g.fill(left, top, left + panelW, top + panelH, 0xEE0B1120);
        g.renderOutline(left, top, panelW, panelH, 0xFF334155);

        PlayerSkillsData data = ClientSkillsCache.get();
        String spText = Component.translatable("screen.servermod_skills.skill_points", data.getSkillPoints()).getString();
        g.drawString(this.font, spText, left + panelW - this.font.width(spText) - 14, top + 18, 0xFF38BDF8, true);

        if (!showingSkillTree) {
            int rowY = top + 46;
            for (WeaponCategory category : WeaponCategory.values()) {
                int level = data.getMasteryLevel(category);
                int xp = data.getMasteryXp(category);
                int req = PlayerSkillsData.getXpRequiredForNextLevel(level);
                g.drawString(this.font, category.getDisplayName().getString(), left + 16, rowY, 0xFFF8FAFC, false);
                String lvStr = "Lv." + level + " (" + xp + "/" + req + ")";
                g.drawString(this.font, lvStr, left + 180, rowY, 0xFF94A3B8, false);

                int barX = left + 275;
                int barW = 70;
                int fillW = (int) (barW * Math.min(1.0f, (float) xp / Math.max(1, req)));
                g.fill(barX, rowY + 2, barX + barW, rowY + 8, 0xFF1E293B);
                g.fill(barX, rowY + 2, barX + fillW, rowY + 8, 0xFF38BDF8);
                rowY += 19;
            }
        } else {
            g.drawString(this.font,
                    String.format("SPD +%.0f%% | CRIT +%.0f%% | LIFESTEAL +%.0f%% | CDR -%.0f%%",
                            data.getAttackSpeedBonus() * 100.0,
                            data.getCritChanceBonus() * 100.0f,
                            data.getLifestealBonus() * 100.0f,
                            data.getCooldownReductionBonus() * 100.0f),
                    left + 16, top + panelH - 18, 0xFFCBD5E1, false);
        }

        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
