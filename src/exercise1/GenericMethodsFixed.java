package exercise1;

public class GenericMethodsFixed {

    public <T, U> void printArguments(T arg1, U arg2, String fixedArg) {
        System.out.println("Argument 1: " + arg1);
        System.out.println("Argument 2: " + arg2);
        System.out.println("Argument 3: " + fixedArg);
    }
}
