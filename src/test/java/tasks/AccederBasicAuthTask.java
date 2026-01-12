package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AccederBasicAuthTask implements Task {

    private final String usuario;
    private final String clave;

    public AccederBasicAuthTask(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static AccederBasicAuthTask conCredenciales(String usuario, String clave) {
        return Tasks.instrumented(AccederBasicAuthTask.class, usuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://" + usuario + ":" + clave + "@the-internet.herokuapp.com/basic_auth")
        );
    }
}