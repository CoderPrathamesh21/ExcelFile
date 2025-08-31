package com.excelFile.controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.excelFile.services.ExcelService;

@RestController
@RequestMapping("/categories")
public class CategoryController {
	
	private ExcelService service;
	
	@RequestMapping("/excel")
	public ResponseEntity<Resource> download() throws IOException {
		
		String filename = "categories.xlsx";
		
		ByteArrayInputStream actualData = service.getActualData();
		
		InputStreamResource file = new InputStreamResource(actualData);
		
		ResponseEntity<Resource> body = ResponseEntity.ok()
			.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" +filename)
			.contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
			.body(file);
		
		return body;
	}

}
