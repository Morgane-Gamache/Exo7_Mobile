package cstjean.mobile.servicetemperature;

/**
 * Classe ControleThermostat gêre les appels aux services de la compagnie.
 *
 * @author Morgane Gamache, Ian LeBlanc
 */
public class ControleThermostat {
    private final ServiceTemperature serviceTemperature;
    private final ServiceThermostat serviceThermostat;

    private Double temperaturePrecedente;

    public ControleThermostat(ServiceTemperature serviceTemperature, ServiceThermostat serviceThermostat) {
        this.serviceTemperature = serviceTemperature;
        this.serviceThermostat = serviceThermostat;
    }

    public void controler() {
        double temperature = serviceTemperature.getTemperature();
        if (temperaturePrecedente != null &&
                Math.abs(temperature - temperaturePrecedente) > 0.5) {
            return;
        }

        temperaturePrecedente = temperature;

        if (temperature < 21.0) {
            serviceThermostat.demarrerChauffage();
        } else {
            serviceThermostat.arreterChauffage();
        }


    }
}
