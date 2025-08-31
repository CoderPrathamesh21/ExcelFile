package com.exelFile.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="categories")
public class Category {
	
	@Id
	@Column(name="id")
	private String CategoryId;
	
	@Column(name="category_title")
	private String title;
	
	@Column(name="category_desc")
	private String descrition;
	
	@Column(name="category_rangeprice")
	private int rangePrice;

	public Category() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getCategoryId() {
		return CategoryId;
	}

	public void setCategoryId(String categoryId) {
		CategoryId = categoryId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescrition() {
		return descrition;
	}

	public void setDescrition(String descrition) {
		this.descrition = descrition;
	}

	public int getRangePrice() {
		return rangePrice;
	}

	public void setRangePrice(int rangePrice) {
		this.rangePrice = rangePrice;
	}
	
	

}
