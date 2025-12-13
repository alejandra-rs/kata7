package software.ulpgc.kata7.architecture.io;

import software.ulpgc.kata7.architecture.model.Currency;

import java.util.stream.Stream;

public interface CurrencyStore {
    Stream<Currency> currencies();
}
