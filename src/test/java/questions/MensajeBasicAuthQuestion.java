package questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import userinterfaces.TheInternetPageUI;

public class MensajeBasicAuthQuestion {

    public static Question<String> texto() {
        return actor ->
                Text.of(TheInternetPageUI.MENSAJE_BASIC_AUTH)
                        .answeredBy(actor)
                        .trim();
    }
}