package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String deptName;
    private String deptID;
    private List<Section> sections;

    public Department() {
        this.sections = new ArrayList<>();
    }

    public Department (String deptName, String deptID){
        this.deptName = deptName;
        this.deptID = deptID;
        this.sections = new ArrayList<>();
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
    public List<Section>getSections(){
        return sections;
    }

    public void addSection (Section section){
        sections.add(section);
    }

    @Override
    public String toString() {
        return "Department{" +
                "deptName='" + deptName + '\'' +
                ", deptID='" + deptID + '\'' +
                '}';
    }
}
