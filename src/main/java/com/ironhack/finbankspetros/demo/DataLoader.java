package com.ironhack.finbankspetros.demo;

import com.ironhack.finbankspetros.model.*;
import com.ironhack.finbankspetros.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import static com.ironhack.finbankspetros.enums.CategoryAttribute.*;
import static com.ironhack.finbankspetros.enums.Attribute.*;
import static com.ironhack.finbankspetros.enums.CategoryAttribute.Expense;
import static com.ironhack.finbankspetros.enums.CategoryAttribute.Income;
import static com.ironhack.finbankspetros.enums.Currency.*;
import static com.ironhack.finbankspetros.enums.Liability.*;
import static com.ironhack.finbankspetros.enums.TransactionType.*;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserService userService;
    private final RoleService roleService;

    private final MyUserService myUserService;
    private final SubAccountTypeService subAccountTypeService;
    private final AccountService accountService;
    private final SubAccountService subAccountService;
    private final CategoryService categoryService;
    private final SubCategoryService subCategoryService;

    @Override
    public void run(String... args) throws Exception {
        roleService.save(new Role("ROLE_USER"));
        roleService.save(new Role("ROLE_ADMIN"));

        userService.saveUser(new User("Petros Kostenidis", "petrzkos95", "Amazonian546"));
        userService.saveUser(new User("Juri Geller", "geljur_5", "1234"));
        userService.saveUser(new User("Lara Croft", "lacrof", "1234"));
        userService.saveUser(new User("Sara Bomb", "bom1sar", "1234"));

        roleService.addRoleToUser("petrzkos95", "ROLE_USER");
        roleService.addRoleToUser("petrzkos95", "ROLE_ADMIN");
        roleService.addRoleToUser("geljur_5", "ROLE_USER");
        roleService.addRoleToUser("lacrof", "ROLE_USER");
        roleService.addRoleToUser("bom1sar", "ROLE_USER");

        //--------------------------------------------------------------------------------------------------------------

        //Creating 3 MyUsers
        MyUser petros = myUserService.createMyUser(new MyUser("Petros Kostenidis","PEKO","#FF3344",new ArrayList<Account>()));
        MyUser lara = myUserService.createMyUser(new MyUser("Lara Croft","LACO","#4A90E2",new ArrayList<Account>()));
        MyUser loser = myUserService.createMyUser(new MyUser("Loser Doomed","LODO","#5DADE2",new ArrayList<Account>()));

        //Creating 7 SubAccountTypes
        var checking = subAccountTypeService.createSubAccountType(new SubAccountType("Checking Account","#DC143C"));
        var deposit = subAccountTypeService.createSubAccountType(new SubAccountType("Deposit Account (D)","#5DADE2"));
        var savings = subAccountTypeService.createSubAccountType(new SubAccountType("Savings Account","#2ECC71"));
        var emergency = subAccountTypeService.createSubAccountType(new SubAccountType("Emergency Fund Account","#F39C12"));
        var credit =  subAccountTypeService.createSubAccountType(new SubAccountType("Credit (Card) Account","#8E44AD"));
        var invest =  subAccountTypeService.createSubAccountType(new SubAccountType("Investment Account","#FF6F61"));
        var crypto  = subAccountTypeService.createSubAccountType(new SubAccountType("Crypto Account","#95A5A6"));

        //Creating 6 Accounts, 2 for each MyUser ( 2 * 3 = 6 )
        Account a1 = new Account("J.P.Morgan", "JPM", "#FF3344", new ArrayList<SubAccount>());
        myUserService.addAccountToMyUser(petros.getId(), a1);
        Account a2 = new Account("Goldman Sachs", "GS", "#4A90E2",new ArrayList<SubAccount>());
        myUserService.addAccountToMyUser(petros.getId(), a2);
        Account b1 = new Account("Citibank", "CITI", "#2ECC71",new ArrayList<SubAccount>());
        myUserService.addAccountToMyUser(lara.getId(), b1);
        Account b2 = new Account("Deutsche Bank", "DB", "#F1C40F",new ArrayList<SubAccount>());
        myUserService.addAccountToMyUser(lara.getId(), b2);
        Account c1 = new Account("Barclays", "BARC", "#8E44AD",new ArrayList<SubAccount>());
        myUserService.addAccountToMyUser(loser.getId(), c1);
        Account c2 = new Account("HSBC Holdings", "HSBC", "#FF6F61",new ArrayList<SubAccount>());
        myUserService.addAccountToMyUser(loser.getId(), c2);

        //Creating SubAccounts
        SubAccount sa1 = new SubAccount("DE67 0098 8908 8504 2437 31", checking, EUR, 1);
        accountService.addSubAccountToAccount(a1.getId(), sa1);
        SubAccount sa2 = new SubAccount("GB98 LSOT 8541 7634 7059 68",deposit,EUR,1);
        accountService.addSubAccountToAccount(a1.getId(), sa2);

        SubAccount sa3 = new SubAccount("FR65 IXVY 2RBF 2NLL V14S CB13 IWR",credit,EUR,1);
        accountService.addSubAccountToAccount(a2.getId(), sa3);
        SubAccount sa4 = new SubAccount("ES39 4569 4196 4890 5499 3597",savings,EUR,1);
        accountService.addSubAccountToAccount(a2.getId(), sa4);

        SubAccount sa5 = new SubAccount("IT59 B965 1285 6325 W4JD RRXT K5B",emergency,EUR,1);
        accountService.addSubAccountToAccount(b1.getId(), sa5);

        SubAccount sa6 = new SubAccount("NL60 NQYE 9767 1705 06",invest,EUR,1);
        accountService.addSubAccountToAccount(b2.getId(), sa6);

        SubAccount sa7 = new SubAccount("BE54 3937 8308 9657",emergency,EUR,1);
        accountService.addSubAccountToAccount(c1.getId(), sa7);

        SubAccount sa8 = new SubAccount("CH16 BFI0 8G5C 5YY1 1TKX G",checking,EUR,1);
        accountService.addSubAccountToAccount(c2.getId(), sa8);

        //Creating Categories

        Category ci1 = categoryService.createCategory(new Category("Earned","#5DADE2",Income,new ArrayList<>()));
        Category ci2 = categoryService.createCategory(new Category("Profit","#2980B9",Income,new ArrayList<>()));

        Category ce1 = categoryService.createCategory(new Category("Accommodation","#DC143C",Expense,new ArrayList<>()));
        Category ce2 = categoryService.createCategory(new Category("Grocery","#E74C3C",Expense,new ArrayList<>()));
        Category ce3 = categoryService.createCategory(new Category("Transportation","#C0392B",Expense,new ArrayList<>()));
        Category ce4 = categoryService.createCategory(new Category("Household","#800000",Expense,new ArrayList<>()));

        //Creating SubCategories
        SubCategory si1 = new SubCategory("salary");
        categoryService.addSubCategoryToCategory(ci1.getId(), si1);

        SubCategory se1 = new SubCategory("rent");
        categoryService.addSubCategoryToCategory(ce1.getId(), se1);

        SubCategory se2 = new SubCategory("electricity");
        categoryService.addSubCategoryToCategory(ce1.getId(), se2);
    }
}
