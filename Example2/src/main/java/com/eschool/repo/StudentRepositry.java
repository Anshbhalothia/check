package com.eschool.repo;

import org.springframework.data.repository.CrudRepository;

import com.eschool.model.Student;

public interface StudentRepositry extends CrudRepository<Student, Integer> {
	

}
