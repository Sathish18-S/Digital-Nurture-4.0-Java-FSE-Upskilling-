public class PatternMatchingSwitch {
    public static void check(Object o) {
        if (o instanceof Integer) System.out.println("Integer: " + o);
        else if (o instanceof String) System.out.println("String: " + o);
        else if (o instanceof Double) System.out.println("Double: " + o);
        else System.out.println("Other");
    }

    public static void main(String[] args) {
        check(10);
        check("hello");
        check(3.14);
    }
}
