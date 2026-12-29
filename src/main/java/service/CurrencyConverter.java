package service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import model.Currency;

public class CurrencyConverter {

    private final ExchangeRateService tauxService;

    public CurrencyConverter(ExchangeRateService tauxService) {
        this.tauxService = tauxService;
    }

    public BigDecimal convertir(BigDecimal montant, Currency source, Currency cible) {
        if (montant == null || montant.signum() <= 0) {
            throw new IllegalArgumentException("Montant invalide");
        }
        BigDecimal taux = source == cible ? BigDecimal.ONE : tauxService.getTaux(source, cible);
        // TODO : use cible.getDecimales() once Currency is merged
        int decimales = cible.getDecimales();
        return montant.multiply(taux).setScale(decimales, RoundingMode.HALF_UP);
    }
}