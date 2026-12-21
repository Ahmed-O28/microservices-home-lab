package spring.example.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService
{
    private CustomerRepository repo;

    private final RestClient restClient;

    public CustomerService(CustomerRepository repo, RestClient restClient){
        this.repo=repo;
        this.restClient = restClient;
    }
    public void registerCustomer(Customer customerRegistrationRequest) throws Exception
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
        repo.saveAndFlush(customer);
        System.out.println("Customer  saved");
        //todo :check if fraudster :completed
        //use restClient() to get use uri,then retrieve then what the body should look like
        FraudCheckResponse ch=restClient.post()
                .uri("http://FRAUD/api/fraud-check/{id}",customer.getId()) //FRAUD-eureka has info about the FRAUD (we just mention FRAUD which maps to where it is running eg:8082)
                .retrieve()
                .body(FraudCheckResponse.class);
        if(ch.isFraudster()){
            throw new IllegalStateException("Fraudster");
        }
        //todo :send notification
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
