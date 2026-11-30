package com.example.taskmanager.config;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(TaskRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Task("Configurer le pipeline CI/CD", "GitHub Actions", TaskStatus.DONE));
                repository.save(new Task("Analyser le code avec SonarCloud", "Quality Gate bloquante", TaskStatus.IN_PROGRESS));
                repository.save(new Task("Scanner l'application avec OWASP ZAP", "Analyse DAST", TaskStatus.TODO));
            }
        };
    }
}
