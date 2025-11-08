package com.ironhack.finbankspetros.controller;

import com.ironhack.finbankspetros.enums.CategoryAttribute;
import com.ironhack.finbankspetros.model.Category;
import com.ironhack.finbankspetros.model.SubCategory;
import com.ironhack.finbankspetros.service.CategoryService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    //------------------------------------------------------------------------------------------------------------------

    //POST      -       Create new Category
    @PostMapping()
    @ResponseStatus(code = HttpStatus.CREATED)
    public Category createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category);
    }

    //GET       -       Get All Categories
    @GetMapping()
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }

    //GET       -       Get Category by ID
    @GetMapping("/id/{id}")
    public Optional<Category> getCategoryById(@PathVariable long id){
        return categoryService.getCategoryById(id);
    }

    //GET       -       Get Category by Name
    @GetMapping("/name/{name}")
    public Category getCategoryByName(@PathVariable String name){
        return categoryService.getCategoryByName(name);
    }

    //GET       -       Get Category by Attribute
    @GetMapping("/attribute/{attribute}")
    public List<Category> getCategoryByAttribute(@PathVariable CategoryAttribute attribute){
        return categoryService.getCategoryByAttribute(attribute);
    }

    //PUT       -       Update Category
    @PutMapping("/id/{id}")
    public Category updateCategory(@PathVariable long id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    //DELETE    -       Delete Category
    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable long id){
        categoryService.deleteCategory(id);
    }

    //PUT       -       Add SubCategory to Category
    @PutMapping("/id/{id}/sub_categories")
    public Category addSubCategoryToCategory(@PathVariable long id, @RequestBody SubCategory subCategory){
        Category updatedCategory = categoryService.addSubCategoryToCategory(id,subCategory);
        return ResponseEntity.ok(updatedCategory).getBody();
    }
}
