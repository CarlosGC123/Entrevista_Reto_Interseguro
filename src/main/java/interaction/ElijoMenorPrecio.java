package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.core.pages.WebElementFacade;
import soat.question.ElementoEsVisible;
import soat.task.DarClick;

import java.util.List;

public class ElijoMenorPrecio implements Task {

    private final Target target;

    public ElijoMenorPrecio(Target target) {
        this.target = target;
    }

    public static ElijoMenorPrecio enElTarget(Target target) {
        return new ElijoMenorPrecio(target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if (ElementoEsVisible.EnElPage(target, 10, 3).answeredBy(actor)) {
            try {
                List<WebElementFacade> elementos = target.resolveAllFor(actor);
                int menorNumero = Integer.MAX_VALUE;
                WebElementFacade menorElemento = null;

                for (WebElementFacade elemento : elementos) {
                    String texto = elemento.getText();
                    int numero = Integer.parseInt(texto);

                    if (numero < menorNumero) {
                        menorNumero = numero;
                        menorElemento = elemento;
                    }
                }

                if (menorElemento != null) {
                    menorElemento.click();
                } else {
                    throw new AssertionError("No se encontro ningun elemento con un numero valido.");
                }
            } catch (NumberFormatException e) {
                throw new AssertionError("Error : Uno de los elementos no contiene un numero valido.", e);
            } catch (Exception e) {
                throw new AssertionError("Ocurrio un error : " + e.getMessage(), e);
            }
        }
    }
}
