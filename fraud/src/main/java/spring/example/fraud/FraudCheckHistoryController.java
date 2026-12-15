package spring.example.fraud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class FraudCheckHistoryController {
    private final FraudCheckHistoryService service;

    public FraudCheckHistoryController(FraudCheckHistoryService service)
    {
        this.service = service;
    }

    //we can generally return the boolean based on the service function
    //But we will create a response
    @PostMapping("/fraud-check/{id}")
    public FraudCheckResponse fraudcheck(
            @PathVariable Integer id){
        System.out.println("FRAUD CHECK API HIT:"+id);
        boolean isFraudulent=service.isFraudulentCustomer(id);
        return new FraudCheckResponse(isFraudulent);
    }
}
