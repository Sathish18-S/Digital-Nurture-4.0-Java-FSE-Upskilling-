import java.util.*;

public class RecordsExample {
    public record Person(String name,int age) {}

    public static void main(String[] args) {
        List<Person> people = List.of(new Person("Alice",30), new Person("Bob",20));
        people.stream().filter(p -> p.age() > 21).forEach(p -> System.out.println(p));
    }
}
