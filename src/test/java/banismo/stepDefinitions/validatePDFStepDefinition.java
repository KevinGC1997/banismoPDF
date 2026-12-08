package banismo.stepDefinitions;

import banismo.questions.validatePDFUrl;
import banismo.tasks.validatePDF;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actions.Open;
import org.hamcrest.Matchers;

import java.util.regex.Matcher;

import static banismo.stepDefinitions.ParameterTypeDef.user;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class validatePDFStepDefinition {

    @Given("que el usuario ingresa a la (.*)$")
    public void queElUsuarioIngresaALaHttpsWwwBanistmoComEmpresas(String web) {

        user.attemptsTo(
                Open.url(web)

        );

    }
    @When("se dirige a cuentas")
    public void seDirigeACuentas() {

        user.attemptsTo(
                validatePDF.onSite()
        );

    }
    @Then("descarga y valida el (.*)$")
    public void descargaYValidaElPDF(String pdf) {
        user.should(

                seeThat(
                        "validateURLpdf",
                        validatePDFUrl.validate(),
                        Matchers.containsString(pdf)
                )
        );
    }

}
