package com.upgrade.java8.stream.api.qna;

import lombok.*;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
//@EqualsAndHashCode
public class Employee {
    private int id;
    private String name;
    private String dept;
    private long salary;

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dept='" + dept + '\'' +
                ", salary=" + salary +
                '}'+"\n";
    }
}
