package soat.pages;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class PreciosSeguroPage extends PageObject{

    public static final Target TABLA_PRECIOS = Target.the("Tabla que contiene todos los precios").located(By.xpath("//*[@class='col-span-6 grid grid-cols-3 gap-3']"));
    public static final Target PRECIOS = Target.the("Precios de seguro").located(By.xpath("//*[@class='flex justify-center gap-1 items-center soat-text-secondary']//span[@id='__main_baseprice_block_value']"));

}
