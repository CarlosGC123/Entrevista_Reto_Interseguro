package soat.pages;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {

    public static final Target CAMPO_PLACA = Target.the("Campo para ingresar la placa").located(By.xpath("//*[@id='plate']"));
    public static final Target BOTON_CONOCE_MAS = Target.the("Boton que indica 'Conoce más'").located(By.xpath("/*[@type='button' and @class='text-sm float-right flex items-center text-primary']"));
    public static final Target BOTON_COTIZAR_AHORA = Target.the("Boton para cotizar ahora").located(By.xpath("//*[@type='button' and @class='w-full shadow-lg btn-secondary']//*[contains(text(),'COTIZAR AHORA')]"));
    public static final Target TEXT_ERROR_6_CARACTERES = Target.the("Texto de error de placa diferente a 6 caracteres").located(By.xpath("//*[contains(text(),'debe tener 6 caracteres')]"));

}
