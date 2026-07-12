package com.example.gdebenzin.repository;

import com.example.gdebenzin.entity.AZS;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AZSRepository  extends CrudRepository<AZS, Integer> {
}
