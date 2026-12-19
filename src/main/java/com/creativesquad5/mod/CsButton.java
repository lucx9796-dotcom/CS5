package com.creativesquad5.mod;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

/** Botao que troca o texto quando o mouse esta em cima (ou foco por teclado). */
public class CsButton extends Button.Plain {

    // Raiz vazia: o estilo de cada pedaco NAO vaza para os outros (append herda o estilo do pai)
    // "CS" em negrito (#edad36) + " - Entrar na Creative Squad 5" amarelo, SEM negrito
    private static final Component NORMAL = Component.empty()
            .append(Component.literal("CS").withStyle(Style.EMPTY.withBold(true).withColor(0xEDAD36)))
            .append(Component.literal(" - Entrar na Creative Squad 5").withStyle(ChatFormatting.YELLOW));

    // 2 glifos "bugados" de cada lado, e PROTEJA SEU BIOMA normal no meio (vermelho escuro)
    private static final Component HOVER = Component.empty()
            .append(Component.literal("ii").withStyle(ChatFormatting.DARK_RED, ChatFormatting.OBFUSCATED))
            .append(Component.literal(" PROTEJA SEU BIOMA ").withStyle(ChatFormatting.DARK_RED))
            .append(Component.literal("ii").withStyle(ChatFormatting.DARK_RED, ChatFormatting.OBFUSCATED));

    public CsButton(int x, int y, int width, int height, OnPress onPress) {
        super(x, y, width, height, NORMAL, onPress, DEFAULT_NARRATION);
    }

    @Override
    public Component getMessage() {
        return this.isHoveredOrFocused() ? HOVER : NORMAL;
    }
}
