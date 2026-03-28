package com.example.demo.service;


import java.util.List;

import com.example.demo.enity.Train1;

public interface TrainService {
	
	Train1 SaveTrain(Train1 train);
	
	List<Train1> getAllTrain();

	Train1 getTrainById(int id);

}
