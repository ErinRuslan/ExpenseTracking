package finance.expensetracking.controllers;

import finance.expensetracking.managers.CustomerManager;
import finance.expensetracking.managers.ExpenseManager;
import finance.expensetracking.models.CreateExpenseRequest;
import finance.expensetracking.models.Customer;
import finance.expensetracking.models.Expense;
import finance.expensetracking.models.UpdateExpenseRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")
public class ExpenseController
{
    private final CustomerManager __CustomerManager;
    private final ExpenseManager __ExpenseManager;

    public ExpenseController(ExpenseManager expenseManager, CustomerManager customerManager)
    {
        this.__CustomerManager = customerManager;
        this.__ExpenseManager = expenseManager;
    }

    @GetMapping("/GetByID/{id}")
    public ResponseEntity<Expense> GetByID(@PathVariable Integer id) {

        if (id <= 0)
        {
            return ResponseEntity.badRequest().build();
        }

        Expense _Expense = __ExpenseManager.GetByID(id);

        if (_Expense == null)
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(__ExpenseManager.GetByID(id));
    }

    @GetMapping("/GetByCustomerID/{id}")
    public ResponseEntity<List<Expense>> GetByCustomerID(@PathVariable Integer id,
         @RequestParam Integer pageNumber) {

        if (id <= 0)
        {
            return ResponseEntity.badRequest().build();
        }

        Customer _Customer = __CustomerManager.GetByID(id);

        if (_Customer == null)
        {
            return ResponseEntity.notFound().build();
        }

        List<Expense> _Expenses = __ExpenseManager.GetByCustomerID(id, pageNumber);

        if (_Expenses == null || _Expenses.isEmpty())
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(_Expenses);
    }

    @PostMapping()
    public ResponseEntity<Boolean> Create(@Valid @RequestBody CreateExpenseRequest request)
    {

        if (request.Amount == 0)
        {
            return ResponseEntity.badRequest().build();
        }

        Customer _Customer = __CustomerManager.GetByID(request.CustomerID);

        if (_Customer == null)
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(__ExpenseManager.AddExpense(ToExpenseModel(request), _Customer));
    }

    @PutMapping()
    public ResponseEntity<Boolean> Update(@Valid @RequestBody UpdateExpenseRequest request)
    {
        Expense _Expense = __ExpenseManager.GetByID(request.ExpenseID);

        if (_Expense == null)
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(__ExpenseManager.UpdateExpense(_Expense, request)); // Remove usage of request models in service layer
    }

    private Expense ToExpenseModel(CreateExpenseRequest request)
    {
        Expense _Expense = new Expense();

        _Expense.Description = request.Description;
        _Expense.Amount = request.Amount;
        _Expense.CurrencyID = request.CurrencyID;
        _Expense.ExpenseDate = request.ExpenseDate;

        return _Expense;
    }
}