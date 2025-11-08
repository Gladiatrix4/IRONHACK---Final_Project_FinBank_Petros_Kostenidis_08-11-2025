package com.ironhack.finbankspetros.service;

import com.ironhack.finbankspetros.enums.CategoryAttribute;
import com.ironhack.finbankspetros.model.Category;
import com.ironhack.finbankspetros.model.SubCategory;
import com.ironhack.finbankspetros.repository.CategoryRepository;
import com.ironhack.finbankspetros.repository.SubCategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final SubCategoryRepository subCategoryRepository;

    public CategoryService(CategoryRepository categoryRepository, SubCategoryRepository subCategoryRepository) {
        this.categoryRepository = categoryRepository;
        this.subCategoryRepository = subCategoryRepository;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Create new Category
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    //Get All Categories
    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    //Get Category by ID
    public Optional<Category> getCategoryById(long id) {
        return categoryRepository.findById(id);
    }

    //Get Category by Name
    public Category getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }

    //Get Category by Attribute
    public List<Category> getCategoryByAttribute(CategoryAttribute categoryAttribute){
        return categoryRepository.findByCategoryAttribute(categoryAttribute);
    }

    //Update Category
    public Category updateCategory(Long id, Category updatedCategory) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Category not found with id " + id));

        if (updatedCategory.getName() != null)
            existingCategory.setName(updatedCategory.getName());

        if (updatedCategory.getColor() != null)
            existingCategory.setColor(updatedCategory.getColor());

        if (updatedCategory.getCategoryAttribute() != null)
            existingCategory.setCategoryAttribute(updatedCategory.getCategoryAttribute());

        return categoryRepository.save(existingCategory);
    }

    //Delete Category
    public void deleteCategory(Long id){
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category not found with id " + id);
        }
        categoryRepository.deleteById(id);
    }

    //Add SubCategory to Category
    @Transactional
    public Category addSubCategoryToCategory(Long id, SubCategory subCategory){
        Category category = categoryRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Category not found with id " + id));

        subCategory.setCategory(category);
        subCategoryRepository.save(subCategory);

        category.getSubCategories().add(subCategory);
        return categoryRepository.save(category);
    }
}
