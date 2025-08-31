package com.excelFile.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exelFile.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, String> {

}
