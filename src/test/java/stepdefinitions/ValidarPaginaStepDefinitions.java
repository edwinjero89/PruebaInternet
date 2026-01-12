package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import questions.ABQuestion;
import questions.PageTitleQuestion;
import tasks.NavegarAOpcionTask;
import tasks.OpenTheInternetPageTask;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class ValidarPaginaStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Edwin");
    }

    @Cuando("que el usuario accede a la pagina The Internet")
    public void queElUsuarioAccedeALaPagina() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(OpenTheInternetPageTask.open());
    }

    @Cuando("navega a la opcion {string}")
    public void navegaALaOpcion(String opcion) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                NavegarAOpcionTask.conNombre(opcion)
        );
    }

    @Entonces("debería visualizar el titulo {string}")
    public void deberiaVisualizarElTitulo(String titulo) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(PageTitleQuestion.text(), equalTo(titulo)));
    }

    @Entonces("debería visualizar el encabezado {string}")
    public void deberiaVisualizarElEncabezado(String titulo) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ABQuestion.text(), equalTo(titulo))
        );
    }
}