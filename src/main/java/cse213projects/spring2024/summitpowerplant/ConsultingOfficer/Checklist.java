package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import java.io.Serializable;

public class Checklist implements Serializable {
    private int checklistid;
    private String systemonline;
    private String communicationactive;
    private String checkedon;
    private String backupavailable;

    public Checklist(int checklistid, String systemonline, String communicationactive, String checkedon, String backupavailable) {
        this.checklistid = checklistid;
        this.systemonline = systemonline;
        this.communicationactive = communicationactive;
        this.checkedon = checkedon;
        this.backupavailable = backupavailable;
    }

    public int getChecklistid() {
        return checklistid;
    }

    public void setChecklistid(int checklistid) {
        this.checklistid = checklistid;
    }

    public String getSystemonline() {
        return systemonline;
    }

    public void setSystemonline(String systemonline) {
        this.systemonline = systemonline;
    }

    public String getCommunicationactive() {
        return communicationactive;
    }

    public void setCommunicationactive(String communicationactive) {
        this.communicationactive = communicationactive;
    }

    public String getCheckedon() {
        return checkedon;
    }

    public void setCheckedon(String checkedon) {
        this.checkedon = checkedon;
    }

    public String getBackupavailable() {
        return backupavailable;
    }

    public void setBackupavailable(String backupavailable) {
        this.backupavailable = backupavailable;
    }

    @Override
    public String toString() {
        return "Checklist{" +
                "checklistid=" + checklistid +
                ", systemonline='" + systemonline + '\'' +
                ", communicationactive='" + communicationactive + '\'' +
                ", checkedon='" + checkedon + '\'' +
                ", backupavailable='" + backupavailable + '\'' +
                '}';
    }
}
