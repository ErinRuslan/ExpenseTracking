package finance.expensetracking.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public class UpdateExpenseRequest
{
    @NotBlank(message = "Description must be provided.")
    public String Description;

    public LocalDateTime ExpenseDate;

    @Min(value = 1, message = "ExpenseID must be provided.")
    public Integer ExpenseID;
}