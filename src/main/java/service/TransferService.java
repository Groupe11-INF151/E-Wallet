package service;

import java.math.BigDecimal;
import model.Currency;
import model.Transaction;
import repository.TransactionRepository;

public class TransferService {

    public TransferService(BalanceService soldes, CurrencyConverter convertisseur,
            FeeCalculator frais, TaxCalculator taxes,
            TransactionRepository historique, AppConfig config) {
        // TODO
    }

    public Transaction transferer(String expediteur, String destinataire,
            BigDecimal montant, Currency source, Currency cible) {
        throw new UnsupportedOperationException("A faire"); // TODO
    }
}
