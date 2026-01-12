package tasks;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import userinterfaces.TheInternetPageUI;

public class AgregarElementosTask implements Task {

    private final int cantidad;

    public AgregarElementosTask(int cantidad) {
        this.cantidad = cantidad;
    }

    public static AgregarElementosTask cantidad(int cantidad) {
        return Tasks.instrumented(AgregarElementosTask.class, cantidad);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        for (int i = 0; i < cantidad; i++) {
            actor.attemptsTo(
                    Click.on(TheInternetPageUI.BTN_ADD_ELEMENT)
            );
            try {
                Thread.sleep(2000); // 10 segundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}