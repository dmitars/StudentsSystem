package example.dto;

import java.util.Date;

public class ScheduleDTO {
    private int id;
    private String subject;
    private Date date;
    private String scheduleClass;


    public ScheduleDTO() {
    }

    public ScheduleDTO(int id, String subject, Date date) {
        this.id = id;
        this.subject = subject;
        this.date = date;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getScheduleClass() {
        return scheduleClass;
    }

    public void setScheduleClass(String scheduleClass) {
        this.scheduleClass = scheduleClass;
    }
}
