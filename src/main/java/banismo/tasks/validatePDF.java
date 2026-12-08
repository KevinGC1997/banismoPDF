package banismo.tasks;

import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.*;
import org.openqa.selenium.WebDriver;

import static banismo.userInterfaces.validatePDFUI.*;

public class validatePDF implements Interaction {
    public static WebDriver driver;

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                Click.on(OK),
                Click.on(BTN_PRODUCT_SERVICES),
                Click.on(BTN_ACCOUNTS),
                Scroll.to(BTN_MORE),
                Click.on(BTN_MORE),
                Scroll.to(BTN_DOCUMENTS),
                Click.on(BTN_DOCUMENTS),
                Scroll.to(BTN_DOWNLOAD),
                Click.on(BTN_DOWNLOAD),
                Switch.toNewWindow()

        );

    }

    public static validatePDF onSite() {

        return Instrumented.instanceOf(validatePDF.class).withProperties();
    }
}
