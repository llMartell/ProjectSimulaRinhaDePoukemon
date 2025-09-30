package model;

import java.util.ArrayList;
import java.util.List;

public class Habilidade {
    private String nome;
    private String descricao;
    private double multiplicadorDano;
    private List<EfeitoStatus> efeitos = new ArrayList<>();

    // Construtor principal
    public Habilidade(String nome, String descricao, double multiplicadorDano, List<EfeitoStatus> efeitos) {
        this.nome = nome;
        this.descricao = descricao;
        this.multiplicadorDano = multiplicadorDano;
        this.efeitos = (efeitos != null) ? efeitos : new ArrayList<>();
    }

    // Construtor auxiliar (para habilidades sem efeito)
    public Habilidade(String nome, String descricao, double multiplicadorDano) {
        this(nome, descricao, multiplicadorDano, new ArrayList<>());
    }

    public void usar(Criatura atacante, Criatura alvo) {
        double dano = atacante.calcularDano(alvo) * multiplicadorDano;
        System.out.println(atacante.getNome() + " usou " + this.nome + " em " + alvo.getNome() + "!");
        System.out.println(nome + descricao);
        alvo.receberDano(dano);


        if (!efeitos.isEmpty()) {
            for (EfeitoStatus efeito : efeitos) {
                // Aplica uma cópia do efeito para que a duração seja única por criatura
                alvo.aplicarEfeito(new EfeitoStatus(efeito));
            }
        }
    }

    //Mais getts.........
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getMultiplicadorDano() {
        return multiplicadorDano;
    }
}
