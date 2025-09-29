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
}
