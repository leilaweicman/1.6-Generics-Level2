package exercise2;

public class GenericMethodsVarArgs {

    @SafeVarargs
    public final <T> void printArguments(T... args) {
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + (i + 1) + ": " + args[i]);
        }
    }
}
