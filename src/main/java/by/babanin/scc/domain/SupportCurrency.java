package by.babanin.scc.domain;

import javax.money.CurrencyUnit;
import javax.money.Monetary;

public enum SupportCurrency {
    USD(Monetary.getCurrency("USD")),
    EUR(Monetary.getCurrency("EUR")),
    RUB(Monetary.getCurrency("RUB")),
    BYN(Monetary.getCurrency("BYN")),
    ;

    private final CurrencyUnit currency;

    SupportCurrency(CurrencyUnit currency) {
        this.currency = currency;
    }

    public CurrencyUnit get() {
        return currency;
    }
}
