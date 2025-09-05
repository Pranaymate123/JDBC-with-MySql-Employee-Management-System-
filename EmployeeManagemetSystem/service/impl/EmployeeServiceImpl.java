package EmployeeManagemetSystem.service.impl;

import EmployeeManagemetSystem.dao.EmployeeDao;
import EmployeeManagemetSystem.model.Employee;
import EmployeeManagemetSystem.service.EmployeeService;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {

    EmployeeDao employeeDao=new EmployeeDao();
    @Override
    public void addEmployee(Employee employee) {
        int res=employeeDao.addEmployee(employee);
        if(res>0)
        {
            System.out.println("Employee Added to the DB SuccessFully ");
        }
        else {
            System.out.println("Employee Not added to the DB ");
        }
    }

    @Override
    public void deleteEmployee(Employee employee) {
        int res=employeeDao.deleteEmployee(employee);

        if(res>0)
        {
            System.out.println("Employee is  Deleted From The Database SuccessFully ");
        }
        else {
            System.out.println("Employee is Not Deleted From the Database ");
        }
    }

    @Override
    public void getAllEmployee() {
        List<Employee> employees=employeeDao.getAllEmployee();

        for(Employee employee:employees)
        {
            System.out.println(employee);
        }
    }

    @Override
    public void updateEmployee(Employee employee) {
        int res=employeeDao.updateEmployee(employee);
        if(res>0)
        {
            System.out.println("Employee Details Updated Successfully ");
        }
        else {
            System.out.println("Failed !! To Update the Employee Details ");
        }
    }

    @Override
    public void searchEmployeeById(Employee employee) {
        Employee resEmployee=employeeDao.searchEmployeeById(employee);

        if (resEmployee!=null)
        {
            System.out.println("We found the Employee With ID "+ employee.getEmpId());
            System.out.println(resEmployee);
        }
        else {
            System.out.println("We cant find the employee with Id "+ employee.getEmpId()
            );
        }
    }

    @Override
    public void getAllEmployeeByDepartmentName(String deptName) {
        List<Employee> employees=employeeDao.getEmployeesInGivenDepartment(deptName);

        for(Employee employee:employees)
        {
            System.out.println(employee);
        }
    }
}
