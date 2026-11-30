package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Gerencia os inscritos no evento de matrícula (padrão Observer) e distribui
 * notificações de forma resiliente a falhas individuais.
 */
public class PublicadorMatricula {

    private final List<OuvinteMatricula> ouvintes = new ArrayList<>();

    /**
     * Registra um ouvinte para receber notificações das próximas matrículas efetivadas.
     *
     * @param ouvinte componente que implementa {@link OuvinteMatricula}; não pode ser nulo
     * @throws IllegalArgumentException se {@code ouvinte} for nulo
     */
    public void registrar(OuvinteMatricula ouvinte) {
        if (ouvinte == null) {
            throw new IllegalArgumentException("Ouvinte não pode ser nulo.");
        }
        ouvintes.add(ouvinte);
    }

    /**
     * Remove um ouvinte previamente registrado; se não estiver inscrito, a lista permanece inalterada.
     *
     * @param ouvinte instância a ser desvinculada das notificações futuras
     */
    public void remover(OuvinteMatricula ouvinte) {
        ouvintes.remove(ouvinte);
    }

    /**
     * Notifica todos os ouvintes cadastrados no momento da chamada sobre uma nova matrícula.
     * A notificação percorre uma cópia defensiva da lista e captura exceções individuais
     * registrando a falha no console, impedindo que um ouvinte com erro bloqueie os demais.
     *
     * @param matricula matrícula recém-efetivada a ser divulgada; não pode ser nula
     * @throws IllegalArgumentException se {@code matricula} for nula
     */
    public void publicar(Matricula matricula) {
        if (matricula == null) {
            throw new IllegalArgumentException("Matrícula não pode ser nula ao publicar evento.");
        }

        List<OuvinteMatricula> copia = new ArrayList<>(ouvintes);

        for (OuvinteMatricula ouvinte : copia) {
            try {
                ouvinte.aoMatricular(matricula);
            } catch (Exception e) {
                System.out.println("   [erro no ouvinte] " + e.getMessage());
            }
        }
    }
}