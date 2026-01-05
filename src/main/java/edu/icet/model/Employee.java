package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Employee {
    String employeeID;
    String employeeName;
    String employeeNIC;
    String employeeAddress;
    String employeePhone;
    String employeeDOB;
    String employeePosition;
    String employeeJoinedDate;
    String employeeSalary;
    String employeeStatus;
}
