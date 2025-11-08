package com.ironhack.finbankspetros.controller;

import com.ironhack.finbankspetros.model.SubCategory;
import com.ironhack.finbankspetros.service.SubCategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/sub_category")
public class SubCategoryController {

    private final SubCategoryService subCategoryService;

    public SubCategoryController(SubCategoryService subCategoryService) {
        this.subCategoryService  = subCategoryService;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Get All SubCategories
    @GetMapping()
    public List<SubCategory> getAllSubCategories(){
        return subCategoryService.getAllSubCategories();
    }

    //Get SubCategory by ID
    @GetMapping("/id/{id}")
    public Optional<SubCategory> getSubCategoryById(@PathVariable long id){
        return subCategoryService.getSubCategoryById(id);
    }

    //Get SubCategory by Name
    @GetMapping("/name/{name}")
    public SubCategory getSubCategoryByName(@PathVariable String name){
        return subCategoryService.getSubCategoryByName(name);
    }

    //Update SubCategory
    @PutMapping("/id/{id}")
    public SubCategory updateSubCategory(@PathVariable long id, @RequestBody SubCategory subCategory) {
        return subCategoryService.updateSubCategory(id, subCategory);
    }

    //Delete SubCategory
    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSubCategory(@PathVariable long id){
        subCategoryService.deleteSubCategory(id);
    }
}
