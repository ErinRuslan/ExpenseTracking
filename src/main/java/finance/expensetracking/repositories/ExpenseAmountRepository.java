package finance.expensetracking.repositories;

import finance.expensetracking.entities.ExpenseAmountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseAmountRepository extends JpaRepository<ExpenseAmountEntity,Integer>
{
    List<ExpenseAmountEntity> getByExpenseId(Integer expenseID);
    List<ExpenseAmountEntity> findByExpenseIdIn(List<Integer> expenseIDs);
}