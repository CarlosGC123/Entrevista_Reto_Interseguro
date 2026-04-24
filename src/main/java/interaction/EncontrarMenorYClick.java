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
import soat.util.GlobalVariables;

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

        //Defino lista de elementos web hechos por el actor
        ListOfWebElementFacades columnas = tabla.resolveAllFor(actor);

        //Iniciliazo con un valor maximo
        int menorNumero = Integer.MAX_VALUE;

        //Inicializo el elemento objetivo
        WebElementFacade elementoClick = null;

        try {
            System.out.println("Numero de columnas encontradas: " + columnas.size());
            for (WebElementFacade columna : columnas) {
                WebElementFacade columnaNumerica = columna.findBy(By.xpath(columnaNumericaXPath));
                String texto = columnaNumerica.getText().replace(",", ""); // Elimina comas para la conversión
                int numero = Integer.parseInt(texto);
                System.out.println("Numero encontrado: " + numero);

                if (numero < menorNumero) {
                    menorNumero = numero;
                    elementoClick = columna.findBy(By.xpath(columnaClickXPath));
                }
            }

            if (elementoClick != null) {
                System.out.println("Menor numero encontrado: " + menorNumero);
                GlobalVariables.precio = String.valueOf(menorNumero);
                elementoClick.click();

            } else {
                throw new AssertionError("No se encontro ningun elemento con un numero valido.");
            }
        } catch (NumberFormatException e) {
            throw new AssertionError("Error: Uno de los elementos no contiene un numero valido.", e);
        } catch (Exception e) {
            throw new AssertionError("Ocurrio un error: " + e.getMessage(), e);
        }
    }
}
