package finance.expensetracking.models;

import java.time.LocalDateTime;

public class Expense
{
    public Integer ID;
    public String Description;
    public Double Amount;
    public LocalDateTime ExpenseDate;
    public Integer CurrencyID;
}