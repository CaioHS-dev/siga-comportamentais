package siga;

/**
 * Representa o vínculo de um {@link Aluno} em uma turma, associado a uma
 * {@link PoliticaDesconto} responsável pelo cálculo da mensalidade.
 */
public class Matricula {

    private final Aluno aluno;
    private final String codigoTurma;
    private final PoliticaDesconto politica;

    /**
     * Cria uma matrícula associando aluno, turma e política de desconto.
     *
     * @param aluno aluno matriculado; não pode ser nulo
     * @param codigoTurma identificador da turma (ex.: {@code "DSM-2A"}); não pode ser nulo nem em branco
     * @param politica estratégia de desconto aplicada à mensalidade; não pode ser nula
     * @throws IllegalArgumentException se {@code aluno} ou {@code politica} forem nulos, ou se {@code codigoTurma} estiver vazio
     */
    public Matricula(Aluno aluno, String codigoTurma, PoliticaDesconto politica) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno é obrigatório para criar a matrícula.");
        }
        if (codigoTurma == null || codigoTurma.isBlank()) {
            throw new IllegalArgumentException("Código da turma é obrigatório.");
        }
        if (politica == null) {
            throw new IllegalArgumentException("Política de desconto é obrigatória.");
        }
        this.aluno = aluno;
        this.codigoTurma = codigoTurma;
        this.politica = politica;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public String getCodigoTurma() {
        return codigoTurma;
    }

    /**
     * Calcula o valor líquido da mensalidade delegando a regra à política configurada.
     *
     * @param valorBase valor bruto da mensalidade em reais (R$); deve ser maior ou igual a zero
     * @return valor final em reais (R$) com o desconto da política já aplicado
     * @throws IllegalArgumentException se {@code valorBase} for negativo
     */
    public double calcularValor(double valorBase) {
        if (valorBase < 0.0) {
            throw new IllegalArgumentException("Valor base não pode ser negativo.");
        }
        return politica.aplicar(valorBase);
    }

    @Override
    public String toString() {
        return aluno.getNome() + " em " + codigoTurma + " (" + politica.getDescricao() + ")";
    }
}