package automatizacion.reto.banistmo.questions;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class Comprobar  implements Question<Boolean> {

    public static Comprobar toThe() { return new Comprobar(); }

    @Override
    public Boolean answeredBy(Actor actor) {

        String tituloSitio = "//*[@id='intro']//h1";
        String sitioUrl = Serenity.getWebdriverManager().getCurrentDriver().getCurrentUrl();

        return sitioUrl.contains(tituloSitio);
    }
}