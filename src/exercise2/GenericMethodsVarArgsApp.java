package exercise2;

import common.Person;

public class GenericMethodsVarArgsApp {
    public static void main(String[] args) {
        GenericMethodsVarArgs genericMethod = new GenericMethodsVarArgs();

        Person person = new Person("Alice", "Smith", 30);

        genericMethod.printArguments(person, "Hello", 42, true, 3.14);
        genericMethod.printArguments("Only one");
        genericMethod.printArguments(1, 2, 3, 4, 5);

    }
}
