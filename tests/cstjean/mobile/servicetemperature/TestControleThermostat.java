package cstjean.mobile.servicetemperature;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.Test;

/**
 * Classe de test. TestControleThermostat simule des appels aux services et vérifie
 * que notre classe ControleThermostat fasse ces appels correctement.
 *
 * @author Morgane Gamache, Ian LeBlanc
 */
public class TestControleThermostat {
    @Test
    public void testControleThermostat() {

        ServiceTemperature serviceTemperature = mock(ServiceTemperature.class);

        ServiceThermostat serviceThermostat = mock(ServiceThermostat.class);

        final ControleThermostat controleThermostat = new ControleThermostat(serviceTemperature, serviceThermostat);

        // ### STUB ###
        when(serviceTemperature.getTemperature()).thenReturn(20.0, 22.0, 20.5, 21.0, 19.0, 21.5);

        // ### MOCK ###
        verify(serviceThermostat, never()).demarrerChauffage();
        verify(serviceThermostat, never()).arreterChauffage();
        verify(serviceTemperature, never()).getTemperature();
        controleThermostat.controler();
        verify(serviceTemperature, times(1)).getTemperature();
        verify(serviceThermostat, times(1)).demarrerChauffage();
        verify(serviceThermostat, never()).arreterChauffage();

        controleThermostat.controler();
        verify(serviceTemperature, times(2)).getTemperature();
        verify(serviceThermostat, times(1)).demarrerChauffage();
        verify(serviceThermostat, never()).arreterChauffage();

        controleThermostat.controler();
        verify(serviceTemperature, times(3)).getTemperature();
        verify(serviceThermostat, times(2)).demarrerChauffage();
        verify(serviceThermostat, never()).arreterChauffage();

        controleThermostat.controler();
        verify(serviceTemperature, times(4)).getTemperature();
        verify(serviceThermostat, times(2)).demarrerChauffage();
        verify(serviceThermostat, times(1)).arreterChauffage();

        controleThermostat.controler();
        verify(serviceTemperature, times(5)).getTemperature();
        verify(serviceThermostat, times(2)).demarrerChauffage();
        verify(serviceThermostat, times(1)).arreterChauffage();

        controleThermostat.controler();
        verify(serviceTemperature, times(6)).getTemperature();
        verify(serviceThermostat, times(2)).demarrerChauffage();
        verify(serviceThermostat, times(2)).arreterChauffage();
    }
}
