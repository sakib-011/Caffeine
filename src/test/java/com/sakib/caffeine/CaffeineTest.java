package com.sakib.caffeine;

import com.sakib.caffeine.model.Student;
import com.sakib.caffeine.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.time.LocalTime;

@SpringBootTest
public class CaffeineTest {

    @Autowired
    private StudentService studentService;

    @Test
    public void addNewStudentTest(){


        Student student = new Student();
        student.setId("123");
        student.setName("Sakib");
        student.setBatch(64);
        student.setDepartment("CSE");
        student.setCgpa(3.75);

        if(studentService.addNewStudent(student)){
            System.out.println("Add new Student Successfully");
        }

    }


    @Test
    public void getStudentByIdCached(){
        String studentId = "123";

        LocalTime startTime = LocalTime.now();
        Student student = studentService.getStudentByIdCached(studentId);
        LocalTime endTime = LocalTime.now();

        long timeTaken = Duration.between(startTime ,endTime).toMillis();

        System.out.println("The Cached method taken time : " + timeTaken + " ms");
    }

    @Test
    public void getStudentByIdNoCached(){
        String studentId = "123";

        LocalTime startTime = LocalTime.now();
        Student student = studentService.getStudentByIdNoCached(studentId);
        LocalTime endTime = LocalTime.now();

        long timeTaken = Duration.between(startTime ,endTime).toMillis();

        System.out.println("The No Cached method taken time : " + timeTaken + " ms");
    }

    @Test
    public void getStudentByIdCached2(){
        String studentId = "123";

        LocalTime startTime = LocalTime.now();
        Student student = studentService.getStudentByIdCached(studentId);
        LocalTime endTime = LocalTime.now();

        long timeTaken = Duration.between(startTime ,endTime).toMillis();

        System.out.println("The Cached method taken time : " + timeTaken + " ms");
    }

    @Test
    public void deleteStudent(){
        String studentId = "123";

        if(studentService.deleteStudent(studentId)){
            System.out.println("delete Successfully");
            System.out.println("Now called first add again student and call cached and then second no cached method");
            addNewStudentTest();
            getStudentByIdCached();
            getStudentByIdNoCached();
            getStudentByIdCached2();
        }

    }

}
