package bai2;

/**
 * BÀI 2 – Class Person có 2 field: name (String), age (int).
 * Constructor ném IllegalArgumentException nếu age < 0.
 */
public class Person {

    private final String name;
    private final int age;

    /**
     * Tạo đối tượng Person.
     *
     * @param name tên
     * @param age  tuổi (phải >= 0)
     * @throws IllegalArgumentException nếu age < 0
     */
    public Person(String name, int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi không được âm: " + age);
        }
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
