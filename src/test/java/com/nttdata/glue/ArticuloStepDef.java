package com.nttdata.glue;

import com.nttdata.steps.ArticuloStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class ArticuloStepDef {

    @Steps
    ArticuloStep articulo;

    @Given("la url {string} del servicio")
    public void laUrlDelServicio(String url) {
        articulo.definirurl(url);
    }

    @When("hago la consulta de los articulos")
    public void hagoLaConsultaDeLosArticulos() {
        articulo.consultaArtuculos();
    }

    @Then("imprimo los articulos")
    public void imprimoLosArticulos() {
        articulo.imprimirArticulos();
    }

    @Then("hago la consulta de la mascota con el id")
    public void hagoLaConsultaDeLaMascotaConElId() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
