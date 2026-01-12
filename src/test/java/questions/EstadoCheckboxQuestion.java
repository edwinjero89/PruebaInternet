package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import userinterfaces.TheInternetPageUI;

public class EstadoCheckboxQuestion  {

    public static Question<Boolean> enPosicion(int indice) {
        return actor -> TheInternetPageUI.CHECKBOXES
                .resolveAllFor(actor)
                .get(indice - 1) // pasamos de 1-based a 0-based
                .isSelected();
    }
}