package cse213projects.spring2024.summitpowerplant.PlantManager;

import java.io.Serializable;
import java.time.LocalDate;

public class Reports implements Serializable {
    private int reportid;
    private int unitid;
    private String severity;
    private String description;
    private LocalDate reportdate;

    public Reports(int reportid, int unitid, String severity, String description, LocalDate reportdate) {
        this.reportid = reportid;
        this.unitid = unitid;
        this.severity = severity;
        this.description = description;
        this.reportdate = reportdate;
    }

    public int getReportid() {
        return reportid;
    }

    public void setReportid(int reportid) {
        this.reportid = reportid;
    }

    public int getUnitid() {
        return unitid;
    }

    public void setUnitid(int unitid) {
        this.unitid = unitid;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getReportdate() {
        return reportdate;
    }

    public void setReportdate(LocalDate reportdate) {
        this.reportdate = reportdate;
    }

    @Override
    public String toString() {
        return "Reports{" +
                "reportid=" + reportid +
                ", unitid=" + unitid +
                ", severity='" + severity + '\'' +
                ", description='" + description + '\'' +
                ", reportdate=" + reportdate +
                '}';
    }
}
