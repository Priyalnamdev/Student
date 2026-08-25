package com.example.student;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stu")
public class StudentController {

    @Autowired
    private StudentRepo repo;

    @PostMapping
    public Student post(@RequestBody Student student){
        return repo.save(student);
    }

    @GetMapping
    public List<Student> getAll(){
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Student getId(@PathVariable int id){
        return repo.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        Student exist = repo.findById(id).orElse(null);
        if(exist != null){
            repo.deleteById(id);
            return "data is deleted";
        }
        return "data is not found";
    }

    @PatchMapping("/{id}")
    public String patch(@PathVariable int id , @RequestBody Student student){
        Student exist = repo.findById(id).orElse(null);
        if(exist != null){
            if(student.getName() != null){
                exist.setName(student.getName());
            }
            if(student.getEmail() != null){
                exist.setName(student.getName());
            }
            repo.save(exist);
            return "data is patched";
        }
        return "data is not found using patch";
    }

    @PutMapping("/{id}")
    public String put(@PathVariable int id , @RequestBody Student student){
        Student exist = repo.findById(id).orElse(null);
        if(exist != null){
            exist.setName(student.getName());
            exist.setEmail(student.getEmail());
            repo.save(exist);
            return "data is patched";
        }
        return "data is not found using put";
    }
}
