package model;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import exception.InsufficientBalanceException;

public class Wallet {

    private final String telephone;
    private final Map<Currency, BigDecimal> soldes = new HashMap<>();

    public Wallet(String telephone) {
        this.telephone = telephone;
    }

    public BigDecimal getSolde(Currency devise) {
        return soldes.getOrDefault(devise, BigDecimal.ZERO);
    }

    public void deposer(Currency devise, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        BigDecimal nouveauSolde = getSolde(devise).add(montant);
        soldes.put(devise, nouveauSolde);
    }

    public void retirer(Currency devise, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif");
        }
        BigDecimal soldeActuel = getSolde(devise);
        if (soldeActuel.compareTo(montant) < 0) {
            throw new InsufficientBalanceException("Solde insuffisant en " + devise);
        }
        soldes.put(devise, soldeActuel.subtract(montant));
    }
}
