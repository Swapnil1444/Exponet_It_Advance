package com.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer>// CrudRepository<Employee,Integer> ,PagingAndSortingRepository<Employee,Integer>
{

	public  List<Employee> findByName(String name);

	public Employee findByEmail(String email);

	
	//select * from Employee where hireDate< "" or hireDate > "";
	@Query("SELECT e FROM Employee e WHERE e.hireDate< :sdate or e.hireDate > :ldate ")
	public List<Employee> getEmployeeByHireDate(@Param("sdate") LocalDate sdate,@Param("ldate") LocalDate ldate);

}




