package com.sakib.caffeine.service;

import com.sakib.caffeine.model.Student;
import com.sakib.caffeine.repository.StudentRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public boolean addNewStudent(Student student){
        if(student == null){
            return false;
        }
        studentRepository.save(student);
        return true;
    }

    @CacheEvict(cacheNames = "students" , key = "#student.id")
    public  boolean updateStudent(Student student){

        if(studentRepository.existsById(student.getId())){
           return addNewStudent(student);
        }
        return false;
    }


    @CacheEvict(cacheNames = "students" , key = "#id")
    public  boolean deleteStudent(String id){

        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return true;
        }

        return false;

    }



    @Cacheable(cacheNames = "students" , key = "#id")
    public  Student getStudentByIdCached(String id){
        return studentRepository.findById(id).orElse(null);
    }


    public Student getStudentByIdNoCached(String id){
        return studentRepository.findById(id).orElse(null);
    }

}
