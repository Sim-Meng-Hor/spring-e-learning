package com.menghor.springelearning;

import com.menghor.springelearning.features.course.Course;
import com.menghor.springelearning.features.course.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.List;

@SpringBootApplication
@EnableJpaAuditing
@RequiredArgsConstructor
public class SpringELearningApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SpringELearningApplication.class, args);
    }

    private CourseRepository courseRepository;
    @Override
    public void run(String... args) throws Exception {
        List<Course> courses = courseRepository.allCourses();
        Course course = courseRepository.byId(2);

        IO.print(course.getTitle());
    }
}
