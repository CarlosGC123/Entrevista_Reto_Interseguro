package soat.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.By;
import soat.question.ElementoEsClickable;
import soat.question.ElementoEsVisible;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class SeleccionaComboBox implements Task {

    private final String opcion_elegir;
    private final String combobox;

    public SeleccionaComboBox(String opcion_elegir, String combobox) {
        this.opcion_elegir = opcion_elegir;
        this.combobox = combobox;
    }

    public static SeleccionaComboBox EnElElemento(String combobox, String optionText){
        return Tasks.instrumented(SeleccionaComboBox.class, optionText, combobox);
    }

    @Override
    public <T extends Actor> void performAs(T actor){

            //Asignando un target dinamico
            Target target_combobox = Target.the("Target del combo box : " + combobox).located(By.xpath("//label[@class='is-input-label' and contains(text(),'"+combobox+"')]/preceding-sibling::input[@class='is-input peer']"));

            //Garantizando la utilización del combobox
            actor.should(seeThat(ElementoEsVisible.EnElPage(target_combobox, 20, 1)));
            actor.should(seeThat(ElementoEsClickable.EnElPage(target_combobox,10,1)));

            //Extraer la propiedad texto del actor
            String texto_combobox = target_combobox.resolveFor(actor).getText();
            System.out.println("Texto mostrado en pantalla: " + texto_combobox);

            // Lógica para validar si el texto del actor coincide con lo que se desea seleccionar
            // OBS: Si la opción ya está seleccionada no se hace nada
            if (!texto_combobox.contains(opcion_elegir)) {
                try {
                    System.out.println("Al ser diferente, se seleccionará la opción : " + opcion_elegir);

                    //Clic al combo box para desplegar las opciones
                    actor.attemptsTo(DarClick.enElElemento(target_combobox));

                    //Transforma el string que se desea seleccionar en un elemento xpath
                    Target opcion_contenedor= Target.the("Opcion : " + opcion_elegir).located(By.xpath("//*[contains(text(),'"+ opcion_elegir +"')]"));

                    //Clic en la opción deseada
                    actor.attemptsTo(DarClick.enElElemento(opcion_contenedor));

                    //Extraer la propiedad texto del actor para mostrar
                    String opcion_elegida = opcion_contenedor.resolveFor(actor).getText();
                    System.out.println("Opcion que se eligio: " + opcion_elegida);
                } catch (Exception e) {
                    System.out.println("No se pudo seleccionar la opción: " + opcion_elegir);
                }
            }
    }
}
