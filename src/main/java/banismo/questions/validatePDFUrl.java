package banismo.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class validatePDFUrl implements Question<String> {


    @Override
    public String answeredBy(Actor actor) {
        return BrowseTheWeb.as(actor)
                .getDriver()
                .getCurrentUrl();
    }

    public static Question<String> validate(){
        return new validatePDFUrl();
    }
}
