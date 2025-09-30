package model;

import service.GerenciadorEfeitos;

public class EfeitoStatus {
    private String nome;
    private int duracao; // turnos restantes
    private double valor; // pode ser dano, cura, etc.
    private TipoEfeito tipo;

    // Construtor principal para criar um novo efeito com todos os atributos
    public EfeitoStatus(String nome, int duracao, double valor, TipoEfeito tipo) {
        this.nome = nome;
        this.duracao = duracao;
        this.valor = valor;
        this.tipo = tipo;
    }

    // Construtor de cópia para criar uma nova instância do efeito quando é aplicado
    public EfeitoStatus(EfeitoStatus outroEfeito) {
        this.nome = outroEfeito.nome;
        this.duracao = outroEfeito.duracao;
        this.valor = outroEfeito.valor;
        this.tipo = outroEfeito.tipo;
    }

    // Getters para acessar os atributos
    public String getNome() {
        return nome;
    }
    //Só serve pra acessar o tipo de efeito de status
    public TipoEfeito getTipo() {
        return tipo;
    }
    // Só serve pra acessar o valor(o dano) msm
    public double getValor() {
        return valor;
    }

    //Permite que o serviço reduza a duração do efeito
    public void reduzirDuracao() {
        this.duracao--;
    }

    //Apenas chama o serviço
    public void tick(Criatura alvo) {
        GerenciadorEfeitos.aplicaEfeito(this, alvo);
    }
    // É fih, cabou a graça
    public boolean expirou() {
        return duracao <= 0;
    }
}

