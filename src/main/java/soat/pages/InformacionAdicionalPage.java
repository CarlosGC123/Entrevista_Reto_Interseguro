package soat.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import net.thucydides.core.pages.PageObject;

public class InformacionAdicionalPage extends PageObject{

    public static final Target CAMPO_NOMBRE = Target.the("Campo para ingresar el Nombre").located(By.xpath("//*[label[text()='Nombre']]//input[@type='text' and @class='is-input peer']"));
    public static final Target CAMPO_AP_PATERNO = Target.the("Campo para ingresar el Apellido Paterno").located(By.xpath("//*[label[text()='Apellido paterno']]//input[@type='text' and @class='is-input peer']"));
    public static final Target CAMPO_AP_MATERNO = Target.the("Campo para ingresar el Apellido Materno").located(By.xpath("//*[label[text()='Apellido materno']]//input[@type='text' and @class='is-input peer']"));
    public static final Target CAMPO_CELULAR = Target.the("Campo para ingresar el numero de celular").located(By.xpath("//*[label[text()='Celular']]//input[@type='text' and @class='is-input peer']"));
    public static final Target CAMPO_SERIE = Target.the("Campo para ingresar el numero de serie").located(By.xpath("//*[label[contains(text(),'serie')]]//input[@type='text' and @class='is-input uppercase peer']"));

}
