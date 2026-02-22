package model;

public class Student {
    private int id;
    private String rollNo;
    private String name;
    private String email;
    private int age;

    public Student(int id, String rollNo, String name, String email, int age) {
        this.id = id;
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", rollNo='" + rollNo + "', name='" + name + "', email='" + email + "', age=" + age + "}";
    }
}

