package banismo.userInterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class validatePDFUI {

    public static final Target OK = Target.the("Boton de productos")
            .locatedBy("//*[@aria-label='Entendido']");

    public static final Target BTN_PRODUCT_SERVICES = Target.the("boton de productos")
            .locatedBy("//*[text()='Productos & servicios']");
    public static final Target BTN_ACCOUNTS = Target.the("boton de cuentas")
            .locatedBy("//*[text()='Cuentas']");
    public static final Target BTN_MORE = Target.the("boton mas")
            .locatedBy("(//*[@aria-label='Descubre más'])[5]");
    public static final Target BTN_DOCUMENTS = Target.the("boton documentos")
            .locatedBy("//*[text() = 'Documentos']");
    public static final Target BTN_DOWNLOAD = Target.the("boton descarga pdf")
            .locatedBy("//*[text() = 'Contrato Único de Productos y Servicios Bancarios']");



}
