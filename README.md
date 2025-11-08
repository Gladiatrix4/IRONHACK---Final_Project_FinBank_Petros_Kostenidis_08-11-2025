🟢 Description
------------------------------------------------------------------------------------------------------------------------------------------------------------

FinBank is a multi-account financial management platform that provides users with a unified view of their transactions across all connected bank accounts.
It simplifies financial tracking by automatically organizing transactions into customizable categories such as groceries, rent, or salary.

Users can:
    Aggregate transactions from multiple banks into one dashboard.
    Categorize and analyze both income and expenses.
    Visualize spending distribution across categories and accounts.
    Perform advanced searches and queries to extract insights based on specific criteria (date, amount, category, etc.).

The ultimate goal is to give users a clear, data-driven overview of their financial behavior, helping them make smarter budgeting and investment decisions.

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Diagrams
------------------------------------------------------------------------------------------------------------------------------------------------------------

    Simplest Class Diagram
![java_3_simplest.png](java_3_simplest.png)

    Simple Class Diagram
![java_2_simpler.png](java_2_simpler.png)

    UML Class Diagram
![java.png](java.png)

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Setup
------------------------------------------------------------------------------------------------------------------------------------------------------------

Java 17+

Maven 3+

MySQL

IntelliJ IDEA

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Technologies Used
------------------------------------------------------------------------------------------------------------------------------------------------------------
Category	            -   Technology
_______________________________________
Language                -   Java 17

Framework               -   Spring Boot 3

Database                -   MySQL

Security                -   Spring Security

ORM                     -  	JPA / Hibernate

Testing                 -   JUnit 5

Visualization           -   UML / Graphviz

Build Tool              -   Maven

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Controllers and Routes structure
------------------------------------------------------------------------------------------------------------------------------------------------------------
🔘UserController - Username + Password for logging into the application

🔘RoleController - Manages the authority of each user

🔘GreetController - Greeting the user

🔵MyUserController - Managing personalised user operations (CRUD)

🔵AccountController - Managing personalised account operations (CRUD)

🔵SubAccountController - Managing personalised sub_account operations (CRUD)

🔵SubAccountTypeController - Managing personalised sub_account_type operations (CRUD)

🔵TransactionController - Managing personalised transaction operations (CRUD)


🔴CategoryController - Managing personalised category operations (CRUD)

🔴SubCategoryController - Managing personalised sub_category operations (CRUD)

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Extra links
------------------------------------------------------------------------------------------------------------------------------------------------------------

https://docs.google.com/presentation/d/1WCuQ4Kx1bjQdNDmxjby1YZDAPT8TuLghhKyL2W8b7DM/edit?usp=sharing

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Future Work
------------------------------------------------------------------------------------------------------------------------------------------------------------

❗ 1. Structuring the upgrading process of a MyUser to a PremiumUser properly

❗ 2. Implementation of proper validation (@Valid)

❗ 3. Adding Balance to SubAccounts that can be seen per SubAccount, Per Account and per MyUser

❗ 4. Adding +/ Improving end points for Transaction

❗ 5. Constructing proper Frontend

❗ 6. General improvements

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Resources
------------------------------------------------------------------------------------------------------------------------------------------------------------

-

------------------------------------------------------------------------------------------------------------------------------------------------------------

🟢 Team members
------------------------------------------------------------------------------------------------------------------------------------------------------------

Petros Kostenidis - Lead Developer

------------------------------------------------------------------------------------------------------------------------------------------------------------