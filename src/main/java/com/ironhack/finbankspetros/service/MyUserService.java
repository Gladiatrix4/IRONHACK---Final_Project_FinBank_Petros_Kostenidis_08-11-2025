package com.ironhack.finbankspetros.service;

import com.ironhack.finbankspetros.model.Account;
import com.ironhack.finbankspetros.model.MyUser;
import com.ironhack.finbankspetros.model.PremiumUser;
import com.ironhack.finbankspetros.repository.AccountRepository;
import com.ironhack.finbankspetros.repository.MyUserRepository;
import com.ironhack.finbankspetros.repository.PremiumUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MyUserService {

    private final MyUserRepository myUserRepository;
    private final PremiumUserRepository premiumUserRepository;
    private final AccountRepository accountRepository;

    public MyUserService(MyUserRepository myUserRepository, AccountRepository accountRepository, PremiumUserRepository premiumUserRepository) {
        this.myUserRepository = myUserRepository;
        this.accountRepository = accountRepository;
        this.premiumUserRepository = premiumUserRepository;
    }

    //------------------------------------------------------------------------------------------------------------------

    //Create new MyUser
    public MyUser createMyUser(MyUser myUser) {
        return myUserRepository.save(myUser);
    }

    //Upgrade MyUser to PremiumUser
    @Transactional
    public PremiumUser upgradeToPremium(Long id, PremiumUser premiumUser){

        MyUser existingMyUser = myUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        PremiumUser newPremiumUser = new PremiumUser(existingMyUser, premiumUser.getSubscriptionLevel(), premiumUser.getPremiumStartDate());

        premiumUser.setId(existingMyUser.getId());

        newPremiumUser.getAccounts().forEach(acc -> acc.setMyUser(newPremiumUser));

        myUserRepository.deleteById(id);
        myUserRepository.flush();

        return premiumUserRepository.save(newPremiumUser);
    }

    //Get All MyUsers
    public List<MyUser> getAllMyUsers(){
        return myUserRepository.findAll();
    }

    //Get MyUser by ID
    public Optional<MyUser> getMyUserById(long id) {
        return myUserRepository.findById(id);
    }
    
    //Get MyUser by Name
    public MyUser getMyUserByName(String name) {
        return myUserRepository.findByName(name);
    }

    //Update MyUser
    public MyUser updateMyUser(Long id, MyUser updatedMyUser) {
        MyUser existingMyUser = myUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        if (updatedMyUser.getName() != null)
            existingMyUser.setName(updatedMyUser.getName());

        if (updatedMyUser.getAbbreviation() != null)
            existingMyUser.setAbbreviation(updatedMyUser.getAbbreviation());

        if (updatedMyUser.getColor() != null)
            existingMyUser.setColor(updatedMyUser.getColor());

        return myUserRepository.save(existingMyUser);
    }

    //Delete MyUser
    public void deleteMyUser(Long id) {
        if (!myUserRepository.existsById(id)) {
            throw new RuntimeException("User not found with id " + id);
        }
        myUserRepository.deleteById(id);
    }

    //Add Account to MyUser
    @Transactional
    public MyUser addAccountToMyUser(Long id, Account account) {
        MyUser myuser = myUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        account.setMyUser(myuser);
        accountRepository.save(account);

        myuser.getAccounts().add(account);
        return myUserRepository.save(myuser);
    }
}
