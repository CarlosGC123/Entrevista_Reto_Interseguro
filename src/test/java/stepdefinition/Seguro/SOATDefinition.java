package stepdefinition.Seguro;

import interaction.EncontrarMenorYClick;
import interaction.PresionoBoton;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import soat.pages.*;
import soat.question.ElementoEsVisible;
import soat.task.DarClick;
import soat.task.EscribeTexto;
import soat.task.SeleccionaComboBox;
import soat.util.Formatos;
import soat.util.GlobalVariables;

import java.util.concurrent.TimeUnit;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class SOATDefinition {

    String monto_seguro;
    String nombre_placa;

    @When("escribo la placa del vehiculo {string}")
    public void EscriboPlacaVehiculo(String placa){
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LoginPage.CAMPO_PLACA, placa));
        nombre_placa = placa;
    }

    @When("presiono el boton {string}")
    public void PresionoElBoton(String boton_texto) {
        theActorInTheSpotlight().attemptsTo(PresionoBoton.PorTexto(boton_texto));
    }

    @When("en clase elijo {string}")
//    public void enClaseElijo(String clase) throws InterruptedException {
//        //theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_CLASE,clase));
//    }
//
//    @When("en marca elijo {string}")
//    public void enMarcaElijo(String marca) {
//        //theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_MARCA, marca));
//    }
//
//    @When("selecciono el modelo {string}")
//    public void seleccionoElModelo(String modelo) {
//        //theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_MODELO, modelo));
//    }
//
//    @When("escojo el uso {string}")
//    public void escojoElUso(String uso){
//        //theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_USO, "PARTICULAR"));
//    }

    @When("escribo el año de {string}")
    public void EscriboFecha(String fecha) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(DatosPage.CAMPO_FECHA, fecha));
    }

    @When("escribo el numero de asientos de {string}")
    public void completoElRestoDeLosDatosDelVehiculo(String nro_asientos) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(DatosPage.CAMPO_NRO_ASIENTOS,nro_asientos));
    }

    @When("escribo el numero de documento {string}")
    public void escriboElNumeroDeDocumento(String nro_docu) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(VerificacionDatosPage.CAMPO_NRO_DOCUMENTO,nro_docu));
    }

    @When("escribo un correo {string}")
    public void escriboUnCorreo(String correo) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(VerificacionDatosPage.CAMPO_CORREO, correo));
    }

    @Then("valido el mensaje de que no hay precios")
    public void validoElMensajeDeQueNoHayPrecios() {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(VerificacionDatosPage.TEXT_ERROR_NO_PRECIOS,5,3)));
    }

    @When("selecciono el seguro mas economico")
    public void seleccionoElSeguroMasEconomico() {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(PreciosSeguroPage.TABLA_PRECIOS,15,2)));
        theActorInTheSpotlight().attemptsTo(
                EncontrarMenorYClick.enTabla(
                        PreciosSeguroPage.TABLA_PRECIOS,
                        "//*[@class='flex justify-center gap-1 items-center soat-text-secondary']//span[@id='__main_baseprice_block_value']",
                        "//*[@type='button'][contains(text(),'LO QUIERO')]"
                )
        );
        monto_seguro = GlobalVariables.precio;
    }

    @When("completo la informacion adicional")
    public void completoLaInformacionAdicional() {
        theActorInTheSpotlight().attemptsTo(
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_NOMBRE,"FEDERICO"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_AP_PATERNO,"SANCHEZ"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_AP_MATERNO,"PEREZ"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_CELULAR, "984116698"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_SERIE,"ASD1223445678")
        );
    }

    @When("para la opcion {string} elijo {string}")
    public void paraLaOpcionElijo(String opcion, String opcion_elegida) throws InterruptedException {
        theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(opcion,opcion_elegida));
        TimeUnit.SECONDS.sleep(2);
    }

    @When("doy click al boton Continuar")
    public void doyClickAlBotonContinuar() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(DatosPage.BOTON_CONTINUAR));
    }

    @When("presiono el boton de Pagar")
    public void presionoElBotonDePagar() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(InformacionAdicionalPage.BOTON_PAGAR));
    }

    @Then("valido que se muestre el monto del seguro")
    public void validoQueSeMuestreElMontoDelSeguro() {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(
                Target.the("Monto del seguro").located(By.xpath(
                        "//div[@class='flex-auto xl:w-full pb-6 md:pb-0 lg:relative']//span[@class='text-3xl lg:text-2xl flex gap-2 font-semibold soat-text-secondary']//*[contains(text(),'S/"+monto_seguro+"')]")),
                        5,
                        3)));
        System.out.println("Se valida correctamente el monto de : S/" + monto_seguro );
    }

    @When("presiono continuar")
    public void confirmoLosDatosParaContinuar() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(ConfirmarDatos.BOTON_CONTINUAR));
    }

    @Then("valido el monto en el resumen de la compra")
    public void validoElMontoEnElResumenDeLaCompra() throws InterruptedException {
        TimeUnit.SECONDS.sleep(3);
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(
                Target.the("Monto del seguro").located(By.xpath(
                        "//span[@class='text-3xl lg:text-2xl flex gap-2 font-semibold soat-text-secondary']//*[contains(text(),'S/"+monto_seguro+"')]")),
                5,
                3)));
        System.out.println("Se valida correctamente el monto de : S/" + monto_seguro +" en el resumen de compra.");

    }

    @Then("valido que se muestre la placa")
    public void validoQueSeMuestreLaPlaca() {
        String placaFormateada = Formatos.FormatearPlaca(nombre_placa);
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(
                        Target.the("Placa en contenedor de nombre : " + placaFormateada).located(By.xpath("//*[contains(text(),'"+placaFormateada+"')]")),5,3)));
        System.out.println("Se valida correctamente la placa a registrar con nombre " + placaFormateada );

    }
}
