package example.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(schema = "school", name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column
    private int age;

    @Column(name = "class", nullable = false)
    private String studentClass;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Schedule> schedules;


    public Student() {
    }

    public Student(int id, String name, int age, String studentClass) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.studentClass = studentClass;
    }

    public Student(String name, int age, String studentClass) {
        this.name = name;
        this.age = age;
        this.studentClass = studentClass;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }


    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<Schedule> schedules) {
        this.schedules = schedules;
    }
}


