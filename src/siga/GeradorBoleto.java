package siga;

/**
 * Serviço responsável pela emissão do boleto de mensalidade a partir do valor
 * calculado pela própria {@link Matricula}, garantindo consistência financeira.
 */
public class GeradorBoleto {

    /**
     * Emite no console o resumo do boleto utilizando o valor líquido calculado pela matrícula.
     *
     * @param matricula matrícula de referência com a política de desconto vinculada; não pode ser nula
     * @param valorBase valor bruto da mensalidade em reais (R$); deve ser maior ou igual a zero
     * @throws IllegalArgumentException se {@code matricula} for nula ou se {@code valorBase} for negativo
     */
    public void emitir(Matricula matricula, double valorBase) {
        if (matricula == null) {
            throw new IllegalArgumentException("Matrícula é obrigatória para emitir o boleto.");
        }
        double valor = matricula.calcularValor(valorBase);
        System.out.printf("   [boleto] %s: R$ %.2f%n", matricula.getAluno().getNome(), valor);
    }
}