package com.projectphoenix.employee.controller;


import com.projectphoenix.employee.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class EmployeeController {
   @GetMapping("/employees")
    public List<Employee>getEmployees(){
       Employee emp1= new Employee(101,"Sanjana","Software","Sanjana@google.com",100000);
       Employee emp2= new Employee(102,"Indra","Hardware","Indra@google.com",120000);
      Employee emp3= new Employee(103,"Ram","Hardware","ram@google.com",120000);
   return Arrays.asList(emp1,emp2);
   }


}
