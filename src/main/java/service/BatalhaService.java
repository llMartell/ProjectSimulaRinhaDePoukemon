package service;

import model.Criatura;
import model.Habilidade;
import model.Item;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BatalhaService {
    private Criatura jogador1;
    private Criatura jogador2;
    private Criatura atacanteAtual;
    private Criatura alvoAtual;


    private Scanner scanner = new Scanner(System.in);

    private final List<Criatura> elencoCriaturas = Arrays.asList(
            CriaturaFactory.criarDraconico(),
            CriaturaFactory.criarAquatico(),
            CriaturaFactory.criarAnjo(),
            CriaturaFactory.criarSombra(),
            CriaturaFactory.criarVoador(),
            CriaturaFactory.criarGolem()
    );

    public void iniciarBatalha() {
        System.out.println("--- SIMULADOR INTERATIVO DE BATALHA ---");

        this.jogador1 = selecionarCriatura(1);
        System.out.println("Jogador 1 escolheu: " + jogador1.getNome());

        this.jogador2 = selecionarCriatura(2);
        System.out.println("Jogador 2 escolheu: " + jogador2.getNome());

        Criatura primeiro = determinarIniciativa();
        System.out.println("\n--- INICIATIVA: " + primeiro.getNome() + " (VEL: " + primeiro.getVelocidade() + ") começa! ---\n");

        if (primeiro == jogador1) {
            this.atacanteAtual = jogador1;
            this.alvoAtual = jogador2;
        } else {
            this.atacanteAtual = jogador2;
            this.alvoAtual = jogador1;
        }

        int contagemTurnos = 0;
        while (batalhaContinua() && contagemTurnos < 20) {
            executarTurno(atacanteAtual, alvoAtual);
            if (!batalhaContinua()) break;

            // Inverte os papéis
            Criatura temp = atacanteAtual;
            atacanteAtual = alvoAtual;
            alvoAtual = temp;

            contagemTurnos++;
        }

        Vencedor();
        scanner.close();
    }

    private Criatura selecionarCriatura(int numJogador) {
        System.out.println("\nJogador " + numJogador + ", escolha sua criatura:");

        for (int i = 0; i < elencoCriaturas.size(); i++) {
            Criatura c = elencoCriaturas.get(i);
            System.out.printf("%d) %s (Tipo: %s | ATK: %.0f | HP: %.0f)\n",
                    i + 1, c.getNome(), c.getTipoElemental(), c.getAtk(), c.getHpMax());
        }

        int escolha = -1;
        while (escolha < 1 || escolha > elencoCriaturas.size()) {
            System.out.print("Digite o número da criatura: ");
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Escolha inválida. Por favor, digite um número.");
                escolha = -1;
            }
        }


        Criatura modelo = elencoCriaturas.get(escolha - 1);

        return new Criatura(
                modelo.getNome(),
                modelo.getAtk(),
                modelo.getHpMax(),
                modelo.getDef(),
                modelo.getVelocidade(),
                modelo.getTipoElemental(),
                modelo.getHabilidades()
        );
    }


    public void executarTurno(Criatura atacante, Criatura alvo) {
        if (!atacante.estaVivo()) return;

        System.out.println("\n--- TURNO DE " + atacante.getNome() + " (HP: " + atacante.getHpAtual() + ") ---");

        atacante.atualizarEfeitos();
        if (!atacante.estaVivo()) return;
        if (atacante.estaImpedido()) {
            System.out.println("-> " + atacante.getNome() + " está impedido e perdeu o turno!");
            return;
        }

        // Escolha da Ação (1=Habilidade/Ataque, 2=Usar Item, 3=FUGIR)
        int acao = -1;
        while (acao < 1 || acao > 3) {
            System.out.print("Escolha a ação: 1) Habilidade/Ataque | 2) Usar Item | 3) FUGIR: ");
            try {
                acao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                acao = -1;
            }
        }

        if (acao == 1) {
            usarHabilidadeInterativa(atacante, alvo);
        } else if (acao == 2) {
            usarItemInterativo(atacante);
        } else if (acao == 3) {
            System.out.println("\n*** " + atacante.getNome() + " FUGIU DA BATALHA! O VENCEDOR É O OPONENTE! ***");
            atacante.receberDano(atacante.getHpAtual() + 1);
            return;
        }
    }

    private void usarHabilidadeInterativa(Criatura atacante, Criatura alvo) {
        List<Habilidade> habilidades = atacante.getHabilidades();

        System.out.println("\nEscolha sua ação de ataque:");

        System.out.println("1) Ataque Básico");

        for (int i = 0; i < habilidades.size(); i++) {
            Habilidade h = habilidades.get(i);

            System.out.printf("%d) %s - Multiplicador: %.1fx - Descrição: %s\n",
                    i + 2, h.getNome(), h.getMultiplicadorDano(), h.getDescricao());
        }

        int maxEscolha = habilidades.size() + 1;
        int escolha = -1;

        while (escolha < 1 || escolha > maxEscolha) {
            System.out.print("Digite o número da ação: ");
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                escolha = -1;
            }
        }


        if (escolha == 1) {
            atacante.atacar(alvo);
        } else {
            Habilidade habilidadeEscolhida = habilidades.get(escolha - 2);
            atacante.usarHabilidade(habilidadeEscolhida, alvo);
        }
    }


    private void usarItemInterativo(Criatura atacante) {

        Item pocao = ItemFactory.criarPocao();

        System.out.println("Itens disponíveis (Apenas poção de cura para demonstração):");
        System.out.println("1) " + pocao.getNome());

        int escolha = -1;
        while (escolha != 1) {
            System.out.print("Digite 1 para usar a Poção de Cura: ");
            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Escolha inválida.");
                escolha = -1;
            }
        }

        atacante.usarItem(pocao);
    }

    public Criatura determinarIniciativa() {
        if (jogador1.getVelocidade() > jogador2.getVelocidade()) {
            return jogador1;
        } else if (jogador2.getVelocidade() > jogador1.getVelocidade()) {
            return jogador2;
        } else {
            return jogador1;
        }
    }

    public boolean batalhaContinua() {
        return jogador1.estaVivo() && jogador2.estaVivo();
    }

    public void Vencedor() {
        if (jogador1.estaVivo() && !jogador2.estaVivo()) {
            System.out.println("\n*** BATALHA FINALIZADA! O VENCEDOR É: " + jogador1.getNome() + " (JOGADOR 1) ***");
        } else if (jogador2.estaVivo() && !jogador1.estaVivo()) {
            System.out.println("\n*** BATALHA FINALIZADA! O VENCEDOR É: " + jogador2.getNome() + " (JOGADOR 2) ***");
        } else if (jogador1.estaVivo() && jogador2.estaVivo()) {
            if (jogador1.getHpAtual() > jogador2.getHpAtual()) {
                System.out.println("\n*** BATALHA FINALIZADA! VENCEDOR POR HP: " + jogador1.getNome() + " (JOGADOR 1) ***");
            } else if (jogador2.getHpAtual() > jogador1.getHpAtual()) {
                System.out.println("\n*** BATALHA FINALIZADA! VENCEDOR POR HP: " + jogador2.getNome() + " (JOGADOR 2) ***");
            } else {
                System.out.println("\n*** BATALHA FINALIZADA! EMPATE POR HP ***");
            }
        }
    }
}