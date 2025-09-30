package service;

import model.Criatura;
import model.Habilidade;
import model.TipoElemental;

import java.util.Arrays;
import java.util.List;

public class CriaturaFactory {

    public static Criatura criarVersaoSemHabilidades(Criatura criaturaOriginal) {
        return new Criatura(
                criaturaOriginal.getNome(),
                criaturaOriginal.getAtk(),
                criaturaOriginal.getHpMax(),
                criaturaOriginal.getDef(),
                criaturaOriginal.getVelocidade(),
                criaturaOriginal.getTipoElemental()
        );
    }
    public static Criatura criarDraconico() {
        // Atribui habilidades de FOGO e CURA
        List<Habilidade> habilidades = Arrays.asList(
                HabilidadeFactory.criarChamaDoPesadelo()
        );

        return new Criatura(
                "Pou Draconico", // Nome
                120, // ATK Base
                550, // HP Base
                40,  // DEF Base
                75,  // VEL Base
                TipoElemental.FOGO,
                habilidades
        );
    }

    public static Criatura criarAquatico() {
        List<Habilidade> habilidades = Arrays.asList(
                HabilidadeFactory.criarPrisaoElemental()
        );

        return new Criatura(
                "Pou Aquatico", // Nome
                80,  // ATK Base
                650, // HP Base
                60,  // DEF Base
                50,  // VEL Base
                TipoElemental.AGUA,
                habilidades
        );
    }

    public static Criatura criarGolem() {
        Criatura PouGolem = new Criatura(
                "Pou Golem", 200, 700, 60, 55, TipoElemental.TERRA
        );
        return PouGolem;
    }

    // --- 4. AR (VEL / ATK) ---
    public static Criatura criarVoador() {
        List<Habilidade> habilidades = Arrays.asList(
                HabilidadeFactory.criarLaminaAr()
        );

        return new Criatura(
                "O pou Voador",
                110, // ATK Base
                500, // HP Base
                35,  // DEF Base
                110, // VEL Base
                TipoElemental.AR,
                habilidades
        );
    }

    // --- 5. LUZ (Balanced / Heal) ---
    public static Criatura criarAnjo() {
        List<Habilidade> habilidades = Arrays.asList(
                HabilidadeFactory.criarLagrimaVital()
        );

        return new Criatura(
                "O Pou Angelical",
                100, // ATK Base
                600, // HP Base
                50,  // DEF Base
                80,  // VEL Base
                TipoElemental.LUZ,
                habilidades
        );
    }

    public static Criatura criarSombra() {
        List<Habilidade> habilidades = Arrays.asList(
                HabilidadeFactory.criarGaiolaDasSombras()
        );

        return new Criatura(
                "Pou Vampirico",
                130, // ATK Base
                580, // HP Base
                45,  // DEF Base
                65,  // VEL Base
                TipoElemental.TREVA,
                habilidades
        );
    }
}
