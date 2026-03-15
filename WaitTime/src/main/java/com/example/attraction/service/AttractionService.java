package com.example.attraction.service;

import java.util.List;

import com.example.attraction.model.MAttraction;

public interface AttractionService {

	public List<MAttraction> getAttractionName();
	
	public List<MAttraction> getHistory();
}
