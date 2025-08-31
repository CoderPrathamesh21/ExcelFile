package com.excelFile.services;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelFile.helper.Helper;
import com.excelFile.repo.CategoryRepo;
import com.exelFile.entity.Category;

@Service
public class ExcelService {
	
	@Autowired
	private CategoryRepo categoryRepo;
	
	public ByteArrayInputStream getActualData() throws IOException {
		
		List<Category> all = categoryRepo.findAll();
		
		ByteArrayInputStream byteArrayInputStream = Helper.dataToExcel(all);
		
		return byteArrayInputStream;
	}
	

}
