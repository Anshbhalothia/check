package com.eschool.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eschool.model.Emp;

public interface EmpRepositry extends JpaRepository<Emp, Integer> {
	Emp findById(int a);
	List<Emp> findByDeptno(int deptno);
	List<Emp> findByEnameContaining(String s);
	
	void deleteById(int empno);

}
