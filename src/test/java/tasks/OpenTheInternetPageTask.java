package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenTheInternetPageTask implements Task {

    public static OpenTheInternetPageTask open() {
        return instrumented(OpenTheInternetPageTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://the-internet.herokuapp.com/")
        );
        try {
            Thread.sleep(3000); // 10 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
