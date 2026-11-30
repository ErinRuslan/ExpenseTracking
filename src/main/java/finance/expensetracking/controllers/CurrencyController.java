package finance.expensetracking.controllers;

import finance.expensetracking.managers.CurrencyManager;
import finance.expensetracking.models.Currency;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/currency")
public class CurrencyController
{
    private final CurrencyManager __CurrencyManager;

    public CurrencyController(CurrencyManager currencyManager)
    {
        this.__CurrencyManager = currencyManager;
    }

    @GetMapping("/GetAll")
    public ResponseEntity<List<Currency>> getAll()
    {
        return ResponseEntity.ok(__CurrencyManager.GetAll());
    }
}