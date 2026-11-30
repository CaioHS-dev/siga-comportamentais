package siga;

/**
 * Contrato Strategy para políticas de desconto aplicáveis ao valor base de uma mensalidade.
 */
public interface PoliticaDesconto {

    /**
     * Calcula o valor líquido da mensalidade após a aplicação desta política de desconto.
     *
     * @param valorBase valor bruto da mensalidade em reais (R$); deve ser maior ou igual a zero
     * @return valor final a pagar em reais (R$), com o desconto já deduzido
     */
    double aplicar(double valorBase);

    /**
     * Retorna a descrição legível da política para exibição em comprovantes e logs.
     *
     * @return texto não nulo identificando o tipo de desconto e, quando houver, o percentual aplicado
     */
    String getDescricao();
}