package in.ashokit.controller;

import in.ashokit.binding.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//give Response only in xml,json,text not in presentation layer
@RestController
public class CustomerController {
    // here it is object
    // but tranfer in json format by Jackson
    // for xml conversion
    @GetMapping(
            value = "/customer",
            produces={"application/xml","application/json"}
    )
    public Customer getMSg(){
        Customer c = new Customer();
        c.setAge(23);
        c.setName("Aman");
        c.setGender("Male");
        return c;
    }
    // Post Mapping
    @PostMapping(
            value = "/customer",
            consumes = {"application/xml","application/json"},
            produces= {"text/plain"}
    )
    public ResponseEntity<String> addCustomer( @RequestBody Customer customer){
        System.out.println(customer);
        return new ResponseEntity<>("Customer Saved", HttpStatus.CREATED);
    }
}
