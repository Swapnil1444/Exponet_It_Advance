package com.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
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

	
	@Modifying //to use the modify operation enable to Query by defult only select
	@Query("UPDATE Employee e SET "
			+ "e.age = :upAge WHERE e.id= :id")
	public int updateEmployeeAgeById(@Param("upAge") int age ,@Param("id") int id);
	
	
	//select * from employee where salary between 20000 and 60000;
	@Query(value =  "select * from employee where salary between :min and :max" ,nativeQuery = true)
	public List<Employee> getEmpBySalary(@Param("min") double min ,@Param("max") double max);
	
	
//	select * from employee where name like's%';
	@Query("SELECT e FROM Employee e WHERE e.name LIKE :name%")
	public List<Employee> searchEmpByName(@Param ("name") String name);
	
	public boolean existsByName(String name);
	public boolean existsByEmail(String email);
	public boolean existsByPhone(String phone);
	
	//SELECT * FROM Employee WHERE email= "SwapnilSupekar9309@gmail.com" and password= "Swapnil@9309";
	@Query("SELECT e FROM Employee e WHERE e.email= :uEmail AND e.password= :uPassword ")
	public Employee loginByEmailAndPassword(@Param("uEmail") String email, @Param("uPassword") String password);
}




