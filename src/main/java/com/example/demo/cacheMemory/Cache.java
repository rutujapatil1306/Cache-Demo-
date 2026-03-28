package com.example.demo.cacheMemory;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.enity.Train1;

public class Cache {

	List<Train1> list = new ArrayList();

	public boolean checkTrain(int id) {
		for (Train1 train1 : list) {
			if (train1.getTrainID() == id) {
				return true;
			}
		}
		return false;
	}

	public Train1 getTrainfromCache(int id) {
		for (Train1 train1 : list) {
			if (train1.getTrainID() == id) {
				return train1;
			}
		}
		return null;
	}

	public void storeTrain(Train1 train) {
		list.add(train);

	}

}
