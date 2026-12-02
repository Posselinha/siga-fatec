# ADR 0001 — Dados comuns de `Aluno` e `Professor` na superclasse `Pessoa`

## Contexto

Referente ao código inicial da disciplina, o `Aluno` e o `Professor` eram classes separadas que repetiam os mesmos atributos (`nome` e `ativo`), sendo que no `Aluno` eles ainda eram públicos. Nisso, qualquer mudança nesses dados (por exemplo acrescentar uma validação no nome) teria que ser feita duas vezes, como também nada garantia que as duas classes continuariam tratando esses dados do mesmo jeito com o passar do tempo.

## Decisão

Eu criei a classe `Pessoa` com os atributos `nome` e `ativo` privados e com os getters e setters deles, e fiz o `Aluno` e o `Professor` estenderem ela. De começo eu tinha deixado os getters e setters do nome e do ativo dentro do `Aluno`, porém depois eu removi eles de lá e passei para a `Pessoa`, deixando em cada subclasse somente o que é dela: a `matricula` e a `media` no `Aluno`; o `siape` no `Professor`.

## Consequências

Algo interessante a se notar é que agora acrescentar um dado comum, ou uma regra sobre o nome, passa a ser alterar somente a `Pessoa`, visto que as duas subclasses herdam o comportamento dela. Como os atributos da `Pessoa` são privados, as subclasses também só conseguem mexer neles pelos setters, logo uma validação colocada ali valeria para as duas.

Quanto ao custo, existe um arquivo a mais e, para entender tudo que um `Aluno` tem, é preciso olhar também a `Pessoa`. Fora que, de certa forma, a `Pessoa` ainda não protege nada: o `setNome` aceita `null` ou texto vazio, e a classe pode ser instanciada sozinha (ela não é abstrata), algo que possivelmente não faz sentido no domínio.

## Alternativa descartada

Eu pensei em manter as duas classes separadas e somente deixar os atributos de cada uma privados. Em tese isso resolveria o encapsulamento, porém não resolveria a duplicação, pois o `nome` e o `ativo` continuariam declarados duas vezes, fazendo com que qualquer regra sobre eles tivesse que ser repetida nas duas classes.
