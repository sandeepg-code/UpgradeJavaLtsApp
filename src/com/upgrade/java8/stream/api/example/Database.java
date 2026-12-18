package com.upgrade.java8.stream.api.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Database {

    public static List<Employee> getEmployees() {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(176, "Roshan", "IT", 600000));
        list.add(new Employee(388, "Bikash", "CIVIL", 900000));
        list.add(new Employee(470, "Bimal", "DEFENCE", 500000));
        list.add(new Employee(624, "Sourav", "CORE", 400000));
        list.add(new Employee(255, "Pravin", "SOCIAL", 1200000));
        return list;
    }

    public static Map<Employee, String> getEmployeesDataMap() {
        Map<Employee,String> empMap = new LinkedHashMap<>();
        empMap.put(new Employee(176, "Roshan", "IT", 600000),"Roshan");
        empMap.put(new Employee(388, "Bikash", "CIVIL", 900000),"Bikash");
        empMap.put(new Employee(470, "Bimal", "DEFENCE", 500000),"Bimal");
        empMap.put(new Employee(624, "Sourav", "CORE", 400000),"Sourav");
        empMap.put(new Employee(255, "Pravin", "SOCIAL", 1200000),"Pravin");
        return empMap;
    }
}
