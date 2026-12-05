
import java.io.Serializable;

// Abstract class: Doctor aur Patient dono ek Person hain
public abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private int age;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // har child class apna role khud batayegi
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " #" + id + " | " + name + " | Age: " + age;
    }

}
