package test;
import static org.junit.jupiter.api.Assertions.*;

import model.EfeitoStatus;
import model.TipoEfeito;
import org.junit.jupiter.api.Test;

import model.Criatura;
import model.TipoElemental;

public class CriaturaTest {
    @Test
    void hpDaCriatura() {
        Criatura criatura = new Criatura("Dragão de Fogo", 100, 500, 50, 80, TipoElemental.FOGO);
        assertEquals(500, criatura.getHpAtual());
        assertEquals(500, criatura.getHpMax());
    }

    @Test
    void recebeDano() {
        Criatura criatura = new Criatura("Golem de Pedra", 50, 400, 100, 30, TipoElemental.TERRA);
        criatura.receberDano(50);
        assertEquals(350, criatura.getHpAtual());
    }

    @Test
    void cura() {
        Criatura criatura = new Criatura("Fada da Luz", 20, 150, 20, 90, TipoElemental.LUZ);
        criatura.receberDano(50);
        criatura.curar(30);
        assertEquals(130, criatura.getHpAtual());
    }

    @Test
    void danoComVantagem() {
        Criatura atacante = new Criatura("Espectro Sombrio", 80, 200, 40, 70, TipoElemental.TREVA);
        Criatura alvo = new Criatura("Elemental de Luz", 60, 180, 50, 60, TipoElemental.LUZ);

        double danoEsperado = (atacante.getAtk() - alvo.getDef()) * 1.5; // Multiplicador de 1.5 para TREVAS > LUZ
        atacante.atacar(alvo);

        assertEquals(alvo.getHpMax() - danoEsperado, alvo.getHpAtual(), 0.01);
    }
    @Test
    void deveAtualizarEfeitosChamandoTick() {
        Criatura criatura = new Criatura("Zumbi", 50, 100, 50, 10, TipoElemental.TREVA);

        // Criando um efeito de status real para testar a interação
        EfeitoStatus veneno = new EfeitoStatus("Veneno", 3, 10.0, TipoEfeito.DANO_POR_TURNO);

        // Aplicando o efeito na criatura
        criatura.aplicarEfeito(veneno);

        // Verificando se o HP é reduzido
        double hpInicial = criatura.getHpAtual();
        criatura.atualizarEfeitos();
        assertEquals(hpInicial - 10, criatura.getHpAtual());
    }

}

