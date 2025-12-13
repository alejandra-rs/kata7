package software.ulpgc.kata7.architecture.io;

import software.ulpgc.kata7.architecture.model.Currency;
import software.ulpgc.kata7.architecture.model.ExchangeRate;

import java.time.LocalDate;

public interface ExchangeRateStore {
    ExchangeRate load(Currency from, Currency to, LocalDate date);
}
