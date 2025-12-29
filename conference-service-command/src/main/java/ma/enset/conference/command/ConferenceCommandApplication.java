package ma.enset.conference.command;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConferenceCommandApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConferenceCommandApplication.class, args);
    }
}

