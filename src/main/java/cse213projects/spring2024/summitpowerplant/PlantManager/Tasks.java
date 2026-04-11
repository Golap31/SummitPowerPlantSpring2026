package cse213projects.spring2024.summitpowerplant.PlantManager;

import java.io.Serializable;
import java.time.LocalDate;

public class Tasks implements Serializable {
    private int assignmentid;
    private int employeeid;
    private String employeename;
    private String tasktitle;
    private String remarks;
    private LocalDate assigned;

    public Tasks(int assignmentid, int employeeid, String employeename, String tasktitle, String remarks, LocalDate assigned) {
        this.assignmentid = assignmentid;
        this.employeeid = employeeid;
        this.employeename = employeename;
        this.tasktitle = tasktitle;
        this.remarks = remarks;
        this.assigned = assigned;
    }

    public int getAssignmentid() {
        return assignmentid;
    }

    public void setAssignmentid(int assignmentid) {
        this.assignmentid = assignmentid;
    }

    public int getEmployeeid() {
        return employeeid;
    }

    public void setEmployeeid(int employeeid) {
        this.employeeid = employeeid;
    }

    public String getEmployeename() {
        return employeename;
    }

    public void setEmployeename(String employeename) {
        this.employeename = employeename;
    }

    public String getTasktitle() {
        return tasktitle;
    }

    public void setTasktitle(String tasktitle) {
        this.tasktitle = tasktitle;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDate getAssigned() {
        return assigned;
    }

    public void setAssigned(LocalDate assigned) {
        this.assigned = assigned;
    }

    @Override
    public String toString() {
        return "Tasks{" +
                "assignmentid=" + assignmentid +
                ", employeeid=" + employeeid +
                ", employeename='" + employeename + '\'' +
                ", tasktitle='" + tasktitle + '\'' +
                ", remarks='" + remarks + '\'' +
                ", assigned=" + assigned +
                '}';
    }
}
