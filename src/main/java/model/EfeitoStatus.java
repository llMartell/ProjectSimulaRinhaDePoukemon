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

    public TipoEfeito getTipo() {
        return tipo;
    }
    // NOVO MÉTODO 1: O serviço precisa acessar o valor do efeito
    public double getValor() {
        return valor;
    }

    // NOVO MÉTODO 2: Permite que o serviço reduza a duração do efeito
    public void reduzirDuracao() {
        this.duracao--;
    }

    // MÉTODO MODIFICADO: Apenas chama o serviço
    public void tick(Criatura alvo) {
        GerenciadorEfeitos.aplicaEfeito(this, alvo);
    }
    // Método para verificar se o efeito já terminou sua duração
    public boolean expirou() {
        return duracao <= 0;
    }
}

