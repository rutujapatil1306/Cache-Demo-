package com.example.demo.Repositoyr;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.enity.Train1;

@Repository
public interface TrainRepository extends JpaRepository<Train1, Integer> {

}
