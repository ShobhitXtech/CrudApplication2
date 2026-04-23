package com.shobhit.CrudApplication2.Controller;

import com.shobhit.CrudApplication2.Entity.Employee;
import com.shobhit.CrudApplication2.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController
{
    @Autowired
    private EmployeeService service;

    @PostMapping("/add")
    public Employee add(@RequestBody Employee e) {
        return service.save(e);
    }
    @GetMapping("/all")
    public List<Employee> getAll(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Employee get(@PathVariable int id){
        return service.getById(id);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id)
    {
        service.delete(id);
        return "Deleted";
    }

}
