import static org.mockito.Mockito.*;

import cstjean.mobile.servicetemperature.ControleThermostat;
import cstjean.mobile.servicetemperature.ServiceTemperature;
import cstjean.mobile.servicetemperature.ServiceThermostat;
import org.junit.Test;

/**
 * Classe de test TestControleThermostat simule des appels aux services et vérifie que notre classe ControleThermostat
 * fasse ces appels correctement.
 *
 * @author Morgane Gamache, Ian LeBlanc
 */
public class TestControleThermostat {
    @Test
    public void testControleThermostat() {

        ServiceTemperature serviceTemperature = mock(ServiceTemperature.class);

        ServiceThermostat serviceThermostat = mock(ServiceThermostat.class);

        ControleThermostat controleThermostat = new ControleThermostat(serviceTemperature, serviceThermostat);

        // ### STUB ###
        when(serviceTemperature.getTemperature()).thenReturn(20.0, 22.0, 20.5, 21.0, 19.0, 21.5);

        // ### MOCK ###
        controleThermostat.controler();
        verify(serviceThermostat, times(1)).demarrerChauffage();

        controleThermostat.controler();
        verify(serviceThermostat, times(1)).demarrerChauffage();

        controleThermostat.controler();
        verify(serviceThermostat, times(2)).demarrerChauffage();

        controleThermostat.controler();
        verify(serviceThermostat, times(1)).arreterChauffage();

        controleThermostat.controler();
        verify(serviceThermostat, times(1)).arreterChauffage();

        controleThermostat.controler();
        verify(serviceThermostat, times(2)).arreterChauffage();
    }
}
