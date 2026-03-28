package com.example.demo.enity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Train1 {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int trainID;
	private String trainName;
	private float trainArrivalTime;
	
	public int getTrainID() {
		return trainID;
	}
	public void setTrainID(int trainID) {
		this.trainID = trainID;
	}
	public String getTrainName() {
		return trainName;
	}
	public void setTrainName(String trainName) {
		this.trainName = trainName;
	}
	public float getTrainArrivalTime() {
		return trainArrivalTime;
	}
	public void setTrainArrivalTime(float trainArrivalTime) {
		this.trainArrivalTime = trainArrivalTime;
	}
	public Train1(int trainID, String trainName, float trainArrivalTime) {
		this.trainID = trainID;
		this.trainName = trainName;
		this.trainArrivalTime = trainArrivalTime;
	}
	public Train1() {
		
	}
	
	

}
