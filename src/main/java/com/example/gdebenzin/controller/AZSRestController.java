package com.example.gdebenzin.controller;

import com.example.gdebenzin.entity.AZS;
import com.example.gdebenzin.service.AZSService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/azs")
public class AZSRestController {

       private AZSService azsService;

    @PostMapping()
    public AZS save(@RequestBody AZS azs){
       return azsService.save(azs);
    }


}
