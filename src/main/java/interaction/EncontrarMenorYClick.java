package interaction;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import net.serenitybdd.core.pages.ListOfWebElementFacades;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;



import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.core.pages.ListOfWebElementFacades;
import org.openqa.selenium.By;

public class EncontrarMenorYClick implements Task {

    private final Target tabla;
    private final String columnaNumericaXPath;
    private final String columnaClickXPath;

    public EncontrarMenorYClick(Target tabla, String columnaNumericaXPath, String columnaClickXPath) {
        this.tabla = tabla;
        this.columnaNumericaXPath = columnaNumericaXPath;
        this.columnaClickXPath = columnaClickXPath;
    }

    public static EncontrarMenorYClick enTabla(Target tabla, String columnaNumericaXPath, String columnaClickXPath) {
        return new EncontrarMenorYClick(tabla, columnaNumericaXPath, columnaClickXPath);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        ListOfWebElementFacades filas = tabla.resolveAllFor(actor);
        int menorNumero = Integer.MAX_VALUE;
        WebElementFacade menorElemento = null;
        WebElementFacade elementoClick = null;

        try {
            for (WebElementFacade fila : filas) {
                WebElementFacade columnaNumerica = fila.findBy(By.xpath(columnaNumericaXPath));
                String texto = columnaNumerica.getText().replace(",", ""); // Elimina comas para la conversión
                int numero = Integer.parseInt(texto);

                if (numero < menorNumero) {
                    menorNumero = numero;
                    menorElemento = fila.findBy(By.xpath(columnaNumericaXPath));
                    elementoClick = fila.findBy(By.xpath(columnaClickXPath));
                }
            }

            if (elementoClick != null) {
                elementoClick.click();

            } else {
                throw new AssertionError("No se encontró ningún elemento con un número válido.");
            }
        } catch (NumberFormatException e) {
            throw new AssertionError("Error: Uno de los elementos no contiene un número válido.", e);
        } catch (Exception e) {
            throw new AssertionError("Ocurrió un error: " + e.getMessage(), e);
        }
    }
}
