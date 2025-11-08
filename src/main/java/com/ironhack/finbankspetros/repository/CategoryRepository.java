package com.ironhack.finbankspetros.repository;

import com.ironhack.finbankspetros.enums.CategoryAttribute;
import com.ironhack.finbankspetros.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findByName(String name);
    List<Category> findByCategoryAttribute(CategoryAttribute categoryAttribute);
}
