package example.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(schema = "school", name = "schedule")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String subject;

    @Column(name = "lesson_date", nullable = false)
    private Date lessonDate;

    @Column(name = "class", nullable = false)
    private String scheduleClass;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(referencedColumnName = "class", name = "class", updatable = false, insertable = false)
    private Student student;

    public Schedule() {
    }

    public Schedule(String subject, Date lessonDate, String scheduleClass) {
        this.subject = subject;
        this.lessonDate = lessonDate;
        this.scheduleClass = scheduleClass;
    }

    public Schedule(int id, String subject, Date lessonDate, String scheduleClass) {
        this.id = id;
        this.subject = subject;
        this.lessonDate = lessonDate;
        this.scheduleClass = scheduleClass;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Date getLessonDate() {
        return lessonDate;
    }

    public void setLessonDate(Date lessonDate) {
        this.lessonDate = lessonDate;
    }

    public String getScheduleClass() {
        return scheduleClass;
    }

    public void setScheduleClass(String scheduleClass) {
        this.scheduleClass = scheduleClass;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
