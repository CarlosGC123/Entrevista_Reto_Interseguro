package soat.pages;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class VerificacionDatosPage extends PageObject{

    public static final Target CAMPO_NRO_DOCUMENTO= Target.the("Campo para ingresar el numero de documento").located(By.xpath("//*[label[contains(text(),'documento')]]//input[@type='text' and @class='is-input rounded-left-0 peer']"));
    public static final Target CAMPO_CORREO = Target.the("Campo para ingresar el correo electronico").located(By.xpath("//*[label[contains(text(),'Correo')]]//input[@type='email' and @class='is-input peer']"));
    public static final Target TEXT_ERROR_NO_PRECIOS = Target.the("Mensaje de error de que no hay precios").located(By.xpath("//*[contains(text(),'No tenemos un precio')]"));

}
