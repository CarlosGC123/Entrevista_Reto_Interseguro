package soat.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import net.thucydides.core.pages.PageObject;

public class DatosPage extends PageObject{

    public static final Target CBOX_CLASE = Target.the("Combo box de Clase").located(By.xpath("//label[@class='is-input-label' and text()='Clase']/preceding-sibling::input[@class='is-input peer']"));
    public static final Target CBOX_MARCA = Target.the("Combo box de Marca").located(By.xpath("//*[input[@class='is-input peer']]//*[contains(text(),'Marca')]"));
    public static final Target CBOX_MODELO = Target.the("Combo box de Modelo").located(By.xpath("//*[input[@class='is-input peer']]//*[contains(text(),'Modelo')]"));
    public static final Target CBOX_USO = Target.the("Combo box de Clase").located(By.xpath("//*[input[@class='is-input peer']]//*[contains(text(),'Uso')]"));
    public static final Target CAMPO_FECHA = Target.the("Campo para ingresar el año").located(By.xpath("//*[label[text()='Año']]//input[@type='text' and @class='is-input peer']"));
    public static final Target CAMPO_NRO_ASIENTOS = Target.the("Campo para ingresar el numero de asientos").located(By.xpath("//*[label[contains(text(),'de asientos')]]//input[@type='text' and @class='is-input peer']"));
    public static final Target CBOX_DEPARTAMENTO = Target.the("Combo box de Departamento").located(By.xpath("//*[input[@class='is-input peer']]//*[contains(text(),'Departamento')]"));
    public static final Target CBOX_PROVINCIA = Target.the("Combo box de Provincia").located(By.xpath("//*[input[@class='is-input peer']]//*[contains(text(),'Provincia')]"));
    public static final Target CBOX_DISTRITO = Target.the("Combo box de Distrito").located(By.xpath("//*[input[@class='is-input peer']]//*[contains(text(),'Departamento')]"));
    public static final Target BOTON_CONTINUAR = Target.the("Boton para continuar").located(By.xpath("//button[@type='button' and contains(text(),'CONTINUAR') and @class='hidden md:block w-full btn-secondary']"));

}
