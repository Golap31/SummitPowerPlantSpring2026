package cse213projects.spring2024.summitpowerplant.PlantManager;

import java.io.Serializable;

public class Requests implements Serializable {
    private int employeeid;
    private int requestid;
    private String employeename;
    private String leavetype;
    private String status;

    public Requests(int employeeid, int requestid, String employeename, String leavetype, String status) {
        this.employeeid = employeeid;
        this.requestid = requestid;
        this.employeename = employeename;
        this.leavetype = leavetype;
        this.status = status;
    }

    public int getEmployeeid() {
        return employeeid;
    }

    public void setEmployeeid(int employeeid) {
        this.employeeid = employeeid;
    }

    public int getRequestid() {
        return requestid;
    }

    public void setRequestid(int requestid) {
        this.requestid = requestid;
    }

    public String getEmployeename() {
        return employeename;
    }

    public void setEmployeename(String employeename) {
        this.employeename = employeename;
    }

    public String getLeavetype() {
        return leavetype;
    }

    public void setLeavetype(String leavetype) {
        this.leavetype = leavetype;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Requests{" +
                "employeeid=" + employeeid +
                ", requestid=" + requestid +
                ", employeename='" + employeename + '\'' +
                ", leavetype='" + leavetype + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
