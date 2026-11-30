package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Facade que centraliza a efetivação de matrículas e delega as reações
 * posteriores ao {@link PublicadorMatricula}, mantendo o fluxo desacoplado
 * dos efeitos colaterais e resiliente a falhas individuais dos ouvintes.
 */
public class FachadaMatricula {

    private final List<Matricula> armazem = new ArrayList<>();
    private final PublicadorMatricula publicador;

    /**
     * Inicializa a fachada com o publicador de eventos de matrícula.
     *
     * @param publicador publicador responsável por notificar os ouvintes inscritos; não pode ser nulo
     * @throws IllegalArgumentException se {@code publicador} for nulo
     */
    public FachadaMatricula(PublicadorMatricula publicador) {
        if (publicador == null) {
            throw new IllegalArgumentException("Publicador de matrículas é obrigatório.");
        }
        this.publicador = publicador;
    }

    /**
     * Registra uma nova matrícula no armazenamento em memória e publica o evento
     * para todos os ouvintes cadastrados.
     *
     * @param aluno aluno a ser matriculado; não pode ser nulo
     * @param codigoTurma código da turma de destino (ex.: {@code "DSM-2B"}); não pode ser nulo nem em branco
     * @param politica estratégia de desconto aplicada à mensalidade; não pode ser nula
     * @return a {@link Matricula} recém-criada e armazenada
     * @throws IllegalArgumentException se {@code aluno} ou {@code politica} forem nulos, ou se {@code codigoTurma} estiver vazio
     */
    public Matricula matricular(Aluno aluno, String codigoTurma, PoliticaDesconto politica) {
        Matricula nova = new Matricula(aluno, codigoTurma, politica);
        armazem.add(nova);

        publicador.publicar(nova);

        return nova;
    }

    /**
     * Retorna todas as matrículas registradas nesta fachada.
     *
     * @return cópia defensiva da lista de matrículas (nunca nula); alterações externas não afetam o estado interno
     */
    public List<Matricula> listar() {
        return new ArrayList<>(armazem);
    }
}