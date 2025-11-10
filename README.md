# Java_JPA_Hibernate-lab-05_Solved

## 1. Exercise

Working with EntityManager

Goal

Learn how to create and use EntityManager abstraction for managing entity persistent state.

Subject

You have the following domain objects (with all persistence attributes defined): Company, Department and Employee.

Also you have **CompanyService** object that is purposed for managing the Company entity. 

It has the following methods:

o	**getCompany(int)::Company** – finds and returns a company entity by the given identifier

o	**saveCompany(Company)::void** – saves the state of given company entity to database

o	**init()::void** – (initializes database) creates a single company entity with name “Microsoft”

**Description**

1.	Open module jpa-lab-05.

2.	Look on the classes in “edu.jpa.entity” package to be aware about domain objects and its structure.

3.	Open file META-INF/persistence.xml and configure Persistence Unit (PU):

o	Specify name of PU for persistence-unit (ex: persistenceUnits.lab05)

o	Specify entity classes (class element inside the persistence-unit): Company, Department, Employee

o	Take a look on “properties” element and learn the properties

4.	Open class CompanyService and create EntityManagerFactory instance: emf = Persistence.createEntityManagerFactory("persistenceUnits.lab05") in static block. EntityManagerFactory is needed to create EntityManager instance.

5.	Open class CompanyService and implement methods: getCompany(int), saveCompany(Company) and init(). See the “Subject” section for the purpose of the methods.

**Implementing methods getCompany(int)**

6.	Create EntityManager instance: 

EntityManager em = emf.createEntityManager()

7.	Begin transaction: 

em.getTransaction().begin()

8.	Perform the entity search: 

Company res = em.find(Company.class, id)

9.	Finish the transaction: 

em.getTransaction().rollback()

10.	Return the found entity

**Implementing methods saveCompany(Company)**

11.	Create EntityManager instance: 

EntityManager em = emf.createEntityManager()

12.	Begin transaction: 

em.getTransaction().begin()

13.	Merge given entity into persistence context: 

em.merge(company)

14.	Finish the transaction: 

em.getTransaction().commit()

Question: Why the merge() method is used (not persist())?

**Implementing methods init()**

15.	Create EntityManager instance: 

EntityManager em = emf.createEntityManager()

16.	Begin transaction: 

em.getTransaction().begin()

17.	Create the company object and persist it: 

final Company company = new Company();

company.setName("Microsoft");

em.persist(company);

18.	Finish the transaction: 

em.getTransaction().commit()

Question: Why the persist() method is used (not merge())?

19.	Open class Launcher and analyze it.

20.	Run the class Launcher.

21.	Open database DB_LAB_05 using MySQL Workbench and look on the created database objects.

## 2. Solution

Verify schema exists

```
SELECT SCHEMA_NAME FROM INFORMATION_SCHEMA.SCHEMATA WHERE SCHEMA_NAME = 'JPA_DB_05';
```

Switch to schema

```
USE JPA_DB_05;
```

List created tables

```
SHOW TABLES;
```

Verify company record created/updated

```
SELECT id, name FROM Company ORDER BY id;
```

Optional sanity checks

```
SELECT COUNT(*) AS dept_count FROM Department;
SELECT COUNT(*) AS emp_count FROM Employee;
SHOW CREATE TABLE Company;
SHOW CREATE TABLE Department;
```

## 3. How to Run the Application in VSCode

Open the Terminal Window in VSCode and execute this commandÑ

```
mvn -q -DskipTests exec:java
```

<img width="1919" height="1021" alt="image" src="https://github.com/user-attachments/assets/fc9befe2-f35f-4427-be68-bf58dcc36b8a" />

## 4. Application Output (MySQL database)

<img width="1918" height="1013" alt="image" src="https://github.com/user-attachments/assets/6d6247f1-4174-458f-98bc-b06224b5f331" />


