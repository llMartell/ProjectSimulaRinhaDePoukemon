package service;

import java.util.Collections;
import model.EfeitoStatus;
import model.Habilidade;
import model.TipoEfeito;

public class HabilidadeFactory {

    // ---  Chama Do Pesadelo (Dano por Turno) ---
    public static Habilidade criarChamaDoPesadelo() {
        EfeitoStatus queimar = new EfeitoStatus("Queimado", 3, 10.0, TipoEfeito.DANO_POR_TURNO);

        return new Habilidade(
                "Chama Do Pesadelo",
                " Causa dano e aplica Queimadura (10 Dano/Turno por 3 turnos).",
                1.5,
                Collections.singletonList(queimar)
        );
    }

    // ---  Prisão Elemental (Impedimento de Ação) ---
    public static Habilidade criarPrisaoElemental() {
        EfeitoStatus aprisionado = new EfeitoStatus("aprisionado", 2, 0.0, TipoEfeito.IMPEDIR_ACAO);

        return new Habilidade(
                "Prisão elemental",
                " Causa dano base e aprisiona o inimigo por 2 turnos.",
                0.8,
                Collections.singletonList(aprisionado)
        );
    }

    // ---  Lagrima Vital (Cura por Turno) ---
    public static Habilidade criarLagrimaVital() {
        EfeitoStatus regeneracao = new EfeitoStatus("Regeneração", 4, 12.0, TipoEfeito.CURA_POR_TURNO);

        return new Habilidade(
                "Lagrima Vital",
                " Cura a criatura em 12 HP por turno, durante 4 turnos.",
                0.0,
                Collections.singletonList(regeneracao)
        );
    }
}