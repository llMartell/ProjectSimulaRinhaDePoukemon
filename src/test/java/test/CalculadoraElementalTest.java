package test;

import model.Criatura;
import model.TipoElemental;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraElementalTest {
    @Test
    void test03_danoComVantagem() {
        System.out.println("----------------------------");
        Criatura atacante = new Criatura("Espectro Sombrio", 80, 200, 40, 70, TipoElemental.TREVA);
        Criatura alvo = new Criatura("Elemental de Luz", 60, 180, 50, 60, TipoElemental.LUZ);
        alvo.verificaHp();
        double danoEsperado = (atacante.getAtk() - alvo.getDef()) * 1.5; // Multiplicador de 1.5 para TREVAS > LUZ
        atacante.atacar(alvo);

        assertEquals(alvo.getHpMax() - danoEsperado, alvo.getHpAtual(), 0.01);
        alvo.verificaHp();
    }
}
