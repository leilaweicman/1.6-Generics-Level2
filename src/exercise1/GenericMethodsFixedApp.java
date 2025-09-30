package exercise1;

import common.Person;

public class GenericMethodsFixedApp {
    public static void main(String[] args) {
        GenericMethodsFixed genericMethod = new GenericMethodsFixed();

        Person person = new Person("Alice", "Smith", 30);

        genericMethod.printArguments(person, 42, "Hello");
        genericMethod.printArguments( 123.45, false, "First");
        genericMethod.printArguments(99, person, "Test");
    }
}
