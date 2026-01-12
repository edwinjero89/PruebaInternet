package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.TheInternetPageUI;

public class CambiarEstadoCheckboxTask implements Task {

    private final int indice;

    public CambiarEstadoCheckboxTask(int indice) {
        this.indice = indice - 1;
    }

    public static CambiarEstadoCheckboxTask enPosicion(int indice) {
        return Tasks.instrumented(CambiarEstadoCheckboxTask.class, indice);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(TheInternetPageUI.CHECKBOXES.resolveAllFor(actor).get(indice))
        );
    }
}