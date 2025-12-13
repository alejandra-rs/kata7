package software.ulpgc.kata7.application.mock;

import software.ulpgc.kata7.architecture.io.ExchangeRateStore;
import software.ulpgc.kata7.architecture.model.Currency;
import software.ulpgc.kata7.architecture.model.ExchangeRate;

import java.time.LocalDate;

public class MockExchangeRateStore implements ExchangeRateStore {
    @Override
    public ExchangeRate load(Currency from, Currency to, LocalDate date) {
        return new ExchangeRate(LocalDate.now(), from, to, 1.25);
    }
}
