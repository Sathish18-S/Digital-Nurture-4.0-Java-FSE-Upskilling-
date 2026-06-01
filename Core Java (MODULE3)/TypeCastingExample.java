public class TypeCastingExample {
    public static void main(String[] args) {
        double doubleValue = 9.78;
        int intValue = (int) doubleValue;
        int originalInt = 5;
        double castDouble = originalInt;
        System.out.println(intValue);
        System.out.println(castDouble);
    }
}
