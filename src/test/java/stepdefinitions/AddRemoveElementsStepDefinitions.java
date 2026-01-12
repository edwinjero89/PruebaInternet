package stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import questions.CantidadBotonesDeleteQuestion;
import tasks.AgregarElementosTask;
import tasks.EliminarElementosTask;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class AddRemoveElementsStepDefinitions {

    @Cuando("agrega {int} elementos")
    public void agregaElementos(int cantidad) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(AgregarElementosTask.cantidad(cantidad));
    }

    @Entonces("debería visualizar {int} botones Delete")
    public void deberiaVisualizarBotonesDelete(int cantidad) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(CantidadBotonesDeleteQuestion.total(), equalTo(cantidad))
        );
    }
    @Cuando("eliminar {int} elementos")
    public void eliminarElementos(int cantidad) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(EliminarElementosTask.cantidad(cantidad));
    }
}