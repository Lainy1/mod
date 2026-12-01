package net.lainy.servermod_skills.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.lainy.servermod_skills.capability.PlayerSkillsCapability;
import net.lainy.servermod_skills.capability.PlayerSkillsData;
import net.lainy.servermod_skills.rpg.PassiveAttributeHandler;
import net.lainy.servermod_skills.weapon.WeaponCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Temporary testing commands for servermod_skills:
 *  - /sao_max (or /servermod_skills maxall): grants MAX mastery (Lv.100) for every weapon class,
 *    maxes out every Skill Tree node, and clears all cooldowns.
 *  - /sao_reset (or /servermod_skills reset): resets mastery and skill tree back to Lv.1.
 *  - /servermod_skills setmastery <category> <level>: sets mastery for one weapon class.
 */
public final class ModCommands {
    private ModCommands() {
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        dispatcher.register(Commands.literal("servermod_skills")
                .requires(source -> source.hasPermission(0))
                .then(Commands.literal("maxall").executes(ModCommands::executeMaxAll))
                .then(Commands.literal("reset").executes(ModCommands::executeReset))
                .then(Commands.literal("setmastery")
                        .then(Commands.argument("category", StringArgumentType.word())
                                .then(Commands.argument("level", IntegerArgumentType.integer(1, PlayerSkillsData.MAX_MASTERY_LEVEL))
                                        .executes(ModCommands::executeSetMastery))))
        );

        // Short temporary aliases for quick in-game testing
        dispatcher.register(Commands.literal("sao_max")
                .requires(source -> source.hasPermission(0))
                .executes(ModCommands::executeMaxAll)
        );

        dispatcher.register(Commands.literal("sao_reset")
                .requires(source -> source.hasPermission(0))
                .executes(ModCommands::executeReset)
        );
    }

    private static int executeMaxAll(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        ServerPlayer player = ctx.getSource().getPlayerOrException();
        player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
            data.maximizeAll();
            PassiveAttributeHandler.applyPassiveModifiers(player);
            PlayerSkillsCapability.syncToClient(player);
        });
        player.serverLevel().playSound(null, player.blockPosition(),
                SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 1.0f, 1.25f);
        ctx.getSource().sendSuccess(
                () -> Component.translatable("message.servermod_skills.command_maxall").withStyle(ChatFormatting.AQUA),
                false
        );
        return 1;
    }

    private static int executeReset(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        ServerPlayer player = ctx.getSource().getPlayerOrException();
        player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
            data.resetAll();
            PassiveAttributeHandler.applyPassiveModifiers(player);
            PlayerSkillsCapability.syncToClient(player);
        });
        ctx.getSource().sendSuccess(
                () -> Component.translatable("message.servermod_skills.command_reset").withStyle(ChatFormatting.YELLOW),
                false
        );
        return 1;
    }

    private static int executeSetMastery(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        ServerPlayer player = ctx.getSource().getPlayerOrException();
        String categoryId = StringArgumentType.getString(ctx, "category");
        int level = IntegerArgumentType.getInteger(ctx, "level");

        WeaponCategory matched = null;
        for (WeaponCategory cat : WeaponCategory.values()) {
            if (cat.getId().equalsIgnoreCase(categoryId)) {
                matched = cat;
                break;
            }
        }
        if (matched == null) {
            ctx.getSource().sendFailure(Component.translatable("message.servermod_skills.command_unknown_category", categoryId));
            return 0;
        }

        final WeaponCategory finalCat = matched;
        player.getCapability(PlayerSkillsCapability.PLAYER_SKILLS).ifPresent(data -> {
            data.setMasteryLevel(finalCat, level);
            PlayerSkillsCapability.syncToClient(player);
        });
        ctx.getSource().sendSuccess(
                () -> Component.translatable("message.servermod_skills.command_setmastery",
                        finalCat.getDisplayName(), level).withStyle(ChatFormatting.GOLD),
                false
        );
        return 1;
    }
}
