package edu.tutorial;

import edu.tutorial.entity.Tutorial;
import edu.tutorial.repository.TutorialRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
@AllArgsConstructor
public class TutorialManagementBackendApplication implements CommandLineRunner {
    private final TutorialRepository tutorialRepository;
    public static void main(String[] args) {
        SpringApplication.run(TutorialManagementBackendApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        List<Tutorial> tutorials =List.of(

                Tutorial.builder().title("java").description("core java").published(true).build(),
                Tutorial.builder().title("spring boot").description("spring boot JPA").published(true).build(),
                Tutorial.builder().title("python").description("advanced python").published(false).build(),
                Tutorial.builder().title("sql").description("SQL ddl dml tcs").published(false).build()
                );
        tutorialRepository.saveAll(tutorials);
        IO.println("-----------------all saved---------------------------");

    }
}
