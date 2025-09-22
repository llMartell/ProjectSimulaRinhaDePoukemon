package model;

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

    // Método que aplica o efeito à criatura. A lógica varia de acordo com o tipo.
    public void tick(Criatura alvo) {
        switch (this.tipo) {
            case DANO_POR_TURNO:
                alvo.receberDano(valor);
                System.out.println(alvo.getNome() + " sofreu " + valor + " de dano por " + this.nome + ".");
                break;
            case CURA_POR_TURNO:
                alvo.curar(valor);
                System.out.println(alvo.getNome() + " recuperou " + valor + " de HP por " + this.nome + ".");
                break;
            case IMPEDIR_ACAO:
                // Este efeito não faz nada no tick, mas será verificado pelo BatalhaService.
                System.out.println(alvo.getNome() + " está " + this.nome + " e não pode agir este turno.");
                break;
            default:
                break;
        }
        duracao--;
    }

    // Método para verificar se o efeito já terminou sua duração
    public boolean expirou() {
        return duracao <= 0;
    }
}

