package finance.expensetracking.managers;

import finance.expensetracking.entities.CustomerEntity;
import finance.expensetracking.models.Customer;
import finance.expensetracking.repositories.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerManager
{
    private final CustomerRepository __CustomerRepository;

    public CustomerManager(CustomerRepository customerRepository)
    {
        this.__CustomerRepository = customerRepository;
    }

    public Customer GetByID(Integer id)
    {
        return ToModel(__CustomerRepository.findById(id).orElse(null));
    }

    public List<Customer> GetByName(String name)
    {
        return __CustomerRepository.findByNameContainingIgnoreCase(name)
            .stream()
            .map(this::ToModel)
            .toList();
    }

    public List<Customer> GetAll()
    {
        return __CustomerRepository.findAll()
                .stream()
                .map(this::ToModel)
                .toList();
    }

    private Customer ToModel(CustomerEntity customer)
    {
        if (customer == null) {
            return null;
        }

        Customer _Customer = new Customer();

        _Customer.ID = customer.getId();
        _Customer.Name = customer.getName();

        return _Customer;
    }
}
