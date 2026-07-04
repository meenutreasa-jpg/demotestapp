package com.example.demotestapp.repository;

import com.example.demotestapp.model.StudentModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface StudentRepository extends MongoRepository<StudentModel,String> {

List<StudentModel>  findByAdmno(String Admno);


StudentModel findByAdmnoAndPassword(String Admno,String password);

}
