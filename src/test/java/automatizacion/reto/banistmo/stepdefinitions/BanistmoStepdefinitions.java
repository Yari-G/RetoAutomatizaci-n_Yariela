package automatizacion.reto.banistmo.stepdefinitions;

import automatizacion.reto.banistmo.questions.Comprobar;
import automatizacion.reto.banistmo.tasks.AbrirSitio;
import automatizacion.reto.banistmo.tasks.Buscar;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;


public class BanistmoStepdefinitions {
    @Before
    public void setStage() { OnStage.setTheStage(new OnlineCast());}

    @Dado("que el usuario ingresa a la pagina web")
    public void queElUsuarioIngresaALaPaginaWeb() {
        OnStage.theActorCalled("Yariela").wasAbleTo(AbrirSitio.LaPagina());

    }
    @Cuando("accede a las opciones del menu que corresponden")
    public void accedeALasOpcionesDelMenuQueCorresponden() {
        OnStage.theActorInTheSpotlight().attemptsTo(Buscar.page());
    }
    @Entonces("debe visualizar correctamente la informacion")
    public void debeVisualizarCorrectamenteLaInformacion() {
        //OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(Comprobar.toThe()));
    }
}
