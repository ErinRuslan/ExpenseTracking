package finance.expensetracking.managers;

import finance.expensetracking.entities.CurrencyEntity;
import finance.expensetracking.entities.ExpenseAmountEntity;
import finance.expensetracking.entities.ExpenseEntity;
import finance.expensetracking.models.Customer;
import finance.expensetracking.models.Expense;
import finance.expensetracking.models.UpdateExpenseRequest;
import finance.expensetracking.repositories.CurrencyRepository;
import finance.expensetracking.repositories.ExpenseAmountRepository;
import finance.expensetracking.repositories.ExpenseRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Service
public class ExpenseManager
{
    private final CurrencyRepository __CurrencyRepository;
    private final ExpenseRepository __ExpenseRepository;
    private final ExpenseAmountRepository __ExpenseAmountRepository;
    private final ExchangeRateManager __ExchangeRateManager;

    private final Integer HOME_CURRENCY_ID = 1; // set up param for next time
    private final Integer PAGE_SIZE = 10;

    public ExpenseManager(CurrencyRepository currencyRepository,
        ExpenseRepository expenseRepository,
        ExpenseAmountRepository expenseAmountRepository,
        ExchangeRateManager exchangeRateManager)
    {
        this.__CurrencyRepository = currencyRepository;
        this.__ExpenseAmountRepository = expenseAmountRepository;
        this.__ExpenseRepository = expenseRepository;
        this.__ExchangeRateManager = exchangeRateManager;
    }

    public Expense GetByID(Integer id)
    {
        ExpenseEntity _Expense = __ExpenseRepository.findById(id).orElse(null);

        if (_Expense == null) {
            return null;
        }

        return ToModel(
                _Expense,
                __ExpenseAmountRepository.getByExpenseId(id)
                    .stream()
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Amount missing for expense ID: " + id))
        );
    }

    public List<Expense> GetByCustomerID(Integer id, Integer pageNumber) {

        Pageable _Pageable = PageRequest.of(pageNumber, PAGE_SIZE);
        List<ExpenseEntity> _Expenses = __ExpenseRepository.findByCustomerId(id, _Pageable);

        if (_Expenses.isEmpty()) {
            return Collections.emptyList();
        }

        List<ExpenseAmountEntity> _ExpenseAmounts = __ExpenseAmountRepository.findByExpenseIdIn(_Expenses.stream()
                .map(ExpenseEntity::getId)
                .toList());

        return _Expenses.stream()
                .map(expense -> ToModel(
                        expense,
                        _ExpenseAmounts.stream()
                            .filter(amount -> amount.getExpenseId().equals(expense.getId()))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException("Amount missing for expense ID: " + expense.getId()))))
                .toList();
    }

    @Transactional
    public Boolean AddExpense(Expense expense, Customer customer)
    {
        ExpenseEntity _NewExpense = new ExpenseEntity();

        _NewExpense.setCustomerId(customer.ID);
        _NewExpense.setDescription(expense.Description);
        _NewExpense.setExpenseDate(expense.ExpenseDate == null ? LocalDateTime.now() : expense.ExpenseDate);

        ExpenseEntity _SavedNewExpense = __ExpenseRepository.save(_NewExpense);

        if (_SavedNewExpense.getId() <= 0)
        {
            return false; // better return an error response / generic create model for next time
        }

        ExpenseAmountEntity _NewAmount = new ExpenseAmountEntity();
        Integer _CurrencyID = expense.CurrencyID == null || expense.CurrencyID <= 0 || expense.CurrencyID == HOME_CURRENCY_ID
                ? HOME_CURRENCY_ID
                : expense.CurrencyID;

        _NewAmount.setExpenseId(_SavedNewExpense.getId());
        _NewAmount.setAmount(new BigDecimal(expense.Amount));
        _NewAmount.setCurrencyId(_CurrencyID);
        _NewAmount.setExchangeRate(GetExchangeRate(_CurrencyID));

        ExpenseAmountEntity _SavedNewAmount = __ExpenseAmountRepository.save(_NewAmount);

        return _SavedNewAmount.getId() > 0;
    }

    private BigDecimal GetExchangeRate(Integer currencyID)
    {
        if (currencyID == HOME_CURRENCY_ID)
        {
            return new BigDecimal(1.0);
        }

        CurrencyEntity _HomeCurrency = __CurrencyRepository.findById(HOME_CURRENCY_ID).orElse(null);
        CurrencyEntity _ForeignCurrency = __CurrencyRepository.findById(currencyID).orElse(null);

        return __ExchangeRateManager.GetExchangeRate(_HomeCurrency.getCode(), _ForeignCurrency.getCode()).rate;
    }

    public Boolean UpdateExpense(Expense expense, UpdateExpenseRequest updatedExpense)
    {
        if (!Objects.equals(expense.Description, updatedExpense.Description) || expense.ExpenseDate != updatedExpense.ExpenseDate)
        {
            ExpenseEntity _Expense = __ExpenseRepository.findById(updatedExpense.ExpenseID).orElse(null);

            if (_Expense == null)
            {
                throw new NullPointerException("Invalid expense ID: " + updatedExpense.ExpenseID);
            }
            _Expense.setDescription(updatedExpense.Description);
            _Expense.setExpenseDate(updatedExpense.ExpenseDate);

            __ExpenseRepository.save(_Expense);
        }

        return true;
    }

    private Expense ToModel(ExpenseEntity expense, ExpenseAmountEntity expenseAmount)
    {
        if (expense == null || expenseAmount == null) {
            return null;
        }

        Expense _Expense = new Expense();

        _Expense.ID = expense.getId();
        _Expense.Amount = expenseAmount.getAmount().doubleValue();
        _Expense.Description = expense.getDescription();

        return _Expense;
    }
}
