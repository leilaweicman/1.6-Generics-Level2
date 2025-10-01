# 1.6-Generics-Level2

## 📄 Description – Exercise Statement

This project contains the solution to the following Java exercises:

### Exercise 1
Modify the previous exercise so that **one of the arguments** of the generic method is **not generic**.

#### ✅ What was implemented
- `GenericMethodsFixed` class with a method:
  ```sh
  public <T, U> void printArguments(T arg1, U arg2, String fixedArg)
  ```
- Two parameters remain generic, while one (`String`) is fixed.
- `GenericMethodsFixedApp` with a `main()` to test the method using different combinations.

---

### Exercise 2
Modify the previous exercise so that the arguments of the generic method are a **list of variable arguments**.

#### ✅ What was implemented
- `GenericMethodsVarArgs` class with a method:
  ```sh
  @SafeVarargs
  public final <T> void printArguments(T... args)
  ```
- Supports any number of arguments of any type. 
- `GenericMethodsFixedApp` with a `main()` to test:
  - A `Persona`, `String`, and primitive values. 
  - A single string. 
  - Multiple integers.

---

## 💻 Technologies Used
- Java 17  
- IntelliJ IDEA  
- Git & GitHub  

---

## 📋 Requirements
- JDK 17 or higher installed  
- IntelliJ IDEA (or any Java-compatible IDE)  
- Git  

---

## 🛠️ Installation
Clone the repository and access the project folder:

```sh
git clone https://github.com/leilaweicman/1.6-Generics-Level2.git
cd 1.6-Generics-Level2
```

---

## ▶️ Execution

### Exercise 1

Compile and run:

```sh
javac -d out src/exercise1/*.java
java -cp out exercise1.GenericMethodsFixedApp
```

### Exercise 2

Compile and run:

```sh
javac -d out src/exercise2/*.java
java -cp out exercise2.GenericMethodsVarArgsApp
```

---

## 🌐 Deployment
Not applicable (local practice project).


---

## 🤝 Contributions

1. Fork this repository.
2. Create a new branch:
```sh
git checkout -b feature/NewFeature
```
3. Commit your changes:
```sh
git commit -m "Add NewFeature"
```
4. Commit your changes:
```sh
git push origin feature/NewFeature
```
5. Open a Pull Request.
