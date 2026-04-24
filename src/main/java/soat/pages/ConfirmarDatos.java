package soat.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import net.thucydides.core.pages.PageObject;

public class ConfirmarDatos extends PageObject{

    public static final Target BOTON_CONTINUAR = Target.the("Boton para Continuar").located(By.xpath("//*[@class='w-[90%] md:mt-2 md:mx-3 lg:mt-0 btn-secondary']"));

}
