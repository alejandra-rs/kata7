package software.ulpgc.kata7.application.mock;

import software.ulpgc.kata7.architecture.io.CurrencyStore;
import software.ulpgc.kata7.architecture.model.Currency;

import java.util.stream.Stream;

public class MockCurrencyStore implements CurrencyStore {
    @Override
    public Stream<Currency> currencies() {
        return Stream.of(
                new Currency("USD", "USA"),
                new Currency("EUR", "Europa")
        );
    }
}
