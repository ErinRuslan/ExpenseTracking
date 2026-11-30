package finance.expensetracking.repositories;

import finance.expensetracking.entities.ExpenseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<ExpenseEntity,Integer>
{
    List<ExpenseEntity> findByCustomerId(Integer customerID, Pageable pageable);
}