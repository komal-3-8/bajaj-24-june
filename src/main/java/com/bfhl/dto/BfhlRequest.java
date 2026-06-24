
package com.bfhl.dto;
import java.util.List;

public class BfhlRequest {

    private List<String> data;

    // Default constructor (no args)
    public BfhlRequest() {}

    // Constructor that accepts List<String>
    public BfhlRequest(List<String> data) {
        this.data = data;
    }

    // Getter and Setter
    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}