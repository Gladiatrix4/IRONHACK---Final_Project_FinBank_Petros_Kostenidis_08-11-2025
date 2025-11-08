package com.ironhack.finbankspetros.controller;

import com.ironhack.finbankspetros.model.SubAccountType;
import com.ironhack.finbankspetros.service.SubAccountTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/sub_account_type")
public class SubAccountTypeController {

    private final SubAccountTypeService subAccountTypeService;

    public SubAccountTypeController(SubAccountTypeService subAccountTypeService) {
        this.subAccountTypeService = subAccountTypeService;
    }

    //------------------------------------------------------------------------------------------------------------------

    //POST      -       Create new SubAccountType
    @PostMapping()
    @ResponseStatus(code = HttpStatus.CREATED)
    public SubAccountType createSubAccountType(@RequestBody SubAccountType subAccountType){
        return subAccountTypeService.createSubAccountType(subAccountType);
    }

    //GET       -       Get All SubAccountTypes
    @GetMapping()
    public List<SubAccountType> getAllSubAccountTypes(){
        return subAccountTypeService.getAllSubAccountTypes();
    }

    //GET       -       Get SubAccountType by ID
    @GetMapping("/id/{id}")
    public Optional<SubAccountType> getSubAccountTypeById(@PathVariable long id) {
        return subAccountTypeService.getSubAccountTypeById(id);
    }

    //GET       -       Get SubAccountType by Name
    @GetMapping("/name/{name}")
    public SubAccountType getSubAccountTypeByName(@PathVariable String name) {
        return subAccountTypeService.getSubAccountTypeByName(name);
    }

    //DELETE    -       Delete SubAccountType
    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSubAccountType(@PathVariable long id) {
        subAccountTypeService.deleteSubAccountType(id);
    }
}
