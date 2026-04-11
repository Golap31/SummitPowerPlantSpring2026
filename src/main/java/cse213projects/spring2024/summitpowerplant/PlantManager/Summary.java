package cse213projects.spring2024.summitpowerplant.PlantManager;

import java.io.Serializable;
import java.time.LocalDate;

public class Summary implements Serializable {
    private int summaryid;
    private double totalgeneration;
    private String remarks;
    private LocalDate reportdate;

    public Summary(int summaryid, double totalgeneration, String remarks, LocalDate reportdate) {
        this.summaryid = summaryid;
        this.totalgeneration = totalgeneration;
        this.remarks = remarks;
        this.reportdate = reportdate;
    }

    public int getSummaryid() {
        return summaryid;
    }

    public void setSummaryid(int summaryid) {
        this.summaryid = summaryid;
    }

    public double getTotalgeneration() {
        return totalgeneration;
    }

    public void setTotalgeneration(double totalgeneration) {
        this.totalgeneration = totalgeneration;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDate getReportdate() {
        return reportdate;
    }

    public void setReportdate(LocalDate reportdate) {
        this.reportdate = reportdate;
    }

    @Override
    public String toString() {
        return "Summary{" +
                "summaryid=" + summaryid +
                ", totalgeneration=" + totalgeneration +
                ", remarks='" + remarks + '\'' +
                ", reportdate=" + reportdate +
                '}';
    }
}
