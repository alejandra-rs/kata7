package software.ulpgc.kata7.application.mock;

import software.ulpgc.kata7.architecture.control.Command;
import software.ulpgc.kata7.architecture.control.ExchangeMoneyCommand;
import software.ulpgc.kata7.architecture.model.Currency;
import software.ulpgc.kata7.architecture.model.Money;
import software.ulpgc.kata7.architecture.ui.CurrencyDialog;
import software.ulpgc.kata7.architecture.ui.MoneyDialog;
import software.ulpgc.kata7.architecture.ui.MoneyDisplay;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        List<Currency> currencies = new MockCurrencyStore().currencies().toList();
        Command command = new ExchangeMoneyCommand(
                moneyDialog(currencies),
                currencyDialog(currencies),
                new MockExchangeRateStore(),
                moneyDisplay()
        );
        command.execute();
    }

    private static MoneyDisplay moneyDisplay() {
        return System.out::println;
    }

    private static CurrencyDialog currencyDialog(List<Currency> currencies) {
        return () -> currencies.get(1);
    }

    private static MoneyDialog moneyDialog(List<Currency> currencies) {
        return () -> new Money(100, currencies.get(0));
    }
}
