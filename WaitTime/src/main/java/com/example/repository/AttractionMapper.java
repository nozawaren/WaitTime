package com.example.repository;

import java.util.List;

import com.example.attraction.model.MAttraction;

public interface AttractionMapper {
	public List<MAttraction> findAttraction();
	public List<MAttraction> findHistory();
}
