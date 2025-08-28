package com.eschool.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.eschool.model.Dept;
import com.eschool.model.Emp;
import com.eschool.model.Student;
import com.eschool.repo.EmpRepositry;
import com.eschool.repo.StudentRepositry;

@RestController
public class MyController {
	
	
	@Autowired
	StudentRepositry repo;
	@Autowired
	EmpRepositry erepo;
	@Autowired
	Dept dept;
	
	@PostMapping(value="/save")
	public HashMap<String,String> Save(@RequestBody Student student) {
		HashMap<String,String> map=new HashMap<>();
		repo.save(student);
		
		map.put("rno",""+student.getRno());
		map.put("name",student.getName());
		map.put("message","data saved");
		System.out.println(student.getName());
		System.out.println(student.getRno());
		return map;
		
	}
	@GetMapping(value="/disp")
	public String Disp(){
		
		Emp emp=(Emp)erepo.findById(114);
		List<Emp> l=erepo.findByEnameContaining("Ga");
		for(Emp e:l)
			System.out.println(e);
		erepo.deleteById(101);
//		System.out.println(emp);
		return "true";
	}
	@GetMapping(value="/dept")
	public String Dept() {
		dept.input(10,"Ansh");
		System.out.println(dept.getDname());
		System.out.println(dept.getDptno());
		return "this is check";
	}
	

}
