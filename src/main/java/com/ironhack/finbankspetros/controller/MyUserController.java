package com.ironhack.finbankspetros.controller;

import com.ironhack.finbankspetros.model.MyUser;
import com.ironhack.finbankspetros.model.Account;
import com.ironhack.finbankspetros.model.PremiumUser;
import com.ironhack.finbankspetros.service.MyUserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/my_user")
public class MyUserController {

    private final MyUserService myUserService;

    public MyUserController(MyUserService myUserService) {
        this.myUserService = myUserService;
    }

    //------------------------------------------------------------------------------------------------------------------

    //POST      -       Create new User
    @PostMapping()
    @ResponseStatus(code = HttpStatus.CREATED)
    public MyUser createMyUser(@RequestBody MyUser myUser) {
        return myUserService.createMyUser(myUser);
    }

    //PUT       -       Upgrade MyUser to PremiumUser
    @PutMapping("/id/{id}/upgrade")
    public ResponseEntity<PremiumUser> upgradeToPremium(@PathVariable long id, @RequestBody PremiumUser premiumUser) {
        PremiumUser upgradedUser = myUserService.upgradeToPremium(id, premiumUser);
        return ResponseEntity.ok(upgradedUser);
    }

    //GET       -       Get All Users
    @GetMapping()
    public List<MyUser> getAllMyUsers() {
        return myUserService.getAllMyUsers();
    }

    //GET       -       Get MyUser by ID
    @GetMapping("/id/{id}")
    public Optional<MyUser> getMyUserById(@PathVariable long id) {
        return myUserService.getMyUserById(id);
    }

    //GET       -       Get MyUser by Name
    @GetMapping("/name/{name}")
    public MyUser getMyUserByName(@PathVariable String name) {
        return myUserService.getMyUserByName(name);
    }

    //PUT       -       Update MyUser
    @PutMapping("/id/{id}")
    public MyUser updateMyUser(@PathVariable long id, @RequestBody MyUser myUser) {
        return myUserService.updateMyUser(id,myUser);
    }

    //DELETE    -       Delete MyUser
    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMyUser(@PathVariable long id){
        myUserService.deleteMyUser(id);
    }

    //PUT       -       Add Account to MyUser
    @PutMapping("/id/{id}/accounts")
    public MyUser addAccountToMyUser(@PathVariable long id, @RequestBody Account account){
        MyUser updatedUser = myUserService.addAccountToMyUser(id,account);
        return ResponseEntity.ok(updatedUser).getBody();
    }
}
