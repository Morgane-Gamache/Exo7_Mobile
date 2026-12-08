package cstjean.mobile.servicetemperature;

/**
 * Interface ServiceThermostat pour gérer les actions possibles du thermostat.
 *
 * @author Morgane Gamache, Ian LeBlanc
 */
interface ServiceThermostat {
    /**
     * Démarre le chauffage lorsqu'il est appelé (augmente la température).
     */
    void demarrerChauffage();

    /**
     * Arrête le chauffage lorsqu'il est appelé (la température commence à baisser).
     */
    void arreterChauffage();
}
