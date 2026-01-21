package com.sakib.caffeine.repository;

import com.sakib.caffeine.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
}
