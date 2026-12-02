# siga-fatec

## 1. O que é isto

Esta parte do projeto SIGA é responsável por guardar os dados de alunos e professores, recusar médias fora da faixa de 0 a 10 e calcular a mensalidade de uma matrícula de acordo com o tipo de desconto.

## 2. Como eu executo?

Requer **JDK 17 ou superior**. Nada além disso: sem Maven, sem internet.

```bash
javac -encoding UTF-8 -d bin src/siga/*.java
java -cp bin siga.Main
```

Saída esperada:

```
=== SIGA - Sistema de Gestão Acadêmica Simplificado ===
Versão INICIAL (a ser refatorada na Aula 1)

Média só pode ficar entre 0 e 10
Média só pode ficar entre 0 e 10
Aluno: Maria Silva | Matrícula: 2026001 | Média: 8.5 | Ativo: sim
Aluno: João Souza | Matrícula: 2026002 | Média: 0.0 | Ativo: sim
Professor: Ana Pereira (SIAPE SP12345)

Observe que o programa aceitou médias inválidas (-5 e 15).
Sua tarefa na Aula 1 é refatorar este código para impedir isso.
```

Para gerar a documentação navegável:

```bash
javadoc -d docs/api -sourcepath src -encoding UTF-8 siga
```

## 3. Como está organizado?

```
siga-fatec/
├── .gitignore              ignora o que é gerado (bin e docs/api)
├── README.md               este documento (explica o projeto e como rodar)
├── diagramaClasses.md      diagrama de classes do domínio em Mermaid (entrega da Aula 1)
├── docs/adr/               registros das duas principais decisões que eu tomei na refatoração
└── src/siga/
    ├── Pessoa.java         superclasse com o nome e a situação (ativo) em comum
    ├── Aluno.java          herda de Pessoa; guarda matrícula e média, validando a média
    ├── Professor.java      herda de Pessoa; guarda o SIAPE
    ├── Turma.java          guarda uma lista de alunos por composição
    ├── Matricula.java      calcula a mensalidade por tipo de desconto (ainda do código inicial)
    └── Main.java           demonstração que cria os objetos e imprime na tela
```

De onde vem cada dado do `Aluno` e do `Professor`, e quem guarda os alunos?

```mermaid
classDiagram
    class Pessoa {
        -String nome
        -boolean ativo
    }
    class Aluno {
        -String matricula
        -double media
        +setMedia(double) void
    }
    class Professor {
        -String siape
    }
    class Turma {
        -List~Aluno~ alunos
        +adicionar(Aluno) void
    }
    Pessoa <|-- Aluno : herda nome e ativo
    Pessoa <|-- Professor : herda nome e ativo
    Turma *-- Aluno : guarda na lista
```

## 4. Quais decisões de projeto foram tomadas?

| Decisão | Por quê | Registro |
|---|---|---|
| Criei a superclasse `Pessoa` e fiz `Aluno` e `Professor` herdarem dela | o nome e o ativo estavam repetidos nas duas classes, logo qualquer regra sobre eles teria que ser feita duas vezes | [ADR 0001](docs/adr/0001-superclasse-pessoa.md) |
| Deixei os atributos privados e validei a média no `setMedia` (ignorando o valor em vez de lançar exceção) | com os atributos públicos qualquer código colocava uma média inválida no aluno, e com o `throw` o `Main` parava na primeira média inválida | [ADR 0002](docs/adr/0002-validacao-da-media-no-setter.md) |
| A `Turma` guarda os alunos por composição, numa lista criada dentro dela | a lista pertence à turma, então ninguém de fora consegue trocar ela por outra | `diagramaClasses.md` |
| Mantive a `Matricula` igual ao código inicial | a refatoração dela com interface de desconto é a atividade da Aula 2 | enunciado do professor, no fim deste README |

## 5. O que ainda não está pronto?

- O `setMedia` recusa a média inválida sem avisar quem chamou, pois só imprime uma mensagem e mantém a média anterior; por isso o João aparece com `0.0` na saída (está registrado no ADR 0002).
- Não existe construtor em nenhuma classe, logo um `Aluno` ou `Professor` pode ser criado sem nome, sem matrícula e sem SIAPE; os setters, com exceção do `setMedia`, também não validam nada.
- A `Turma` não tem como consultar nem remover alunos, aceita `null` e o mesmo aluno mais de uma vez, fora que o `Main` ainda não usa ela.
- A `Matricula` continua com atributos públicos e com a cadeia de `if` por tipo de desconto; se o `tipoDesconto` for `null` o `calcularMensalidade` lança `NullPointerException`, e um tipo escrito em minúsculo cai no caso sem desconto. Os valores também estão em `double`, então pode ter arredondamento nos centavos.

## 6. Sobre os 12 avisos do Javadoc

- `getNome`, `getAtivo`, `setNome` e `setAtivo` da `Pessoa` (só devolvem ou guardam o valor)
- `getMatricula`, `getMedia` e `setMatricula` do `Aluno` (só devolvem ou guardam o valor; o `setMedia`, que tem regra, está documentado)
- `getSiape` e `setSiape` do `Professor` (só devolvem ou guardam o valor)
- atributos `valorBase` e `tipoDesconto` da `Matricula` (são públicos só porque ainda é o código inicial; eles serão encapsulados na Aula 2)
- `main` do `Main` (é a demonstração que roda tudo em sequência)