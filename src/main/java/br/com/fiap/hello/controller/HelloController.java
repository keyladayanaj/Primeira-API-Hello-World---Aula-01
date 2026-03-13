package br.com.fiap.hello.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

//definindo URL para mapear request
@RequestMapping(value = "/hello")
public class HelloController {



    @GetMapping
    public ResponseEntity<String> gethello(@RequestParam String saudacao){

        String response  = "Hello " + saudacao + ": API RESTful";
        return ResponseEntity.ok(response);
    }
}
