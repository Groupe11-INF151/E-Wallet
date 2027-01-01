package service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;
import model.Currency;

public class ExchangeRateService {

    // Valeur de 1 unite de chaque devise en XAF (taux fixes simules)
    private final Map<Currency, BigDecimal> valeurEnXaf = new EnumMap<>(Currency.class);

    public ExchangeRateService() {
        valeurEnXaf.put(Currency.XAF, new BigDecimal("1"));
        valeurEnXaf.put(Currency.EUR, new BigDecimal("655.957"));
        valeurEnXaf.put(Currency.USD, new BigDecimal("600"));
        valeurEnXaf.put(Currency.NGN, new BigDecimal("0.40"));
    }

    public BigDecimal getTaux(Currency source, Currency cible) {
        if (source == null || cible == null) {
            throw new IllegalArgumentException("Devise manquante");
        }
        if (source == cible) {
            return BigDecimal.ONE;
        }
        BigDecimal tauxSource = valeurEnXaf.get(source);
        BigDecimal tauxCible = valeurEnXaf.get(cible);
        if (tauxSource == null || tauxCible == null) {
            throw new IllegalArgumentException("Taux manquant : " + source + " vers " + cible);
        }
        return tauxSource.divide(tauxCible, 10, RoundingMode.HALF_UP);
    }
}
