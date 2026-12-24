import java.util.*;

public class Demo2 {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Ravi");
        names.add("Priya");
        names.add("Kiran");

        System.out.println(names.size());

        System.out.println(names.contains("Ravi"));

        names.remove("Priya");

        System.out.println(names);

        System.out.println(names.isEmpty());

        names.clear();

        System.out.println(names);
    }
}