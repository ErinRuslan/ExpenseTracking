package finance.expensetracking.managers;

import finance.expensetracking.entities.CurrencyEntity;
import finance.expensetracking.models.Currency;
import finance.expensetracking.repositories.CurrencyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyManager
{
    private final CurrencyRepository __CurrencyRepository;

    public CurrencyManager(CurrencyRepository currencyRepository) {
        this.__CurrencyRepository = currencyRepository;
    }

    public List<Currency> GetAll()
    {
        return __CurrencyRepository.findAll()
                .stream()
                .map(this::ToModel)
                .toList();
    }

    private Currency ToModel(CurrencyEntity currency)
    {
        Currency _Currency = new Currency();

        _Currency.ID = currency.getId();
        _Currency.Code = currency.getCode();
        _Currency.Description = currency.getDescription();

        return _Currency;
    }
}