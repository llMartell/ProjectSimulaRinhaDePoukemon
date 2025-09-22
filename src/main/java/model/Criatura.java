package model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class Criatura {

    private String nome;
    private double atk;
    private double hpAtual;
    private double hpMax;
    private int def;
    private int velocidade;
    private TipoElemental tipoElemental;
    private List<EfeitoStatus> efeitosAtivos = new ArrayList<>();

    public Criatura(String nome, double atk, double hp, int def, int velocidade, TipoElemental tipoElemental) {
        this.nome = nome;
        this.atk = atk;
        this.hpMax = hp;
        this.hpAtual = hp;
        this.def = def;
        this.velocidade = velocidade;
        this.tipoElemental = tipoElemental;
    }
    public void atacar(Criatura alvo) {
        double dano = this.calcularDano(alvo);
        alvo.receberDano(dano);
        System.out.println(nome + " atacou " + alvo.getNome() + " causando " + dano + " de dano!");
    }
    public void usarHabilidade(Habilidade habilidade, Criatura alvo) {
        habilidade.usar(this, alvo);
    }
    public double calcularDano(Criatura outraCriatura) {
        double vantagem = this.tipoElemental.calculaVantagem(outraCriatura.tipoElemental);
        double danoBase = Math.max(1, this.atk - outraCriatura.def);
        return danoBase * vantagem;
    }
    public void receberDano(double dano) {
        this.hpAtual = Math.max(0, this.hpAtual - dano);
    }
    public void curar(double qtd) {
        this.hpAtual = Math.min(hpMax, this.hpAtual + qtd);
    }
    public boolean estaVivo() {
        return this.hpAtual > 0;
    }
    public void aplicarEfeito(EfeitoStatus efeito) {
        efeitosAtivos.add(new EfeitoStatus(efeito));
        System.out.println(nome + " foi afetado por " + efeito.getNome());
    }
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
    public boolean estaImpedido() {
        for (EfeitoStatus efeito : efeitosAtivos) {
            if (efeito.getTipo() == TipoEfeito.IMPEDIR_ACAO) {
                return true;
            }
        }
        return false;
    }
    public void removerEfeito(EfeitoStatus efeito) {
        efeitosAtivos.remove(efeito);
    }
    public TipoElemental getTipoElemental() {
        return tipoElemental;
    }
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
        return hpMax; }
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
}