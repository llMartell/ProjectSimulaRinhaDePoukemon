package test;

import static org.junit.jupiter.api.Assertions.*;

import model.*;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.TestMethodOrder;
import service.HabilidadeFactory;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class CriaturaTest {
    @Test
    void test01_hpDaCriatura() {
        Criatura criatura = new Criatura("Dragão de Fogo", 100, 500, 50, 80, TipoElemental.FOGO);
        assertEquals(500, criatura.getHpAtual());
        criatura.verificaHp();
    }

    @Test
    void test02_recebeDano() {
        System.out.println("----------------------------");
        Criatura criatura = new Criatura("Golem de Pedra", 50, 400, 100, 30, TipoElemental.TERRA);
        criatura.verificaHp();
        criatura.receberDano(50);
        assertEquals(350, criatura.getHpAtual());
        criatura.verificaHp();
    }

    @Test
    void test03_usarHabilidadeComEfeito() {
        System.out.println("---------------------------");
        Criatura atacante = new Criatura("Mago Sombrio", 100, 200, 40, 70, TipoElemental.TREVA);
        Criatura alvo = new Criatura("Besta da iluminação", 50, 300, 40, 60, TipoElemental.LUZ);

        Habilidade prisaoElemental = HabilidadeFactory.criarPrisaoElemental();

        atacante.usarHabilidade(prisaoElemental, alvo);
        double danoEsperado = 72.0;

        double hpAposAtaque = alvo.getHpMax() - danoEsperado;
        assertEquals(hpAposAtaque, alvo.getHpAtual(), 0.01, "O dano base da habilidade não foi aplicado corretamente.");
        assertTrue(alvo.estaImpedido(), "O efeito de impedimento de ação (congelamento) não foi aplicado.");

        // Simula a passagem do tempo para verificar a expiração
        alvo.atualizarEfeitos(); // 1º tick (duração = 1)
        alvo.atualizarEfeitos(); // 2º tick (duração = 0, efeito deve expirar)
        assertFalse(alvo.estaImpedido(), "O efeito não expirou após o número correto de turnos.");


    }
}

