package spring.example.customer;

import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService
{
    private CustomerRepository repo;
    public CustomerService(CustomerRepository repo){
        this.repo=repo;
    }
    public void registerCustomer(Customer customerRegistrationRequest)
    {
        System.out.println("Registering user:"+customerRegistrationRequest.getEmail());
        Customer customer=
                Customer
                        .builder()
                        .firstname(customerRegistrationRequest.getFirstname())
                        .lastname(customerRegistrationRequest.getLastname())
                        .email(customerRegistrationRequest.getEmail())
                        .build();
        //todo :check if email is valid
        //todo :check if email not taken
        repo.save(customer);
        System.out.println("Customer  saved");
    }
    public List<Customer> getusers(){
        return repo.findAll();
    }

    public String deleteusers(String mail){
        System.out.println(mail);
        repo.deleteAllByEmail(mail);
        return "Deleted successfully";
    }

}
