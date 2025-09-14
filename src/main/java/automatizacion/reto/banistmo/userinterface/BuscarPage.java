package automatizacion.reto.banistmo.userinterface;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class BuscarPage extends PageObject {
    public static final Target AVISO_PRIVACIDAD = Target
            .the("aceptar aviso de privacidad")
            .located(By.xpath("//*[@id='btn-aceptar-cookies']/strong"));

    public static final Target MENU_ACERCA_DE_NOSOTROS = Target
            .the("Seleccionar menu acerca de nosotros")
            .located(By.xpath("(//a[@href='/wps/portal/banistmo/acerca-de'])[1]"));

    public static final Target SUBMENU_INFORMACION_CORP = Target
            .the("Seleccionar subMenu Información Corporativa")
            .located(By.xpath("//a[@class='dropdown-toggle']"));

    public static final Target SECCION_SOSTENIBILIDAD = Target
            .the("Seleccionar sección sostenibilidad")
            .located(By.xpath("(//a[text()='Sostenibilidad'])[1]"));

    public static final Target PAGINA_SOSTENIBILIDAD = Target
            .the("Pagina de sostenibilidad")
            .located(By.xpath("//*[@id='intro']//h1"));
}