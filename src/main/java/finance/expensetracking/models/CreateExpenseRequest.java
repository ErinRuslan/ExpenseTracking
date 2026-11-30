package finance.expensetracking.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public class CreateExpenseRequest
{
    @NotBlank(message = "Description must be provided.")
    public String Description;

    public Double Amount;
    public LocalDateTime ExpenseDate;
    public Integer CurrencyID;

    @Min(value = 1, message = "CustomerID must be provided.")
    public Integer CustomerID;
}