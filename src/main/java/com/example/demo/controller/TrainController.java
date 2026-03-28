package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.enity.Train1;
import com.example.demo.service.TrainService;

@RestController
public class TrainController {
	
	@Autowired
	TrainService itrainService;
	
	@PostMapping("trian")
	public ResponseEntity<Train1> creatTrian(@RequestBody Train1 train){
		try {
			itrainService.SaveTrain(train);
			return new ResponseEntity("Train Added", HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity("Failed to add train",HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("train")
	public ResponseEntity<Train1> getAll(){
		try {
			List<Train1> train = itrainService.getAllTrain();
			return new ResponseEntity(train, HttpStatus.OK);
					}
		catch (Exception e) {
			return new ResponseEntity("Failed To fetch Data",HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("train/{id}")
	public ResponseEntity<Train1> getTrainByID(@PathVariable int id){
		try {
			Train1 train = itrainService.getTrainById(id);
			return new ResponseEntity(train,HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity("Failed to fetech train",HttpStatus.NOT_FOUND);
			
		}
	}
	
	

}
