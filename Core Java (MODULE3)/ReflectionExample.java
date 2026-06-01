import java.lang.reflect.*;

public class ReflectionExample {
    public static void main(String[] args) throws Exception {
        Class<?> cls = Class.forName("SimpleClassForJavap");
        for (Method m : cls.getDeclaredMethods()) System.out.println(m.getName());
    }
}
