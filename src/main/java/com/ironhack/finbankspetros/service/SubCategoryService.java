package com.ironhack.finbankspetros.service;

import com.ironhack.finbankspetros.enums.CategoryAttribute;
import com.ironhack.finbankspetros.model.SubCategory;
import com.ironhack.finbankspetros.repository.SubCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubCategoryService {

    private final SubCategoryRepository subCategoryRepository;

    public SubCategoryService(SubCategoryRepository subCategoryRepository) {
        this.subCategoryRepository = subCategoryRepository;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Get All SubCategories
    public List<SubCategory> getAllSubCategories(){
        return subCategoryRepository.findAll();
    }

    //Get SubCategory by ID
    public Optional<SubCategory> getSubCategoryById(long id) {
        return subCategoryRepository.findById(id);
    }

    //Get SubCategory by Name
    public SubCategory getSubCategoryByName(String name) {
        return subCategoryRepository.findByName(name);
    }

    //Update SubCategory
    public SubCategory updateSubCategory(Long id, SubCategory updatedSubCategory){
        SubCategory existingSubCategory = subCategoryRepository.findById(id)
                .orElseThrow(()->new RuntimeException("SubCategory not found with id " + id));

        if (updatedSubCategory.getName() != null)
            existingSubCategory.setName(updatedSubCategory.getName());

        return subCategoryRepository.save(existingSubCategory);
    }

    //Delete SubCategory
    public void deleteSubCategory(Long id){
        if (!subCategoryRepository.existsById(id)) {
            throw new RuntimeException("SubCategory not found with id " + id);
        }
        subCategoryRepository.deleteById(id);
    }
}
