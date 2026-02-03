package com.priynshuchouhn.springboot.learn_jpa_and_hibernate.course;

import com.priynshuchouhn.springboot.learn_jpa_and_hibernate.course.Course;
import com.priynshuchouhn.springboot.learn_jpa_and_hibernate.course.jdbc.CourseJDBCRepository;
import com.priynshuchouhn.springboot.learn_jpa_and_hibernate.course.jpa.CourseJPARepository;
import com.priynshuchouhn.springboot.learn_jpa_and_hibernate.course.springDataJPA.CourseSpringDataJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseCommandLineRunner implements CommandLineRunner {
//    @Autowired
//    private CourseJDBCRepository repository;
//    @Autowired
//    private CourseJPARepository repository;
    @Autowired
    private CourseSpringDataJpaRepository repository;
    @Override
    public void run(String... args) throws Exception {
//        repository.insert(new Course(1, "Learn Aws", "Priyanshu Chouhan"));
//        repository.insert(new Course(2, "Learn DSA", "Priyanshu Chouhan"));
//        repository.insert(new Course(3, "Learn System Design", "Priyanshu Chouhan"));
        repository.save(new Course(1, "Learn Aws", "Priyanshu Chouhan"));
        repository.save(new Course(2, "Learn DSA", "Priyanshu Chouhan"));
        repository.save(new Course(3, "Learn System Design", "Priyanshu Chouhan"));


        repository.deleteById(1L);

        System.out.println("Course with id: " + repository.findById(3L));
        System.out.println("Course with id: " + repository.findById(2L));

        System.out.println("Course with id: " + repository.findByAuthor("Priyanshu Chouhan"));
        System.out.println("Course with id: " + repository.findByAuthor(""));

        System.out.println("Course with id: " + repository.findByName("Learn DSA"));
    }
}
