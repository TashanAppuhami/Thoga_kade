package edu.icet.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Item {
    private String itemCode;
    private String itemName;
    private String itemDesc;
    private String itemPrice;
    private String itemCount;

}
