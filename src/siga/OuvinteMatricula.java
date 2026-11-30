package siga;

/**
 * Contrato Observer para componentes que executam reações independentes
 * após a efetivação de uma {@link Matricula}.
 */
public interface OuvinteMatricula {

    /**
     * Processa a reação correspondente à matrícula recém-realizada.
     * Exceções lançadas durante esta execução são isoladas pelo {@link PublicadorMatricula}
     * para não interromper os demais ouvintes inscritos.
     *
     * @param matricula matrícula efetivada com aluno, turma e política preenchidos; não deve ser nula
     */
    void aoMatricular(Matricula matricula);
}