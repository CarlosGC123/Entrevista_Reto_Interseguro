package stepdefinition.Login;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import net.thucydides.core.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;
import soat.task.CargarPaginaPrincipal;
import soat.pages.LoginPage;
import soat.question.ElementoEsVisible;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginDefinition {

    @Managed
    WebDriver navegador;

    @Steps(shared = true)

     Actor actor = Actor.named("Usuario");

    //Configurando el actor
    @Before
    public void configuracionInicial(){
        setTheStage(new OnlineCast());
    }

    private static EnvironmentVariables environmentVariables;

    @Given("se ingresa a la pagina de SOAT")
    public void IngresoPaginaSOAT() {
        theActorCalled(actor.getName()).wasAbleTo(
                CargarPaginaPrincipal.EnLaUrl(
                        navegador,
                        EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("link"),
                        LoginPage.CAMPO_PLACA,
                        10,
                        1
                )
        );
    }

    @Then("valido la carga correcta de la pagina de Interseguro")
    public void ValidoCargaCorrectaPaginaInterseguro () {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LoginPage.BOTON_COTIZAR_AHORA, 10, 1)));
        }

    @Then("valido el mensaje de error por caracteres diferente de 6")
    public void validoElMensajeDeErrorPorCaracteresDiferenteDe() {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(LoginPage.TEXT_ERROR_6_CARACTERES,10,2)));
    }
}
