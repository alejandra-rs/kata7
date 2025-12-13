package software.ulpgc.kata7.architecture.io;
import software.ulpgc.kata7.architecture.model.Currency;

import java.util.stream.Stream;

public interface CurrencyRecorder {
    void record(Stream<Currency> currencies);
}
