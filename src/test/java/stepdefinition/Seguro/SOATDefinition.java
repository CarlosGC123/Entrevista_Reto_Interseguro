package stepdefinition.Seguro;

import interaction.ElijoMenorPrecio;
import interaction.EncontrarMenorYClick;
import interaction.PresionoBoton;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import soat.pages.*;
import soat.question.ElementoEsVisible;
import soat.task.EscribeTexto;
import soat.task.SeleccionaComboBox;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class SOATDefinition {

    @When("escribo la placa del vehiculo {string}")
    public void EscriboPlacaVehiculo(String placa){
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LoginPage.CAMPO_PLACA, placa));
    }

    @When("presiono el boton {string}")
    public void PresionoElBoton(String boton_texto) {
        theActorInTheSpotlight().attemptsTo(PresionoBoton.PorTexto(boton_texto));
    }

    @When("en clase elijo {string}")
    public void enClaseElijo(String clase) {
        theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_CLASE,clase));
    }

    @When("en marca elijo {string}")
    public void enMarcaElijo(String marca) {
        theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_MARCA, marca));
    }

    @When("selecciono el modelo {string}")
    public void seleccionoElModelo(String modelo) {
        theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_MODELO, modelo));
    }

    @When("escojo el uso {string}")
    public void escojoElUso(String uso){
        theActorInTheSpotlight().attemptsTo(SeleccionaComboBox.EnElElemento(DatosPage.CBOX_USO, "PARTICULAR"));
    }

    @When("escribo el año de {string}")
    public void EscriboFecha(String fecha) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(DatosPage.CAMPO_FECHA, fecha));
    }

    @When("completo el resto de los datos del vehiculo")
    public void completoElRestoDeLosDatosDelVehiculo() {
        theActorInTheSpotlight().attemptsTo(
                EscribeTexto.enElElemento(DatosPage.CAMPO_NRO_ASIENTOS,"5"),
                SeleccionaComboBox.EnElElemento(DatosPage.CBOX_DEPARTAMENTO, "LIMA"),
                SeleccionaComboBox.EnElElemento(DatosPage.CBOX_PROVINCIA, "LIMA"),
                SeleccionaComboBox.EnElElemento(DatosPage.CBOX_DISTRITO,"SAN MIGUEL")
                );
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
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(PreciosSeguroPage.TABLA_PRECIOS,10,3)));
        theActorInTheSpotlight().attemptsTo(
                EncontrarMenorYClick.enTabla(
                        PreciosSeguroPage.TABLA_PRECIOS,
                        "//*[@class='flex justify-center gap-1 items-center soat-text-secondary']//span[@id='__main_baseprice_block_value']",
                        "//*[@type='button'][contains(text(),'LO QUIERO')]"
                )
        );
    }

    @When("completo la informacion adicional")
    public void completoLaInformacionAdicional() {
        theActorInTheSpotlight().attemptsTo(
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_NOMBRE,"A"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_AP_PATERNO,"B"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_AP_MATERNO,"C"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_CELULAR, "987654321"),
                EscribeTexto.enElElemento(InformacionAdicionalPage.CAMPO_SERIE,"ASD12234DSFSAD")
        );
    }
}
