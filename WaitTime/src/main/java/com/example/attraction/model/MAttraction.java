package com.example.attraction.model;

import lombok.Data;

@Data
public class MAttraction {

	public int attractionId;
	public String attractionName;
	public int minAge;
	public int maxAge;
	public int minHeight;
	public int maxHeight;
	public boolean guardianFlg;
	public int guardianMax;
	public int waitNum;
	public int waitTime;
}
