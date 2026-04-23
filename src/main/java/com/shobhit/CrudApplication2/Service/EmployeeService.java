package com.shobhit.CrudApplication2.Service;

import com.shobhit.CrudApplication2.Entity.Employee;
import com.shobhit.CrudApplication2.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService
{
    @Autowired
    private EmployeeRepo repo;

    public Employee save(Employee e)
    {
        return repo.save(e);
    }

    public List<Employee> getAll()
    {
        return repo.findAll();
    }

    public Employee getById(int id) {
        return repo.findById(id).orElse(null);
    }
    public void delete(int id)
    {
        repo.deleteById(id);
    }
}
