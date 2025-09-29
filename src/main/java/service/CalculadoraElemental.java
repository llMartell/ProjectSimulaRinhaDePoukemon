package service;

import model.TipoElemental;

import static model.TipoElemental.FOGO;
import static model.TipoElemental.AGUA;
import static model.TipoElemental.AR;
import static model.TipoElemental.TERRA;
import static model.TipoElemental.TREVA;
import static model.TipoElemental.LUZ;


public class CalculadoraElemental {

    //Metodo que calcula as vantagens de um elemento sobre o outro
    //"mas como assim???" literalmente, agua>fogo, treva>luz etc
    public static double calculaVantagem(TipoElemental atacante, TipoElemental alvo) {
        switch (atacante) {
            case FOGO:
                switch (alvo) {
                    case AGUA:
                        return 0.5;
                    case TERRA:
                        return 1.5;
                    case AR:
                        return 1.5;
                    default:
                        return 1.0;
                }
            case AGUA:
                switch (alvo) {
                    case FOGO:
                        return 1.5;
                    case AR:
                        return 0.5;
                    default:
                        return 1.0;
                }
            case TERRA:
                switch (alvo) {
                    case FOGO:
                        return 0.5;
                    case AGUA:
                        return 1.5;
                    default:
                        return 1.0;
                }
            case AR:
                switch (alvo) {
                    case FOGO:
                        return 0.5;
                    case TERRA:
                        return 1.5;
                    case AGUA:
                        return 1.5;
                    case TREVA:
                        return 0.5;
                    default:
                        return 1.0;
                }
            case LUZ:
                switch (alvo) {
                    case AGUA:
                        return 0.5;
                    case TERRA:
                        return 0.5;
                    case TREVA:
                        return 0.5;
                    default:
                        return 1.0;
                }
            case TREVA:
                switch (alvo) {
                    case AR:
                        return 0.5;
                    case LUZ:
                        return 1.5;
                    case TERRA:
                        return 0.5;
                    default:
                        return 1.0;
                }
            default:
                return 1.0;
        }
    }
}
