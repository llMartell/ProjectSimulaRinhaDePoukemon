package model;

public enum TipoElemental {
    //Aqui trazemos uma lista de vantagens que cada tipo elemental
    //tem como base
    FOGO(1.2, 1.0, 1.0, 1.0),
    AGUA(1.0, 1.15, 1.0, 1.0),
    TERRA(1.0, 1.0, 1.3, 1.0),
    AR(1.0, 1.0, 1.0, 1.25),
    LUZ(1.1, 1.1, 1.0, 1.0),
    TREVA(1.15, 1.0, 1.05, 1.0);

    private final double atkBonus;
    private final double hpBonus;
    private final double defBonus;
    private final double velBonus;

    TipoElemental(double atkBonus, double hpBonus, double defBonus, double velBonus) {
        this.atkBonus = atkBonus;
        this.hpBonus = hpBonus;
        this.defBonus = defBonus;
        this.velBonus = velBonus;
    }

    public void aplicarCaracteristicas(Criatura criatura) {
        criatura.setAtk(criatura.getAtk() * atkBonus);
        criatura.setHp(criatura.getHp() * hpBonus);
        criatura.setDef((int) (criatura.getDef() * defBonus));
        criatura.setVelocidade((int) (criatura.getVelocidade() * velBonus));
    }

    //Metodo que calcula as vantagens de um elemento sobre o outro
    //"mas como assim???" literalmente, agua>fogo, treva>luz etc
    public double calculaVantagem(TipoElemental outroTipo) {
        switch (this) {
            case FOGO:
                switch (outroTipo) {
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
                switch (outroTipo) {
                    case FOGO:
                        return 1.5;
                    case AR:
                        return 0.5;
                    default:
                        return 1.0;
                }
            case TERRA:
                switch (outroTipo) {
                    case FOGO:
                        return 0.5;
                    case AGUA:
                        return 1.5;
                    case LUZ:
                        return 1.5;
                    default:
                        return 1.0;
                }
            case AR:
                switch (outroTipo) {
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
                switch (outroTipo) {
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
                switch (outroTipo) {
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
