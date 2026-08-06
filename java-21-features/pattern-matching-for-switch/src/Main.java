import java.util.List;

public class Main {
    public static void main(String[] args) {
        Object[] objects = {"Skedaddle!", 67, 6.9, true};
        for (Object object : objects) {
            checkTypes(object);
        }
    }

    public static void checkTypes(Object object) {
        // Pattern matching (testing data on particular structure) is possible now in switches
        switch (object) {
            case String s       -> System.out.printf("%s is a String!\n", s);
            case Integer i      -> System.out.printf("%d is a Integer!\n", i);
            case Double d       -> System.out.printf("%.1f is a Double!\n", d);
            case Boolean b      -> System.out.printf("%b is a Boolean!\n", b);
            default -> System.out.println("Type was not recognized!\n");
        }
    }
}