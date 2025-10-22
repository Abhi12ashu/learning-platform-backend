package com.learnhub.config;

import com.learnhub.entity.Course;
import com.learnhub.entity.Category;
import com.learnhub.entity.User;
import com.learnhub.repository.CourseRepository;
import com.learnhub.repository.CategoryRepository;
import com.learnhub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (courseRepository.count() == 0) {
            System.out.println("🔄 Initializing sample data...");
            createSampleData();
            System.out.println("✅ Sample data initialized successfully!");
        }
    }
    
    private void createSampleData() {
        // Create categories
        Category webDev = new Category();
        webDev.setName("Web Development");
        webDev.setDescription("Learn web development technologies");
        categoryRepository.save(webDev);

        Category dataScience = new Category();
        dataScience.setName("Data Science");
        dataScience.setDescription("Data analysis and machine learning");
        categoryRepository.save(dataScience);

        // Create instructor
        User instructor = new User();
        instructor.setUsername("instructor_john");
        instructor.setEmail("john@learnhub.com");
        instructor.setPassword("password123");
        instructor.setFirstName("John");
        instructor.setLastName("Doe");
        instructor.setRole(User.Role.INSTRUCTOR);
        userRepository.save(instructor);

        // Create sample courses
        Course course1 = new Course();
        course1.setTitle("React for Beginners");
        course1.setDescription("Learn React from scratch with hands-on projects");
        course1.setCategory(webDev);
        course1.setInstructor(instructor);
        course1.setDifficulty(Course.Difficulty.BEGINNER);
        course1.setDurationHours(12);
        course1.setPrice(new BigDecimal("49.99"));
        course1.setRating(new BigDecimal("4.5"));
        course1.setEnrolledCount(150);
        course1.setIsPublished(true);
        courseRepository.save(course1);

        Course course2 = new Course();
        course2.setTitle("Python Data Analysis");
        course2.setDescription("Data analysis with Pandas, NumPy and Matplotlib");
        course2.setCategory(dataScience);
        course2.setInstructor(instructor);
        course2.setDifficulty(Course.Difficulty.INTERMEDIATE);
        course2.setDurationHours(15);
        course2.setPrice(new BigDecimal("59.99"));
        course2.setRating(new BigDecimal("4.6"));
        course2.setEnrolledCount(203);
        course2.setIsPublished(true);
        courseRepository.save(course2);

        Course course3 = new Course();
        course3.setTitle("Advanced Spring Boot");
        course3.setDescription("Master Spring Boot with microservices and security");
        course3.setCategory(webDev);
        course3.setInstructor(instructor);
        course3.setDifficulty(Course.Difficulty.ADVANCED);
        course3.setDurationHours(20);
        course3.setPrice(new BigDecimal("79.99"));
        course3.setRating(new BigDecimal("4.8"));
        course3.setEnrolledCount(89);
        course3.setIsPublished(true);
        courseRepository.save(course3);

        System.out.println("📚 Created 3 sample courses");
    }
}