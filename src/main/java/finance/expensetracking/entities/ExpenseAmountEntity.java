package finance.expensetracking.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "ExpenseAmount")
public class ExpenseAmountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "ExpenseID")
    private Integer expenseId;

    @Column(name = "Amount")
    private BigDecimal amount;

    @Column(name = "CurrencyID")
    private Integer currencyId;

    @Column(name = "ExchangeRate")
    private BigDecimal exchangeRate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(Integer expenseId) {
        this.expenseId = expenseId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Integer getCurrencyId() {
        return currencyId;
    }

    public void setCurrencyId(Integer currencyId) {
        this.currencyId = currencyId;
    }

    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }
}
