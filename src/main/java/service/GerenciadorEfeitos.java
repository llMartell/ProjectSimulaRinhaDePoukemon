package service;

import model.Criatura;
import model.EfeitoStatus;

public class GerenciadorEfeitos {
    // Método que aplica o efeito à criatura. A lógica varia de acordo com o tipo.
    public static void aplicaEfeito(EfeitoStatus efeitoStatus, Criatura alvo) {
        switch (efeitoStatus.getTipo()) {
            case DANO_POR_TURNO:
                alvo.receberDano(efeitoStatus.getValor());
                System.out.println(alvo.getNome() + " sofreu " + efeitoStatus.getValor() + " de dano por " + efeitoStatus.getNome()+ ".");
                break;
            case CURA_POR_TURNO:
                alvo.curar(efeitoStatus.getValor());
                System.out.println(alvo.getNome() + " recuperou " + efeitoStatus.getValor() + " de HP por " + efeitoStatus.getNome() + ".");
                break;
            case IMPEDIR_ACAO:
                // Este efeito não faz nada no tick, mas será verificado pelo BatalhaService.
                System.out.println(alvo.getNome() + " está " + efeitoStatus.getNome() + " e não pode agir este turno.");
                break;
            default:
                break;
        }

}
}
