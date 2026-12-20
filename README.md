# Simulador de Batalha Poukemon

Jogo de batalha por turnos, jogado pelo console, desenvolvido em Java. O jogador escolhe seu personagem (um Poukemon) e enfrenta o adversário até um dos dois ficar sem vida.

O projeto foi criado para a disciplina de testes de software, então a lógica do jogo é separada da interface de console para poder ser testada de forma automatizada.

## Funcionalidades

- Escolha de personagem entre os Poukemons disponíveis
- Batalha em turnos com [ataque, defesa, etc.: PREENCHER com o que existe no jogo]
- Fim de jogo com anúncio do vencedor
- [Testes automatizados da lógica de batalha: PREENCHER com o que é testado]

## Tecnologias

- Java [versão: PREENCHER]
- Maven
- [JUnit, se for o caso]

## Como rodar

Pré-requisitos: JDK instalado e Maven.

```bash
git clone https://github.com/llMartell/ProjectSimulaRinhaDePoukemon.git
cd ProjectSimulaRinhaDePoukemon
mvn compile
mvn exec:java -Dexec.mainClass="[PACOTE.CLASSE_PRINCIPAL]"
```

Para rodar os testes:

```bash
mvn test
```

## Exemplo de execução

<!-- Cole aqui um print ou o texto de uma partida no terminal -->

## Estrutura

```
src/
├── main/java/   [explicar em 1 linha cada pacote/classe principal]
└── test/java/   [testes]
```

## O que aprendi

- [Ex.: separar regra de negócio da interface para facilitar testes]
- [Ex.: aplicar orientação a objetos em um problema com estado, como uma batalha]
