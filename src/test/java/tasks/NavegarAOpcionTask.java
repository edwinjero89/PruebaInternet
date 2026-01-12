package tasks;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class NavegarAOpcionTask implements Task {

    private final String opcion;

    public NavegarAOpcionTask(String opcion) {
        this.opcion = opcion;
    }

    public static NavegarAOpcionTask conNombre(String opcion) {
        return Tasks.instrumented(NavegarAOpcionTask.class, opcion);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(By.linkText(opcion))
        );
    }
}