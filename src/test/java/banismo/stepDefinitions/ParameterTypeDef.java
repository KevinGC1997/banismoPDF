package banismo.stepDefinitions;

import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;


public class ParameterTypeDef {

    @Managed(driver = "chrome")
    public static WebDriver driver;
    public static Actor user = Actor.named("User");

    @Before
    public void prepareActorStage() {

        driver = WebDriverManager.chromedriver()
                .clearDriverCache()
                .clearResolutionCache()
                .create();
        driver.manage().window().maximize();
        user.can(BrowseTheWeb.with(driver));
    }


}
