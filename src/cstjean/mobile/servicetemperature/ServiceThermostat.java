package cstjean.mobile.servicetemperature;

/**
 * Interface ServiceThermostat pour gérer les actions possibles du thermostat.
 *
 * @author Morgane Gamache, Ian LeBlanc
 */
public interface ServiceThermostat {
    /**
     * Démarre le chauffage lorsqu'appelé (augmente la température).
     */
    void demarrerChauffage();

    /**
     * Arrête le chauffage lorsqu'appelé (la température commence à baisser).
     */
    void arreterChauffage();
}
