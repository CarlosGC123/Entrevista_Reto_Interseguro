package soat.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.By;
import soat.question.ElementoEsClickable;
import soat.question.ElementoEsVisible;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class SeleccionaComboBox implements Task {

    private final String optionText;
    private final Target combobox;

    public SeleccionaComboBox(String optionText, Target combobox) {
        this.optionText = optionText;
        this.combobox = combobox;
    }

    public static SeleccionaComboBox EnElElemento(Target combobox, String optionText){
        return Tasks.instrumented(SeleccionaComboBox.class, optionText, combobox);
    }

    @Override
    public <T extends Actor> void performAs(T actor){

            actor.should(seeThat(ElementoEsVisible.EnElPage(combobox, 20, 1)));
            actor.should(seeThat(ElementoEsClickable.EnElPage(combobox,5,3)));
            //Extraer la propiedad texto del actor
            String texto_combobox = combobox.resolveFor(actor).getText();
            System.out.println("Texto mostrado en pantalla: " + texto_combobox);
            // Lógica para validar si el texto del actor coincide con lo que se desea seleccionar
            // OBS: Si la opción ya está seleccionada no se hace nada
            if (!texto_combobox.contains(optionText)) {
                try {
                    System.out.println("Al ser diferente, se seleccionará la opción : " + optionText);

                    //Clic al combo box para desplegar las opciones
                    actor.attemptsTo(DarClick.enElElemento(combobox));

                    //Transforma el string que se desea seleccionar en un elemento xpath
                    Target opcion_contenedor= Target.the("Opcion : " + optionText).located(By.xpath("//*[contains(text(),'"+ optionText +"')]"));

                    //Clic en la opción deseada
                    actor.attemptsTo(DarClick.enElElemento(opcion_contenedor));

                    //Extraer la propiedad texto del actor para mostrar
                    String opcion_elegida = opcion_contenedor.resolveFor(actor).getText();
                    System.out.println("Opcion que se eligio: " + opcion_elegida);
                } catch (Exception e) {
                    System.out.println("No se pudo seleccionar la opción: " + optionText);
                }
            }
    }
}
