package com.example.demotestapp.controller;

import com.example.demotestapp.model.StudentModel;
import com.example.demotestapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentRepository studentrepo;



    @Value("${spring.data.mongodb.uri}")
    private String uri;

    @GetMapping("/mongo")
    public String mongo()
    {
        return uri;
    }


    @GetMapping("/")
    public String Test()
    {
        return "This a test API";

    }

    @GetMapping("/health")
    public String Sample()
    {
        return "This is my first API pgm";
    }

    @PostMapping("/Add")
    public Map<String,Object> AddStudent(@RequestBody StudentModel student)
    {
        System.out.println(student.getName());
        System.out.println(student);
        StudentModel saveStudent=studentrepo.save(student);
        Map<String,Object> response=new HashMap<>();
        response.put("Status","Success");
        response.put("data",saveStudent);
        return response;

    }

@GetMapping("/viewall")
    public List<StudentModel> ViewAll()

{
    return studentrepo.findAll();
}

@PostMapping("/search")
    public List<StudentModel> SearchAll(@RequestBody StudentModel student)
{
    return studentrepo.findByAdmno(student.getAdmno());

}

@PostMapping("/delete")
    public Map<String,Object> DeleteStudent(@RequestBody StudentModel student)
{
 Map<String,Object> response=new HashMap<>();
 String id=student.getId();
 if(studentrepo.existsById(id))
 {
     studentrepo.deleteById(id);
     response.put("status","Deleted Successfully");
     return response;
 }
 else {
     response.put("status","Not Found");
     return response;

 }

}

@PostMapping("/login")
    public Map<String,Object> StudentLogin(@RequestBody StudentModel student)
{
    Map<String,Object> response=new HashMap<>();//To get json data
    String Admno=student.getAdmno();
    String password=student.getPassword();
    StudentModel model=studentrepo.findByAdmnoAndPassword(Admno,password);
    if(model!=null)
    {
        response.put("Status","Success");
        return response;
    }
    else {
        response.put("Status","Failed");
        return response;
    }
}

}
