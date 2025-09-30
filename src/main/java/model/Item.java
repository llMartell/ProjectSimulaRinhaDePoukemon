package model;

public class Item {
    private String nome;
    private String descricao;
    private double valorEfeito;
    private TipoItem tipo;

    public Item(String nome, String descricao, double valorEfeito, TipoItem tipo) {
        this.nome = nome;
        this.descricao = descricao;
        this.valorEfeito = valorEfeito;
        this.tipo = tipo;
    }

    // Este método aplica o efeito do item
    public void usar(Criatura alvo) {
        System.out.println(alvo.getNome() + " usou o item " + nome + "!");
        if (tipo == TipoItem.CURA) {
            alvo.curar(valorEfeito);
            System.out.println(nome+ " restaurou " + valorEfeito + " de HP.");
        } else if (tipo == TipoItem.ATK_BUFF) {
            // Aumenta o ATK
            alvo.setAtk(alvo.getAtk() * (1 + valorEfeito));
            System.out.println(nome + " aumentou seu dano em " + (valorEfeito * 100) + "%. Novo ATK: " + alvo.getAtk());
        } else if (tipo == TipoItem.VEL_BUFF) {
            // Aumenta a Velocidade
            alvo.setVelocidade((int) (alvo.getVelocidade() * (1 + valorEfeito)));
            System.out.println(nome + " aumentou sua velocidade em " + (valorEfeito * 100) + "%. Nova VEL: " + alvo.getVelocidade());
        }
    }

    // Getzinhos
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValorEfeito() {
        return valorEfeito;
    }
}
