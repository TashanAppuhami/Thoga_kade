package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Customer {
    private String custID;
    private String title;
    private String customerName;
    private String DOB;
    private Double salary;
    private String address;
    private String city;
    private String province;
    private String postalCode;
}
