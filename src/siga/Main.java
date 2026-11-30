package siga;

/**
 * Ponto de entrada do módulo de padrões comportamentais do SIGA.
 * Demonstra a convergência de descontos via Strategy e a resiliência
 * das reações pós-matrícula via Observer.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Aula 12: Strategy e Observer (Refatorado) ===");

        Aluno bolsista = new Aluno("2024001", "Maria Silva");
        Aluno egresso = new Aluno("2024003", "Ana Pereira");

        double valorBase = 800.00;
        GeradorBoleto gerador = new GeradorBoleto();

        System.out.println("\n1) Valores calculados com padrao Strategy (Matricula e Boleto convergentes)");
        Matricula matBolsista = new Matricula(bolsista, "DSM-2A", new DescontoBolsista());
        System.out.printf("   %-14s matricula: R$ %.2f%n", bolsista.getNome(), matBolsista.calcularValor(valorBase));
        gerador.emitir(matBolsista, valorBase);

        Matricula matEgresso = new Matricula(egresso, "DSM-2A", new DescontoEgresso());
        System.out.printf("   %-14s matricula: R$ %.2f%n", egresso.getNome(), matEgresso.calcularValor(valorBase));
        gerador.emitir(matEgresso, valorBase);

        System.out.println("\n2) Padrao Observer (Reacoes blindadas e quinta reacao adicionada)");
        PublicadorMatricula publicador = new PublicadorMatricula();
        publicador.registrar(new NotificadorEmail());
        publicador.registrar(new PainelVagas());
        publicador.registrar(new AvisoCoordenacao());
        publicador.registrar(new RegistroAuditoria());
        publicador.registrar(new EstatisticasOcupacao());

        FachadaMatricula fachada = new FachadaMatricula(publicador);

        fachada.matricular(egresso, "DSM-2B", new DescontoEgresso());
    }
}