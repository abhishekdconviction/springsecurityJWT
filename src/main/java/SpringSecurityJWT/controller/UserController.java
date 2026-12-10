package SpringSecurityJWT.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  
@RequestMapping("/SpringSecurity/home")
public class UserController {

    @GetMapping 
    public String firstLogin(){
        return "You are successfully authenticated SECURELY";
    }


    
}
