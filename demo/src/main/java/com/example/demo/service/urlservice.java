package com.example.demo.service;


import com.example.demo.model.shortentable;
import com.example.demo.repo.urlrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;
import java.util.Random;

@Service
public class urlservice {

    @Autowired
    private urlrepo urepo;
    public String url()
    {
        return "Hello";
    }

    Random rand=new Random();
    public String shortencodes(String longurl)
    {
        int length=6;
        String code="";
        for(int i=0;i<3;i++)
        {
            char lower =(char)('a'+rand.nextInt(26));
            code=code+lower;
        }
        for(int k=3;k<length;k++)
        {
            int number=rand.nextInt(10);
            code=code+String.valueOf(number);

        }
        urepo.save(new shortentable(code,longurl));

        return code;

    }

    public Optional<String> giveurl(String code)
    {
        return urepo.findBycode(code);
    }
}
