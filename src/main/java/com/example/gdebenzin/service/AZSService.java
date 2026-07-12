package com.example.gdebenzin.service;

import com.example.gdebenzin.entity.AZS;
import com.example.gdebenzin.repository.AZSRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AZSService {
    private AZSRepository repository;


    public AZS save(AZS azs){
        return repository.save(azs);
    }

}
