package test;

import model.Criatura;
import model.EfeitoStatus;
import model.TipoEfeito;
import model.TipoElemental;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import service.GerenciadorEfeitos;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class GerenciadorEfeitoTest {
    @Test
    void test01_deveReceberEfeitoPorTick() {
        Criatura criatura = new Criatura("Pou Zumbi", 50, 100, 50, 10, TipoElemental.TREVA);

        EfeitoStatus veneno = new EfeitoStatus("Veneno", 3, 10.0, TipoEfeito.DANO_POR_TURNO);

        criatura.aplicarEfeito(veneno);

        double hpInicial = criatura.getHpAtual();
        criatura.atualizarEfeitos();
        assertEquals(hpInicial - 10, criatura.getHpAtual());
    }

    @Test
    void test02_deveImpedirAcao() {
        System.out.println("----------------------------");
        Criatura criatura = new Criatura("Pou Voador", 50, 100, 50, 10, TipoElemental.AR);

        EfeitoStatus impedimento = new EfeitoStatus("Impedimento", 3, 0, TipoEfeito.IMPEDIR_ACAO);
        criatura.aplicarEfeito(impedimento);
        criatura.atualizarEfeitos();
        assertTrue(criatura.estaImpedido(), "Está impedido");
    }

    @Test
    void test03_deveLimparEfeitos() {
        System.out.println("----------------------------");
        Criatura criatura = new Criatura("Pou Aquatico", 50, 100, 50, 10, TipoElemental.AGUA);
        EfeitoStatus impedimento = new EfeitoStatus("Impedimento", 3, 0, TipoEfeito.IMPEDIR_ACAO);
        criatura.aplicarEfeito(impedimento);
        criatura.removerEfeito(impedimento);
        assertFalse(criatura.estaImpedido(), "O efeito não foi removido corretamente.");
    }

    @Test
    void test04_efeitoExpirado() {
        System.out.println("----------------------------");
        Criatura criatura = new Criatura("Pou Fadinha", 50, 100, 50, 10, TipoElemental.LUZ);
        EfeitoStatus veneno = new EfeitoStatus("Veneno", 1, 10.0, TipoEfeito.DANO_POR_TURNO);
        criatura.aplicarEfeito(veneno);
        criatura.atualizarEfeitos();
    }

    @Test
    void test05_cura() {
        System.out.println("----------------------------");
        Criatura criatura = new Criatura("Pou da Luz", 20, 150, 20, 90, TipoElemental.LUZ);
        criatura.verificaHp();
        criatura.receberDano(50);
        criatura.verificaHp();
        criatura.curar(30);
        criatura.verificaHp();
        assertEquals(130, criatura.getHpAtual());
    }
    @Test
    void test05_testaCuraPorMockito() {
        System.out.println("---------------------------");
        Criatura mockCriatura = mock(Criatura.class);

        EfeitoStatus regeneracao = new EfeitoStatus("Regeneração", 2, 15.0, TipoEfeito.CURA_POR_TURNO);

        GerenciadorEfeitos.aplicaEfeito(regeneracao, mockCriatura);

        verify(mockCriatura, times(1)).curar(15.0);
    }

}
