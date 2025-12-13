package software.ulpgc.kata7.application.custom.beatles;

import software.ulpgc.kata7.application.custom.Desktop;
import software.ulpgc.kata7.application.custom.WebService;
import software.ulpgc.kata7.architecture.control.ExchangeMoneyCommand;
import software.ulpgc.kata7.architecture.control.HistoricalExchangeMoneyCommand;
import software.ulpgc.kata7.architecture.control.ViewHistoryCommand;

public class Main {
    public static void main(String[] args) throws Exception {

        Desktop desktop = Desktop.with(WebService.CurrencyStore.forCurrentCurrencies().currencies(),
                                       WebService.CurrencyStore.forHistoricalCurrencies().currencies());

        desktop.addCommand("exchange", exchangeMoneyCommand(desktop))
                .addCommand("historicalExchange", historicalExchangeMoneyCommand(desktop))
                .addCommand("generateGraphics", viewHistoryCommand(desktop))
                .generateUi().setVisible(true);

    }

    private static ExchangeMoneyCommand exchangeMoneyCommand(Desktop desktop) {
        return new ExchangeMoneyCommand(
                desktop.uiElementFactory().moneyDialog(),
                desktop.uiElementFactory().outputCurrencyDialog(),
                new WebService.ExchangeRateStore(),
                desktop.uiElementFactory().moneyDisplay()
        );
    }

    private static HistoricalExchangeMoneyCommand historicalExchangeMoneyCommand(Desktop desktop) {
        return new HistoricalExchangeMoneyCommand(
                desktop.uiElementFactory().moneyDialog(),
                desktop.uiElementFactory().outputCurrencyDialog(),
                desktop.uiElementFactory().inputDateDialog(),
                new WebService.ExchangeRateStore(),
                desktop.uiElementFactory().moneyDisplay()
        );
    }

    private static ViewHistoryCommand viewHistoryCommand(Desktop desktop) {
        return new ViewHistoryCommand(
                desktop.uiElementFactory().inputStartDateDialog(),
                desktop.uiElementFactory().inputEndDateDialog(),
                desktop.uiElementFactory().inputCurrencyDialog(),
                desktop.uiElementFactory().outputCurrencyDialog(),
                desktop.uiElementFactory().lineChartDisplay(),
                new WebService.ExchangeRateSeriesStore()
        );
    }
}