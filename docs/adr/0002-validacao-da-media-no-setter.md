# ADR 0002 — Média do `Aluno` encapsulada e validada no `setMedia`

## Contexto

No código inicial os atributos do `Aluno` eram públicos, logo qualquer parte do código conseguia colocar o objeto em um estado inválido, como o próprio `Main` fazia ao atribuir uma média de `-5` e depois de `15`. A atividade da Aula 1 pede que a média só possa ficar entre 0 e 10, então essa regra precisava ficar em um lugar só, dentro do próprio `Aluno`.

## Decisão

Inicialmente eu deixei a `matricula` e a `media` privadas e criei os getters e setters delas, sendo o `setMedia` o único setter com validação. Depois eu pensei em lançar uma `IllegalArgumentException` quando a média ficasse fora da faixa, porém isso interrompia o `Main` na primeira média inválida e a demonstração não chegava até o fim. Nisso eu troquei o `throw` por um `if/else`, no qual o valor fora da faixa é ignorado e o método só imprime "Média só pode ficar entre 0 e 10" na tela [o `throw` ficou comentado no código].

## Consequências

Agora não tem mais como um `Aluno` ficar com média negativa ou maior que 10, visto que o único caminho para alterar a média é o `setMedia`. O programa também roda até o fim mesmo recebendo as médias inválidas do `Main`.

Infelizmente o custo é que quem chama o `setMedia` não fica sabendo que o valor foi recusado, pois o método é `void` e não lança nada; ou seja, o aluno simplesmente continua com a média anterior (ou com `0.0`, se nunca recebeu uma válida), como acontece com o João na saída do programa. Além disso, a mensagem é impressa direto no `System.out`, o que mistura a regra de negócio com a parte de exibição. Os setters da `matricula`, do `nome` e do `siape` continuam sem validação nenhuma.

## Alternativa descartada

A alternativa que eu cheguei a escrever foi lançar a `IllegalArgumentException` (ela ainda está comentada dentro do `setMedia`), sendo preciso tratar ela no `Main` com `try/catch` para o programa não parar. Creio que essa seria a forma mais correta, pois deixaria claro para quem chama que o valor foi recusado, porém eu não segui com ela, visto que isso exigiria alterar o `Main` em cada chamada inválida e, no momento, a prioridade era o programa executar por completo mostrando as duas médias recusadas.
