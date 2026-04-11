package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import java.io.Serializable;
import java.time.LocalDate;

public class Units implements Serializable {
    private int unitid;
    private String unitname;
    private String status;
    private LocalDate lastupdated;

    public Units(int unitid, String unitname, String status, LocalDate lastupdated) {
        this.unitid = unitid;
        this.unitname = unitname;
        this.status = status;
        this.lastupdated = lastupdated;
    }

    public int getUnitid() {
        return unitid;
    }

    public void setUnitid(int unitid) {
        this.unitid = unitid;
    }

    public String getUnitname() {
        return unitname;
    }

    public void setUnitname(String unitname) {
        this.unitname = unitname;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getLastupdated() {
        return lastupdated;
    }

    public void setLastupdated(LocalDate lastupdated) {
        this.lastupdated = lastupdated;
    }

    @Override
    public String toString() {
        return "Units{" +
                "unitid=" + unitid +
                ", unitname='" + unitname + '\'' +
                ", status='" + status + '\'' +
                ", lastupdated=" + lastupdated +
                '}';
    }
}
