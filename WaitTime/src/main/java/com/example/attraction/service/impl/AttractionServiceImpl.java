package com.example.attraction.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.attraction.model.MAttraction;
import com.example.attraction.service.AttractionService;
import com.example.repository.AttractionMapper;

@Service
public class AttractionServiceImpl implements AttractionService{

	@Autowired
	private AttractionMapper mapper;
	@Override
	public List<MAttraction> getAttractionName() {
		return mapper.findAttraction();
	}

	@Override
	public List<MAttraction> getHistory() {
		return mapper.findHistory();
	}

}
