package com.ironhack.finbankspetros.repository;

import com.ironhack.finbankspetros.model.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubCategoryRepository extends JpaRepository<SubCategory, Long> {
    SubCategory findByName(String name);
}
