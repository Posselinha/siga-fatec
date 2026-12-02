package siga;

/**
 * Superclasse com os dados que o {@link Aluno} e o {@link Professor} têm em
 * comum (nome e situação ativa ou inativa).
 *
 * <p>Os atributos são privados, logo as subclasses também só acessam eles
 * pelos getters e setters desta classe. Nenhum dos setters valida o valor
 * recebido, então o nome pode ficar {@code null} ou vazio.</p>
 */
public class Pessoa {

    private String nome;
    private boolean ativo;

    // Getters
    public String getNome() {
        return this.nome;
    }

    public boolean getAtivo() {
        return this.ativo;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
