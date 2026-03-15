package com.example.form;

import javax.validation.constraints.Min;

import lombok.Data;

@Data
public class AttractionForm {
	public int attractionId;
	@Min(value = 1)
	public int age;
	@Min(value = 1)
	public int height;
	public boolean guardian;

}
