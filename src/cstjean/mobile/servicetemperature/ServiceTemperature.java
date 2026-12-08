package cstjean.mobile.servicetemperature;

/**
 * Interface ServiceTemperature pour gérer les informations de temperature.
 *
 * @author Morgane Gamache, Ian LeBlanc
 */
public interface ServiceTemperature {
    /**
     * Retourne la temperature ressenti.
     *
     * @return la valeur de la temperature
     */
    double getTemperature();
}
