package software.ulpgc.kata7.architecture.io;

import software.ulpgc.kata7.architecture.model.ExchangeRate;

import java.util.stream.Stream;

public interface ExchangeRateRecorder {
    void record(Stream<ExchangeRate> exchangeRates);
}
