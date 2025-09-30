package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import service.CalculadoraElemental;

import java.util.Map;
import java.util.HashMap;

public class Criatura {

    private String nome;
    private double atk;
    private double hpAtual;
    private double hpMax;
    private int def;
    private int velocidade;
    private TipoElemental tipoElemental;
    private List<EfeitoStatus> efeitosAtivos = new ArrayList<>();
    private List<Habilidade> habilidades = new ArrayList<>();
    private Map<Item, Integer> inventario = new HashMap<>();

    //Construtor
    public Criatura(String nome, double atk, double hp, int def, int velocidade, TipoElemental tipoElemental, List<Habilidade> habilidades) {
        this.nome = nome;
        this.atk = atk;
        this.hpMax = hp;
        this.hpAtual = hp;
        this.def = def;
        this.velocidade = velocidade;
        this.tipoElemental = tipoElemental;
        this.habilidades = (habilidades != null) ? habilidades : new ArrayList<>();
    }

    //Construtor Auxiliar, serve SOMENTE para criar criaturas que não TEM habilidades especiais
    public Criatura(String nome, double atk, double hp, int def, int velocidade, TipoElemental tipoElemental) {
        this(nome, atk, hp, def, velocidade, tipoElemental, Collections.emptyList());
    }

    public void adicionarItem(Item item, int quantidade) {
        inventario.put(item, inventario.getOrDefault(item, 0) + quantidade);
    }

    public void usarItem(Item item) {
        // Checha quantia e chama o item
        if (inventario.containsKey(item) && inventario.get(item) > 0) {
            item.usar(this);
            inventario.put(item, inventario.get(item) - 1);
        } else {
            System.out.println("Inventário: Item " + item.getNome() + " esgotado ou não encontrado.");
        }
    }

    public void exibirInventario() {
        System.out.println("\n--- INVENTÁRIO de " + nome + " ---");
        if (inventario.isEmpty()) {
            System.out.println("Inventário vazio.");
            return;
        }
        for (Map.Entry<Item, Integer> entry : inventario.entrySet()) {
            Item item = entry.getKey();
            int quantidade = entry.getValue();
            // Exibindo nome, quantidade e descrição para o usuário:
            System.out.println("- " + item.getNome() + " (x" + quantidade + ") - Efeito: " + item.getDescricao());
        }
        System.out.println("---------------------------------");
    }

    //Literalmente, metodo pra descer o peão no soco
    public void atacar(Criatura alvo) {
        double dano = this.calcularDano(alvo);
        System.out.println(nome + " atacou " + alvo.getNome() + " causando " + dano + " de dano!");
        alvo.receberDano(dano);
    }

    //Poderzinho com nome legal
    public void usarHabilidade(Habilidade habilidade, Criatura alvo) {
        habilidade.usar(this, alvo);
    }

    //Aqui é onde o TheoryCraft é feito, o quanto seu amiguinho colorido vai dar de dano
    public double calcularDano(Criatura outraCriatura) {
        double vantagem;
        vantagem = CalculadoraElemental.calculaVantagem(this.tipoElemental, outraCriatura.getTipoElemental());
        double danoBase = Math.max(1, this.atk - outraCriatura.def);
        return danoBase * vantagem;
    }

    //Metodo pra receber dano
    public void receberDano(double dano) {
        this.hpAtual = Math.max(0, this.hpAtual - dano);
        System.out.println(nome + " recebeu " + dano + " de dano!");
    }

    //Se curar, pq ninguém é de ferro
    public void curar(double qtd) {
        this.hpAtual = Math.min(hpMax, this.hpAtual + qtd);
        System.out.println(nome + " recebeu " + qtd + " de cura");
    }

    //Só pra ver seu HP
    public void verificaHp() {
        this.hpAtual = Math.min(hpMax, this.hpAtual);
        System.out.println(nome + " tem " + hpAtual + " de HP");
    }

    //Auto explicativo
    public boolean estaVivo() {
        return this.hpAtual > 0;
    }

    //Receba efeito de status
    public void aplicarEfeito(EfeitoStatus efeito) {
        for (EfeitoStatus e : efeitosAtivos) {
            if (e.getNome().equals(efeito.getNome())) {
                // Removeu a print para evitar o 'clutter' no log
                return;
            }
        }
        efeitosAtivos.add(new EfeitoStatus(efeito));
        System.out.println(nome + " foi afetado por " + efeito.getNome());
    }

    //Receba de novo kkkkkk
    public void atualizarEfeitos() {
        Iterator<EfeitoStatus> it = efeitosAtivos.iterator();
        while (it.hasNext()) {
            EfeitoStatus e = it.next();
            e.tick(this);
            if (e.expirou()) {
                it.remove();
                System.out.println(nome + " se recuperou do efeito " + e.getNome());
            }
        }
    }

    //Faça o L e pule sua ação
    public boolean estaImpedido() {
        for (EfeitoStatus efeito : efeitosAtivos) {
            if (efeito.getTipo() == TipoEfeito.IMPEDIR_ACAO) {
                return true;
            }
        }
        return false;
    }

    //Limpou o efeito de status
    public void removerEfeito(EfeitoStatus efeito) {
        // Itera sobre a lista de efeitos ativos
        Iterator<EfeitoStatus> it = efeitosAtivos.iterator();
        while (it.hasNext()) {
            EfeitoStatus e = it.next();

            // Verifica se o nome do efeito ativo é o mesmo do efeito que queremos remover
            if (e.getNome().equals(efeito.getNome())) {
                it.remove();
                System.out.println(nome + " teve o efeito " + e.getNome() + " removido.");
                return;
            }
        }
    }

    public TipoElemental getTipoElemental() {
        return tipoElemental;
    }

    //Cantinho dos getters e setters
    public double getHp() {
        return hpAtual;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setHp(double hp) {
        this.hpMax = hp;
        this.hpAtual = hp;
    }

    public double getAtk() {
        return atk;
    }

    public void setAtk(double atk) {
        this.atk = atk;
    }

    public double getHpAtual() {
        return hpAtual;
    }

    public double getHpMax() {
        return hpMax;
    }

    public void setHpMax(double hp) {
        this.hpMax = hp;
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public List<Habilidade> getHabilidades() {
        return habilidades;
    }
}