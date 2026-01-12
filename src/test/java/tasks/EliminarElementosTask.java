package tasks;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.TheInternetPageUI;

public class EliminarElementosTask implements Task {

    private final int cantidad;

    public EliminarElementosTask(int cantidad) {
        this.cantidad = cantidad;
    }

    public static EliminarElementosTask cantidad(int cantidad) {
        return Tasks.instrumented(EliminarElementosTask.class, cantidad);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        for (int i = 0; i < cantidad; i++) {
            actor.attemptsTo(
                    Click.on(TheInternetPageUI.BTN_DELETE_ELEMENT)
            );
            try {
                Thread.sleep(3000); // 10 segundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}