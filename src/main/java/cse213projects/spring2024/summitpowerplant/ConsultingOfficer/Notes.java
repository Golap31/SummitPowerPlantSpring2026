package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import java.io.Serializable;
import java.time.LocalDate;

public class Notes implements Serializable {
    private int noteid;
    private String notetext;
    private String createdby;
    private LocalDate createdon;

    public Notes(int noteid, String notetext, String createdby, LocalDate createdon) {
        this.noteid = noteid;
        this.notetext = notetext;
        this.createdby = createdby;
        this.createdon = createdon;
    }

    public int getNoteid() {
        return noteid;
    }

    public void setNoteid(int noteid) {
        this.noteid = noteid;
    }

    public String getNotetext() {
        return notetext;
    }

    public void setNotetext(String notetext) {
        this.notetext = notetext;
    }

    public String getCreatedby() {
        return createdby;
    }

    public void setCreatedby(String createdby) {
        this.createdby = createdby;
    }

    public LocalDate getCreatedon() {
        return createdon;
    }

    public void setCreatedon(LocalDate createdon) {
        this.createdon = createdon;
    }

    @Override
    public String toString() {
        return "Notes{" +
                "noteid=" + noteid +
                ", notetext='" + notetext + '\'' +
                ", createdby='" + createdby + '\'' +
                ", createdon=" + createdon +
                '}';
    }
}
