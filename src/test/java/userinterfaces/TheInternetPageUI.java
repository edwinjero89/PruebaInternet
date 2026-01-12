package userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class TheInternetPageUI {

    public static final Target TITLE = Target.the("Titulo principal")
            .locatedBy("//h1[text()='Welcome to the-internet']");

    public static final Target TITLE_AB = Target.the("Titulo A/B variation")
            .locatedBy("//h3[text()='A/B Test Control']");

    public static final Target BTN_ADD_ELEMENT =
            Target.the("Botón agregar Element")
                    .located(By.xpath("//button[text()='Add Element']"));

    public static final Target BTN_DELETE_ELEMENT =
            Target.the("Botón eliminar Element")
                    .located(By.xpath("//button[text()='Delete']"));

    public static final Target BTN_DELETE =
            Target.the("Botones Delete")
                    .located(By.cssSelector("button.added-manually"));

    public static final Target MENSAJE_BASIC_AUTH =
            Target.the("mensaje de autenticación exitosa")
                    .locatedBy("//h3[text()='Basic Auth']");

    public static final Target CHECKBOXES =
            Target.the("lista de checkboxes")
                    .located(By.cssSelector("#checkboxes input[type='checkbox']"));
}