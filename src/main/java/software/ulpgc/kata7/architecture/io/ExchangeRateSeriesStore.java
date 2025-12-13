package software.ulpgc.kata7.architecture.io;

import software.ulpgc.kata7.architecture.model.Currency;
import software.ulpgc.kata7.architecture.model.ExchangeRate;

import java.time.LocalDate;
import java.util.stream.Stream;

public interface ExchangeRateSeriesStore {
    Stream<ExchangeRate> exchangeRatesBetween(Currency from, Currency to, LocalDate start, LocalDate end);
}
