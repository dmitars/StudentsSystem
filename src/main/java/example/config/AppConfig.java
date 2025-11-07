package example.config;

import example.controller.ScheduleController;
import example.controller.StudentController;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;

@ApplicationPath("/api")
public class AppConfig extends ResourceConfig {

    public AppConfig() {
        register(StudentController.class);
        register(ScheduleController.class);
    }
}
