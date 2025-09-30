package service;

import model.Item;
import model.TipoItem;

public class ItemFactory {
    public static Item criarPocao() {
        return new Item(
                "Poção de Cura",
                "Restaura 25 pontos de HP.",
                25.0,
                TipoItem.CURA
        );
    }

    public static Item criarElixir() {
        return new Item(
                "Elixir da Força",
                "Aumenta o ATK em 20% permanentemente (na batalha).",
                0.20, // 20%
                TipoItem.ATK_BUFF
        );
    }

    public static Item criarBotaLeve() {
        return new Item(
                "Bota Leve",
                "Aumenta a Velocidade em 10% permanentemente (na batalha).",
                0.10, // 10%
                TipoItem.VEL_BUFF
        );
    }
}
