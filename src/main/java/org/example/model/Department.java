package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String deptName;
    private String deptID;

    public Department() {
    }

    public Department (String deptName, String deptID){
        this.deptName = deptName;
        this.deptID = deptID;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptID() {
        return deptID;
    }

    public void setDeptID(String deptID) {
        this.deptID = deptID;
    }

    @Override
    public String toString() {
        return "Department{" +
                "deptName='" + deptName + '\'' +
                ", deptID='" + deptID + '\'' +
                '}';
    }
}
