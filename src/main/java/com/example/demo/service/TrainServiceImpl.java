package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repositoyr.TrainRepository;
import com.example.demo.cacheMemory.Cache;
import com.example.demo.enity.Train1;

@Service
public class TrainServiceImpl implements TrainService {

	@Autowired
	TrainRepository trainRepository;
	
	Cache cache = new Cache();
	
	@Override
	public Train1 SaveTrain(Train1 train) {
		return trainRepository.save(train);
	}

	@Override
	public List<Train1> getAllTrain() {
		return trainRepository.findAll();
	}

	@Override
	public Train1 getTrainById(int id) {
		
		if (cache.checkTrain(id)) {
			System.out.println("Getting Data From Cache");
			return cache.getTrainfromCache(id);
		} 
		Train1 train =  trainRepository.findById(id).get();
		
		System.out.println("Getting Data From DataBase");
		cache.storeTrain(train);
		return train;
		
	}
	

}
