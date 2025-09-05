package EmployeeManagemetSystem.service.impl;

import EmployeeManagemetSystem.dao.DepartmentDao;
import EmployeeManagemetSystem.model.Department;
import EmployeeManagemetSystem.service.DepartmentService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {

    private static final DepartmentDao departmentDao=new DepartmentDao();
    @Override
    public void addDepartment(Department department) {
       int res= departmentDao.addDepartment(department);

       if(res>0)
       {
           System.out.println("Department Added to the  DB successfully ");
       }
       else {
           System.out.println("Department not added to the DB ");
       }
    }

    @Override
    public void deleteDepartment(Department department) {
        int res=departmentDao.deleteDepartment(department);
        if(res>0)
        {
            System.out.println("Department Deleted From the DB ");
        }
        else
        {
            System.out.println("Department Not Deleted from the DB due to xyz reasons ");
        }
    }

    @Override
    public void searchDepartment(Department department) {
        Department resDepartment=departmentDao.searchDepartmentById(department);

        if(resDepartment!=null)
        {
            System.out.println("We found the department with Id "+ department.getDeptId());
            System.out.println(resDepartment);
        }
        else
        {
            System.out.println("Department Not Found with Id "+ department.getDeptId());

        }
    }

    @Override
    public void getAllDepartments() {
       List<Department> departments= departmentDao.getAllDepartments();
        for (Department department:departments)
        {
            System.out.println(department);
        }
    }

    @Override
    public void getCountOfEmployeesPerDepartment() {
        departmentDao.getEmployeeCountPerDepartment();
    }
}
