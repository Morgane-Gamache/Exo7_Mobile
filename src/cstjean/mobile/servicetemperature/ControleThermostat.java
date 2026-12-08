package cstjean.mobile.servicetemperature;

/**
 * Classe ControleThermostat gère les appels aux services de la compagnie.
 *
 * @author Morgane Gamache, Ian LeBlanc
 */
class ControleThermostat {
    /**
     * Variable serviceTemperature pour pouvoir faire un appel au service ServiceTemperature.
     */
    private final ServiceTemperature serviceTemperature;

    /**
     * Variable serviceThermostat pour pouvoir faire un appel au service ServiceThermostat.
     */
    private final ServiceThermostat serviceThermostat;

    /**
     * Variable temperaturePrecedente pour garder en mémoire la valeur de la dernière température lue et acceptée.
     */
    private Double temperaturePrecedente;

    /**
     * Constructeur de la classe. Assigne les services.
     *
     * @param serviceTemperature est le service permettant de lire la température.
     * @param serviceThermostat est le service permettant de contrôler la température.
     */
    public ControleThermostat(ServiceTemperature serviceTemperature, ServiceThermostat serviceThermostat) {
        this.serviceTemperature = serviceTemperature;
        this.serviceThermostat = serviceThermostat;
    }

    /**
     * Méthode permettant d'appeler le service de température pour avoir une lecture. Appelle aussi les méthodes
     * du service de thermostat pour démarrer le chauffage si la température est trop basse ou bien d'arrêter le
     * chauffage si la température est trop élevée.
     */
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
