package com.aasil.springssecurity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
@RestController
public class healthController {
    @GetMapping("/health")
    public String getStatus() {
        return "Health : OK";
    }
    @GetMapping("/status")
    public Map<String,String> getHealth(){
        return Map.of("Status" , "UP");
    }
    @GetMapping("/user/product")
    public Map<String,String> getProduct(){
        return Map.of("APPLE" , "MAC");
    }
    @GetMapping("/user/admin")
    public Map<String,String> getAdmin(){
        return Map.of("CEO" , "XYZ");
    }

}
