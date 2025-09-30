package test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;

import model.Criatura;
import model.TipoElemental;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import service.ItemFactory;
import model.Item;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class GerenciaItemTest {
    @Test
    void test01_inventarioEItemCura() {

        Criatura criatura = new Criatura("Pou Guerreiro", 100, 500, 50, 50, TipoElemental.TERRA);
        criatura.receberDano(50);
        Item pocao = ItemFactory.criarPocao();

        criatura.adicionarItem(pocao, 2);
        criatura.usarItem(pocao);


        assertEquals(475.0, criatura.getHpAtual(), 0.01, "Item: HP não foi restaurado em 25 pontos.");
    }

    @Test
    void test06_itemBuffDeAtaque() {
        // Verifica se o buff de item modifica o atributo da criatura
        System.out.println("----------------------------");
        Criatura criatura = new Criatura("Pou Berserker", 100, 500, 50, 50, TipoElemental.TERRA);
        double atkInicial = criatura.getAtk(); // 100.0

        Item elixirForca = ItemFactory.criarElixir(); // Buff de 20%
        criatura.adicionarItem(elixirForca, 1);

        criatura.usarItem(elixirForca);
        double atkEsperado = atkInicial * 1.20;

        assertEquals(atkEsperado, criatura.getAtk(), 0.01, "Buff: O ataque não foi ajustado em 20%.");
    }
}
