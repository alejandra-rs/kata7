package software.ulpgc.kata7.architecture.control;

import software.ulpgc.kata7.architecture.io.ExchangeRateStore;
import software.ulpgc.kata7.architecture.model.Currency;
import software.ulpgc.kata7.architecture.model.ExchangeRate;
import software.ulpgc.kata7.architecture.model.Money;
import software.ulpgc.kata7.architecture.ui.CurrencyDialog;
import software.ulpgc.kata7.architecture.ui.MoneyDialog;
import software.ulpgc.kata7.architecture.ui.MoneyDisplay;

import java.time.LocalDate;

public class ExchangeMoneyCommand implements Command {
    private final MoneyDialog moneyDialog;
    private final CurrencyDialog currencyDialog;
    private final ExchangeRateStore store;
    private final MoneyDisplay moneyDisplay;

    public ExchangeMoneyCommand(MoneyDialog moneyDialog, CurrencyDialog currencyDialog, ExchangeRateStore store, MoneyDisplay moneyDisplay) {
        this.moneyDialog = moneyDialog;
        this.currencyDialog = currencyDialog;
        this.store = store;
        this.moneyDisplay = moneyDisplay;
    }

    @Override
    public void execute() {
        Money money = moneyDialog.get();
        Currency currency = currencyDialog.get();

        ExchangeRate exchangeRate = store.load(money.currency(), currency, LocalDate.now());

        Money result = new Money(money.amount() * exchangeRate.rate(), currency);
        moneyDisplay.show(result);
    }
}
