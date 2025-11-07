package example.controller;

import example.dto.StudentDTO;
import example.model.Student;
import example.repo.StudentRepository;
import example.service.StudentService;
import example.utils.ErrorUtils;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

@Path("/students")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class StudentController {
    private static final Logger logger = LogManager.getLogger();
    private final StudentRepository studentRepository = new StudentRepository();
    private final StudentService studentService = new StudentService();

    @POST
    public Response create(StudentDTO studentDto) {
        return studentService.create(studentDto);
    }

    @GET
    public Response getAll() {
        try {
            return Response.ok(studentService.getAll()).build();
        } catch (Exception e) {
            logger.catching(e);
            return ErrorUtils.buildError("something went wrong" , Response.Status.INTERNAL_SERVER_ERROR);
        }
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {
        try {
            Optional<Student> byId = studentRepository.getById(id);
            return byId.map(student -> Response.ok(studentService.toRest(student)).build())
                    .orElse(ErrorUtils.buildError("Student for id " + id +" not found", Response.Status.BAD_REQUEST));
        } catch (Exception e) {
            logger.catching(e);
            return ErrorUtils.buildError("something went wrong" , Response.Status.INTERNAL_SERVER_ERROR);
        }
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, StudentDTO studentDTO) {
        try {
            Optional<Student> byId = studentRepository.getById(id);
            if(!byId.isPresent())
                return ErrorUtils.buildError("Student for id " + id +" not found", Response.Status.BAD_REQUEST);

            if(studentDTO.getSchedules().stream()
                    .anyMatch(schedule -> !schedule.getScheduleClass().equals(studentDTO.getStudentClass())))
                return ErrorUtils.buildError("All schedules must be related to this student", Response.Status.BAD_REQUEST);

            Student studentToUpdate = studentService.toDb(studentDTO);
            studentDTO.setId(id);
            studentRepository.update(studentToUpdate);

            return Response.status(Response.Status.NO_CONTENT).build();
        } catch (Exception e) {
            logger.catching(e);
            return ErrorUtils.buildError("something went wrong" , Response.Status.INTERNAL_SERVER_ERROR);
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int id) {
        try {
            Optional<Student> byId = studentRepository.getById(id);
            if(!byId.isPresent())
                return ErrorUtils.buildError("Student for id " + id +" not found", Response.Status.BAD_REQUEST);

            studentRepository.delete(byId.get());
            return Response.status(Response.Status.NO_CONTENT).build();
        } catch (Exception e) {
            logger.catching(e);
            return ErrorUtils.buildError("something went wrong" , Response.Status.INTERNAL_SERVER_ERROR);
        }
    }

}
