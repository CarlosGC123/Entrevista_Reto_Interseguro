package soat.question;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.targets.Target;

import java.util.concurrent.TimeUnit;

public class ElementoEsVisible implements Question<Boolean> {

    // Atributos de la clase
    private final Target target;
    private final int reintentosMax;
    private final long tiempoEspera;

    //Constructor de la clase
    public ElementoEsVisible(Target target, int reintentosMax, long tiempoEspera) {
        this.target = target;
        this.reintentosMax = reintentosMax;
        this.tiempoEspera = tiempoEspera;
    }



    /*

     * Metodo que retorna una instancia de la clase

     * @param target

     * @param reintentosMax

     * @param tiempoEspera

     * @return

     */

    public static ElementoEsVisible EnElPage(Target target, int reintentosMax, long tiempoEspera) {

        return new ElementoEsVisible(target,reintentosMax,tiempoEspera);

    }



    /*

     * Metodo que verifica si un

     * elemento es visible en la página con reintentos

     * @param actor

     * @return

     */

    @Override

    public Boolean answeredBy(Actor actor) {

        int contador = 0;

        int intento = contador+1;

        while (contador < reintentosMax) {

            try {

                System.out.println("Intentando encontrar el elemento: " + target.getName());

                if (target.resolveFor(actor).isDisplayed()) {

                    System.out.println("Elemento encontrado: " + target.getName());

                    return true;

                }

            } catch (Exception e) {

                System.out.println("Reintento número: " + intento);

            }

            contador++;

            intento++;

            try {

                TimeUnit.SECONDS.sleep(tiempoEspera);

            } catch (InterruptedException ie) {

                Thread.currentThread().interrupt();

                System.out.println("Tiempo interrumpido: " + ie.getMessage());

            }

        }

        return false;

    }

}
