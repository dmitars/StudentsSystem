package example.controller;

import example.dto.ErrorDTO;
import example.dto.ScheduleDTO;
import example.model.Schedule;
import example.repo.ScheduleRepository;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Date;

@Path("/schedules")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ScheduleController {
    private static final Logger logger = LogManager.getLogger();
    private final ScheduleRepository scheduleRepository = new ScheduleRepository();

    @POST
    public Response create(ScheduleDTO schedule) {
        try {
            scheduleRepository.create(toDb(schedule));
        } catch (Exception e) {
            logger.catching(e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(new ErrorDTO("Something went wrong", new Date()))
                    .build();
        }

        return Response.status(Response.Status.CREATED)
                .build();
    }

    public static Schedule toDb(ScheduleDTO dto) {
        Schedule schedule = new Schedule();
        schedule.setScheduleClass(dto.getScheduleClass());
        schedule.setId(dto.getId());
        schedule.setSubject(dto.getSubject());
        schedule.setLessonDate(dto.getDate());
        return schedule;
    }

    public static ScheduleDTO toRest(Schedule schedule) {
        ScheduleDTO scheduleDTO = new ScheduleDTO();
        scheduleDTO.setId(schedule.getId());
        scheduleDTO.setScheduleClass(schedule.getScheduleClass());
        scheduleDTO.setSubject(schedule.getSubject());
        scheduleDTO.setDate(schedule.getLessonDate());
        return scheduleDTO;
    }
}
