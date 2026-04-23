package com.shobhit.CrudApplication2.Repository;

import com.shobhit.CrudApplication2.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee , Integer>
{

}
