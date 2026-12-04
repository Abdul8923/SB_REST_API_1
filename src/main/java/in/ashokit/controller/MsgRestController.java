package in.ashokit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.html.HTMLTableCaptionElement;

@RestController
public class MsgRestController {
    public  MsgRestController(){
        System.out.println("MSgContrller Constructor Created");
    }
    @GetMapping("/welcome")
    public ResponseEntity<String> getMsg(){
        String msg ="Welcome to Ashokt it";
        return new ResponseEntity<>(msg, HttpStatus.OK);
    }
    @GetMapping("/greet")
    public String greetMsg(){
        return "Good Morning !";
    }
    
}
