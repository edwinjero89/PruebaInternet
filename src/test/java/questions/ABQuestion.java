package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import userinterfaces.TheInternetPageUI;

import static net.serenitybdd.screenplay.questions.WebElementQuestion.the;

public class ABQuestion implements Question<String> {

    public static PageTitleQuestion text() {
        return new PageTitleQuestion();
    }

    @Override
    public String answeredBy(Actor actor) {
        return the(TheInternetPageUI.TITLE_AB)
                .answeredBy(actor)
                .getText();
    }
}