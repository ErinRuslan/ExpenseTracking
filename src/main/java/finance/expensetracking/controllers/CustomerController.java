package finance.expensetracking.controllers;

import finance.expensetracking.managers.CustomerManager;
import finance.expensetracking.models.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerManager __CustomerManager;

    public CustomerController(CustomerManager customerManager)
    {
        this.__CustomerManager = customerManager;
    }

    @GetMapping("/GetByName")
    public ResponseEntity<List<Customer>> getByName(@RequestParam String name)
    {
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(__CustomerManager.GetByName(name));
    }

    @GetMapping("/GetAll")
    public ResponseEntity<List<Customer>> getAll()
    {
        return ResponseEntity.ok(__CustomerManager.GetAll());
    }
}