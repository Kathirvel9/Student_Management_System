package com.example.studentManagement.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentManagement.model.Student;
import com.example.studentManagement.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> listAll() {
        return repository.findAll();
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public Student get(Long id) {
        return repository.findById(id).orElse(null);
    }

	public void delete(Long id) {
		// TODO Auto-generated method stub
if(repository.existsById(id)) {
throw new RuntimeException("Doctor not found with id"+id);
}
repository.deleteById(id);
}


}