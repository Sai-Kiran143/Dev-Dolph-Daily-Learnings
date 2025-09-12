import java.util.*;

class Student1 implements Comparable<Student1> {
    int id;
    String name;

    Student1(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Natural order: by id
    @Override
    public int compareTo(Student1 other) {
        return this.id - other.id; // ascending order Sorting is done by comparing itself it compare by only itself
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}

public class ComparableExample {
    public static void main(String[] args) {
        List<Student1> list = new ArrayList<>();
        list.add(new Student1(3, "Kiran"));
        list.add(new Student1(1, "Sai"));
        list.add(new Student1(2, "Ravi"));

        Collections.sort(list); // sorts using compareTo()

        System.out.println(list);
    }
}
