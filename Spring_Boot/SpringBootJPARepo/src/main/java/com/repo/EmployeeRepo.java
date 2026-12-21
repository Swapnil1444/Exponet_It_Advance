package com.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.entity.Employee;

@Repository
public interface EmployeeRepo extends CrudRepository<Employee,Integer> ,PagingAndSortingRepository<Employee,Integer> {

}
