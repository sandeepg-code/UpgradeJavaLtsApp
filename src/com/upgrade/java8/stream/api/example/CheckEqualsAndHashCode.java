package com.upgrade.java8.stream.api.example;

import java.util.List;
import java.util.Map;

public class CheckEqualsAndHashCode {

    public static void main(String[] args) {
        CheckEqualsAndHashCode checkObj = new CheckEqualsAndHashCode();
        //checkObj.compareEmployeeObject(Database.getEmployees());
        checkObj.compareEmployeeObjectsUsingMap(Database.getEmployeesDataMap());
    }

    public void compareEmployeeObject(List<Employee> emps) {
        System.out.println("In compareEmployeeObject()");
        Employee testEmp = new Employee(256, "Pravin", "POLITICAL", 1200001);
        for (Employee e:emps) {
            String empData = e.toString() + " with " + testEmp.toString();
            if (testEmp.equals(e)) {
                System.out.print("Employee Matched! ==> ");
                System.out.println(empData);
                break;
            }

            if (testEmp.getName().equalsIgnoreCase(e.getName())) {
                System.out.print("Employee Name matched! ==> ");
                System.out.println(empData);
                break;
            }
        }
    }

    public void compareEmployeeObjectsUsingMap(Map<Employee,String> eMap) {
        System.out.println("In compareEmployeeObjectsUsingMap()");
        System.out.println(eMap);
        Employee testEmp = new Employee(256, "Pravin", "POLITICAL", 1200001);
        for (Map.Entry e : eMap.entrySet()) {
            System.out.println( (e.getKey() == testEmp) + " OR " + (e.getKey().equals(testEmp)) + " ==> " + e.getKey().toString() + " ** " + testEmp.toString() );
        }
        System.out.println("---------------------------");
        for (Map.Entry e: eMap.entrySet()) {
            if (e.getValue().equals(testEmp.getName())) {
                System.out.println("Emp Name Matched!! ==> " + e.toString() + " ** " + testEmp.toString());
                break;
            }
        }
    }
}
