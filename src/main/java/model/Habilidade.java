package model;

public class Habilidade {
    private String nome;
    private String descricao;
    private double multiplicadorDano; // ex.: 1.2x atk
    private EfeitoStatus efeito;      // opcional

    public void usar(Criatura atacante, Criatura alvo) {
        double dano = atacante.calcularDano(alvo) * multiplicadorDano;
        alvo.receberDano(dano);
        if (efeito != null) {
            alvo.aplicarEfeito(new EfeitoStatus(efeito));
        }
    }
}
