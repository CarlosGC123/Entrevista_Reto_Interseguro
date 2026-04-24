package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import soat.task.DarClick;

public class PresionoBoton implements Task {

    private final String texto;

    public PresionoBoton(String texto) {
        this.texto=texto;
    }

    public static PresionoBoton PorTexto(String texto) {
        return new PresionoBoton(texto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target BOTON_POR_TEXTO = Target.the("Botón por texto : " + texto ).located(By.xpath("//*[@type='button']//*[contains(text(),'"+texto+"')]"));
        actor.attemptsTo(DarClick.enElElemento(BOTON_POR_TEXTO));
    }


}
