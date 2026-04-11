package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import java.io.Serializable;
import java.time.LocalDate;

public class Shifts implements Serializable {
    private int summaryid;
    private String issuesfaced;
    private String unitobservations;
    private String remarks;
    private LocalDate submittedon;

    public Shifts(int summaryid, String issuesfaced, String unitobservations, String remarks, LocalDate submittedon) {
        this.summaryid = summaryid;
        this.issuesfaced = issuesfaced;
        this.unitobservations = unitobservations;
        this.remarks = remarks;
        this.submittedon = submittedon;
    }

    public int getSummaryid() {
        return summaryid;
    }

    public void setSummaryid(int summaryid) {
        this.summaryid = summaryid;
    }

    public String getIssuesfaced() {
        return issuesfaced;
    }

    public void setIssuesfaced(String issuesfaced) {
        this.issuesfaced = issuesfaced;
    }

    public String getUnitobservations() {
        return unitobservations;
    }

    public void setUnitobservations(String unitobservations) {
        this.unitobservations = unitobservations;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDate getSubmittedon() {
        return submittedon;
    }

    public void setSubmittedon(LocalDate submittedon) {
        this.submittedon = submittedon;
    }

    @Override
    public String toString() {
        return "Shifts{" +
                "summaryid=" + summaryid +
                ", issuesfaced='" + issuesfaced + '\'' +
                ", unitobservations='" + unitobservations + '\'' +
                ", remarks='" + remarks + '\'' +
                ", submittedon=" + submittedon +
                '}';
    }
}
