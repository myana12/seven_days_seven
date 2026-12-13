package com.example.demo.controller;


import com.example.demo.model.shortenrequest;
import com.example.demo.model.shortenresponse;
import com.example.demo.service.urlservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/ai")
public class urlcontroller {

    @Autowired
    private urlservice userveice;

    @GetMapping("/hello")
    public String gets()
    {
        return userveice.url();

    }

    @PostMapping("/shorten")
    public ResponseEntity<shortenresponse> shortres(@RequestBody shortenrequest request)
    {
        String longurl=request.getLongurl();
        if(!longurl.startsWith("https://"))
        {
            return ResponseEntity.status(404).build();
        }
        else {
            return ResponseEntity.status(200).body(new shortenresponse(userveice.shortencodes(longurl), longurl));
        }
    }

    @GetMapping("/{code}")
    public ResponseEntity<String> geturl(@PathVariable String code)
    {
        if(userveice.giveurl(code).isPresent())
        {
            Optional<String> st=userveice.giveurl(code);
            return ResponseEntity.status(HttpStatus.FOUND).header("Location", String.valueOf(st)).body("Check out the website");

        }
        else {
            return ResponseEntity.status(404).body("Code is not found");
        }

    }
}
