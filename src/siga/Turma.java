package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Turma que guarda os seus alunos por composição, sendo a lista criada e
 * mantida dentro da própria turma.
 *
 * <p>Por enquanto a classe só permite adicionar alunos, visto que não existe
 * método para consultar ou remover os alunos da lista.</p>
 */
public class Turma {

    private List<Aluno> alunos = new ArrayList<>();

    /**
     * Adiciona um aluno no fim da lista da turma.
     *
     * <p>Não existe nenhuma validação: o mesmo aluno pode ser adicionado mais
     * de uma vez, e cada chamada cria uma entrada nova na lista.</p>
     *
     * @param aluno aluno que passa a fazer parte da turma; o método aceita
     *              {@code null} sem lançar exceção, ficando uma entrada vazia
     *              na lista
     */
    public void adicionar(Aluno aluno) {
        this.alunos.add(aluno);
    }
}
