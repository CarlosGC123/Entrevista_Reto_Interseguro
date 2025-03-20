package stepdefinition.Login;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class LoginDefinition {

    @Managed
    WebDriver navegador;

    @Step(shared = true)
    Actor actor = Actor.named("Usuario");

    @Given("se ingresa a la pagina de SOAT")
    public void IngresoPaginaSOAT(){
        theActorCalled(actor.getName().wasAbleTo();



    }


}
