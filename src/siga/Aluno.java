package siga;

/**
 * Sistema de Gestão Acadêmica Simplificado (SIGA) Técnicas de Programação II -
 * Fatec de Porto Ferreira
 *
 * ATENÇÃO: código INICIAL da disciplina. Esta classe apresenta,
 * propositalmente, problemas de orientação a objetos que serão corrigidos na
 * atividade prática da Aula 1.
 *
 * Problema principal: os atributos são PÚBLICOS, expondo o estado interno do
 * objeto e permitindo que qualquer código o coloque em um estado inválido (por
 * exemplo, uma média negativa ou maior que 10).
 */
public class Aluno extends Pessoa {

    // Realizado alteração dos atributos de public para private
    private String matricula;
    private double media;

    // Getters
    public String getMatricula() {
        return this.matricula;
    }

    public double getMedia() {
        return this.media;
    }

    // Setters
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    /**
     * Altera a média do aluno somente quando o valor está dentro da faixa
     * permitida.
     *
     * <p>Quando o valor fica fora da faixa, o método não lança exceção: ele
     * apenas imprime "Média só pode ficar entre 0 e 10" na tela e mantém a
     * média que o aluno já tinha, sendo {@code 0.0} caso nenhuma média válida
     * tenha sido informada antes. Ou seja, quem chama não tem como saber pelo
     * retorno se o valor foi aceito ou não, visto que o método é
     * {@code void}.</p>
     *
     * @param media nova média do aluno, aceita somente entre {@code 0} e
     *              {@code 10} (os dois inclusos); valores negativos ou maiores
     *              que {@code 10} são ignorados
     */
    public void setMedia(double media) {
        if (media < 0 || media > 10) {
            // Iria usar throw mas ele está impedindo o código de executar por completo
            // throw new IllegalArgumentException("Média só pode ficar entre 0 e 10");
            System.out.println("Média só pode ficar entre 0 e 10");
        } else {
            this.media = media;
        }
    }

    // Sem construtor: o objeto pode ser criado em estado incompleto/inconsistente.
}
