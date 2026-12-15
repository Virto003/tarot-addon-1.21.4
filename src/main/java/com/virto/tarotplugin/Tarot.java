package com.virto.tarotplugin;

import com.mojang.brigadier.Command;
import com.tom.cpm.api.IClientAPI;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;

import java.util.*;

public class Tarot implements ClientModInitializer {

    // Registro centralizado de cartas: 0 (Neutro), 1 (Bom), 2 (Ruim)
    private static final List<TarotCard> DECK = List.of(
            new TarotCard(0, "A Dualidade do Tolo",
                    "§7O caminho se divide diante de ti. Não há erro nem acerto, apenas a jornada. " +
                            "O equilíbrio reside em aceitar que cada fim é apenas um novo começo disfarçado."),

            new TarotCard(1, "O Guardião dos Segredos",
                    "§aAs estrelas se alinham a seu favor. Conhecimento oculto e fortuna protegem seus passos. " +
                            "O que era invisível agora ilumina sua trilha; colha os frutos da sua sabedoria."),

            new TarotCard(2, "Aquele que Espera",
                    "§cSombras se alongam onde a inércia reside. O tempo consome o que não se move. " +
                            "Cuidado para que a espera não se torne sua própria armadilha; o destino cobra seu preço.")
            // Futuras cartas podem ser adicionadas mantendo o padrão de IDs e cores (§7, §a, §c)
    );

    private record TarotCard(int id, String name, String description) {}

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal("tarot")
                    .executes(ctx -> executeDraw(ctx.getSource()))
            );
        });
    }
    private int executeDraw(FabricClientCommandSource source) {
        IClientAPI cpmApi = CPMAPI.getCpmApi();

        // Sorteio aleatório
        Random random = new Random();
        TarotCard drawnCard = DECK.get(random.nextInt(DECK.size()));

        // 1. Integração com CPM
        // Enviando o ID da carta sorteada para a animação "Carta"
        if (cpmApi != null) {
            cpmApi.playAnimation("Carta", drawnCard.id);
        }

        // 2. Feedback no Chat
        source.sendFeedback(Text.of("§8[§6Tarot§8] §fVocê sacou: §b" + drawnCard.name));
        source.sendFeedback(Text.of("§d§o\"" + drawnCard.description + "\""));

        return Command.SINGLE_SUCCESS;
    }
}