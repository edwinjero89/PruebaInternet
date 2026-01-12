package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import questions.EstadoCheckboxQuestion;
import tasks.CambiarEstadoCheckboxTask;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.equalTo;


public class CheckboxesStepDefinitions {

    @Cuando("cambia el estado del checkbox numero {int}")
    public void cambiaElEstadoDelCheckboxNumero(int indice) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(CambiarEstadoCheckboxTask.enPosicion(indice));
    }

    @Entonces("el checkbox numero {int} deberia estar marcado")
    public void elCheckboxDeberiaEstarMarcado(int numero) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        EstadoCheckboxQuestion.enPosicion(numero),
                        equalTo(true)
                )
        );
    }
}