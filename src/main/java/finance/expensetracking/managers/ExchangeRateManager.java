package finance.expensetracking.managers;

import finance.expensetracking.models.FrankfurterExchangeRate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;

@Service
public class ExchangeRateManager
{
    private final RestClient __RestClient;

    public ExchangeRateManager()
    {
        this.__RestClient = RestClient.create();
    }

    public FrankfurterExchangeRate GetExchangeRate(String fromCurrencyCode, String toCurrencyCode)
    {
        // should have a check first if codes are valid

        String url = String.format("https://api.frankfurter.dev/v2/rates?base=%s&quotes=%s",
            fromCurrencyCode, toCurrencyCode);

        FrankfurterExchangeRate[] _ExchangeRates = __RestClient.get()
                .uri(url)
                .retrieve()
                .body(FrankfurterExchangeRate[].class);

        return Arrays.stream(_ExchangeRates)
                .findFirst()
                .orElse(null);
    }
}