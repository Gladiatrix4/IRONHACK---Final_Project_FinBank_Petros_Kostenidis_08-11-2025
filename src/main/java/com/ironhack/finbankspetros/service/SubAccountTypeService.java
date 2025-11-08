package com.ironhack.finbankspetros.service;

import com.ironhack.finbankspetros.model.SubAccountType;
import com.ironhack.finbankspetros.repository.SubAccountTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubAccountTypeService {

    private final SubAccountTypeRepository subAccountTypeRepository;

    public SubAccountTypeService(SubAccountTypeRepository subAccountTypeRepository) {
        this.subAccountTypeRepository = subAccountTypeRepository;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Create new SubAccountType
    public SubAccountType createSubAccountType(SubAccountType subAccountType){
        return subAccountTypeRepository.save(subAccountType);
    }

    //Get All SubAccountTypes
    public List<SubAccountType> getAllSubAccountTypes(){
        return subAccountTypeRepository.findAll();
    }

    //Get SubAccountType by ID
    public Optional<SubAccountType> getSubAccountTypeById(long id){
        return subAccountTypeRepository.findById(id);
    }

    //Get SubAccountType by Name
    public SubAccountType getSubAccountTypeByName(String name){
        return subAccountTypeRepository.findByName(name);
    }

    //Delete SubAccountType
    public void deleteSubAccountType(Long id){
        if (!subAccountTypeRepository.existsById(id)){
            throw new RuntimeException("Sub Account Type not found with id " + id);
        }
        subAccountTypeRepository.deleteById(id);
    }
}
