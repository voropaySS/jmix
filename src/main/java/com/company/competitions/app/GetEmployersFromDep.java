package com.company.competitions.app;

import com.company.competitions.entity.Employee;
import io.jmix.core.DataManager;
import org.springframework.stereotype.Component;

import java.util.List;


@Component("comp_GetEmployersFromDep")
public class GetEmployersFromDep {
    public GetEmployersFromDep(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    private final DataManager dataManager;

    public List<Employee> employers(String dep) {

        List<Employee> resultList = dataManager.load(Employee.class).query("select e from comp_Employee e " +
                "where e.department = :dep").parameter("dep", dep).list();

        return resultList;
    }
    public Employee newObject(String lastName, String shortName, String department) {
        Employee employee = dataManager.create(Employee.class);
        employee.setLongName(lastName);
        employee.setShortName(shortName);
        employee.setDepartment(department);
        dataManager.save(employee);
        return employee;
    }
}