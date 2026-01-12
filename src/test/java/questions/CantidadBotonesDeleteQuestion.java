package questions;

import net.serenitybdd.screenplay.Question;
import userinterfaces.TheInternetPageUI;

public class CantidadBotonesDeleteQuestion {

    public static Question<Integer> total() {
        return actor ->
                TheInternetPageUI.BTN_DELETE
                        .resolveAllFor(actor)
                        .size();
    }
}