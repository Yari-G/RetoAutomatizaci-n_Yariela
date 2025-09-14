package automatizacion.reto.banistmo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

import static automatizacion.reto.banistmo.userinterface.AbrirPagina.URL;

public class AbrirSitio implements Task {
    public static AbrirSitio LaPagina() { return Tasks.instrumented(AbrirSitio.class); }

    @Override
    public <T extends Actor> void performAs (T actor){
        actor.attemptsTo(Open.url(URL));
    }


}
