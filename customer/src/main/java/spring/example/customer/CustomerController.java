package spring.example.customer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class CustomerController{
    private CustomerService service;
    public CustomerController(CustomerService service){
        this.service=service;
    }
    @PostMapping("/add")
    public void register(@RequestBody Customer customerRequest) throws Exception {
        log.info("new customer registration {}",customerRequest);
        service.registerCustomer(customerRequest);
    }

    @GetMapping("/get")
    public List<Customer> getusers(){
        return service.getusers();
    }

    @DeleteMapping("/delete")
    public String deleteuser(@RequestBody Customer cust){
        service.deleteusers(cust.getEmail());
        return "Deleted users with the given mail";
    }
}
