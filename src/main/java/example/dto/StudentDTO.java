package example.dto;

import java.util.List;

public class StudentDTO {
    private int id;
    private String name;
    private String studentClass;
    private int age;

    private List<ScheduleDTO> schedules;

    public StudentDTO() {
    }

    public StudentDTO(int id, String name, String studentClass, List<ScheduleDTO> schedules) {
        this.id = id;
        this.name = name;
        this.studentClass = studentClass;
        this.schedules = schedules;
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

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public List<ScheduleDTO> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<ScheduleDTO> schedules) {
        this.schedules = schedules;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
