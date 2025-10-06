package com.nttdata.glue;

import com.nttdata.steps.LoginStep;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class LoginStepDef {
    @Steps
    LoginStep loginStep;

    @When("inicio sesion con el username {string} y la contraseña {string}")
    public void inicioSesionConElUsernameYLaContraseña(String username, String password) {
        loginStep.login(username, password);
    }

    @Then("el codigo de respuesta de inicio de sesion es {int}")
    public void elCodigoDeRespuestaDeInicioDeSesionEs(int statusCode) {
        loginStep.validarCodigoRespuesta(statusCode);
    }
}
