package com.creativesquad5.mod;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

/** Botao que troca o texto quando o mouse esta em cima (ou foco por teclado). */
public class CsButton extends Button.Plain {

    // CS (negrito, #edad36) + " - Entrar na Creative Squad 5" (amarelo)
    private static final Component NORMAL = Component.literal("CS")
            .withStyle(Style.EMPTY.withBold(true).withColor(0xEDAD36))
            .append(Component.literal(" - Entrar na Creative Squad 5").withStyle(ChatFormatting.YELLOW));

    // glifos "bugados" (obfuscated) + PROTEJA SEU BIOMA em vermelho escuro
    private static final Component HOVER = Component.literal("iii ")
            .withStyle(ChatFormatting.DARK_RED, ChatFormatting.OBFUSCATED)
            .append(Component.literal("PROTEJA SEU BIOMA").withStyle(ChatFormatting.DARK_RED))
            .append(Component.literal(" iii").withStyle(ChatFormatting.DARK_RED, ChatFormatting.OBFUSCATED));

    public CsButton(int x, int y, int width, int height, OnPress onPress) {
        super(x, y, width, height, NORMAL, onPress, DEFAULT_NARRATION);
    }

    @Override
    public Component getMessage() {
        return this.isHoveredOrFocused() ? HOVER : NORMAL;
    }
}
