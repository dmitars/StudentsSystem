package example.service;

import example.controller.ScheduleController;
import example.dto.StudentDTO;
import example.model.Student;
import example.repo.StudentRepository;
import example.utils.ErrorUtils;
import jakarta.ws.rs.core.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.stream.Collectors;

public class StudentService {
    private static final Logger logger = LogManager.getLogger();
    private final StudentRepository studentRepository = new StudentRepository();


    public Response create(StudentDTO studentDto) {
        try {
            if(studentDto.getSchedules().stream()
                    .anyMatch(schedule -> !schedule.getScheduleClass().equals(studentDto.getStudentClass())))
                return ErrorUtils.buildError("All schedules must be related to this student", Response.Status.BAD_REQUEST);

            studentRepository.create(toDb(studentDto));
        } catch (Exception e) {
            logger.catching(e);
            return ErrorUtils.buildError("something went wrong" , Response.Status.INTERNAL_SERVER_ERROR);
        }

        return Response.status(Response.Status.CREATED)
                .build();
    }

    public List<StudentDTO> getAll() {
        return studentRepository.getAll().stream()
                .map(this::toRest)
                .collect(Collectors.toList());
    }



    public StudentDTO toRest(Student student) {
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setId(student.getId());
        studentDTO.setAge(student.getAge());
        studentDTO.setStudentClass(student.getStudentClass());
        studentDTO.setName(student.getName());
        studentDTO.setSchedules(student.getSchedules().stream()
                .map(ScheduleController::toRest)
                .collect(Collectors.toList()));
        return studentDTO;
    }

    public static Student toDb(StudentDTO studentDTO) {
        Student student = new Student();
        student.setId(studentDTO.getId());
        student.setName(studentDTO.getName());
        student.setAge(studentDTO.getAge());
        student.setStudentClass(studentDTO.getStudentClass());
        student.setSchedules(studentDTO.getSchedules().stream()
                .map(ScheduleController::toDb)
                .collect(Collectors.toList()));
        return student;
    }
}
