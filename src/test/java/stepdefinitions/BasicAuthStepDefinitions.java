package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import questions.MensajeBasicAuthQuestion;
import tasks.AccederBasicAuthTask;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class BasicAuthStepDefinitions {

    @Cuando("ingresa las credenciales {string} y {string}")
    public void ingresaLasCredenciales(String usuario, String clave) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(AccederBasicAuthTask.conCredenciales(usuario, clave));
    }

    @Entonces("debería visualizar el mensaje de acceso exitoso")
    public void validarMensajeExitoso() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        MensajeBasicAuthQuestion.texto(),
                        containsString("Basic Auth")
                )
        );
    }
}