package automatizacion.reto.banistmo.tasks;

import automatizacion.reto.banistmo.userinterface.BuscarPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static automatizacion.reto.banistmo.userinterface.BuscarPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Buscar  implements Task {


    public static Buscar page() { return Tasks.instrumented(Buscar.class); }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BuscarPage.AVISO_PRIVACIDAD),
                WaitUntil.the(MENU_ACERCA_DE_NOSOTROS, isVisible()).forNoMoreThan(6).seconds(),
                Click.on(MENU_ACERCA_DE_NOSOTROS),
                Click.on(BuscarPage.SUBMENU_INFORMACION_CORP),
                WaitUntil.the(SECCION_SOSTENIBILIDAD, isVisible()).forNoMoreThan(6).seconds(),
                Click.on(SECCION_SOSTENIBILIDAD),
                WaitUntil.the(PAGINA_SOSTENIBILIDAD, isVisible()).forNoMoreThan(6).seconds()
        );
    }
}