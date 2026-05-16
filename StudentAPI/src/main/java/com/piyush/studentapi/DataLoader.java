package com.piyush.studentapi;

import com.piyush.studentapi.model.Student;
import com.piyush.studentapi.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * DataLoader - Inserts sample students on app startup
 * So you can test API immediately without manual POST requests
 */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadSampleData(StudentRepository repository) {
        return args -> {
            repository.save(new Student("Akula Piyush Datta",  "piyush@example.com",   "AI & Data Science", 2, 8.5));
            repository.save(new Student("Ravi Kumar",           "ravi@example.com",     "CSE",               4, 7.8));
            repository.save(new Student("Sneha Reddy",          "sneha@example.com",    "ECE",               3, 9.1));
            repository.save(new Student("Arjun Mehta",          "arjun@example.com",    "CSE",               6, 6.5));
            repository.save(new Student("Priya Singh",          "priya@example.com",    "AI & Data Science", 2, 8.9));
            repository.save(new Student("Mohammed Aslam",       "aslam@example.com",    "IT",                5, 7.2));

            System.out.println("✅ Sample data loaded: 6 students added to database.");
        };
    }
}
