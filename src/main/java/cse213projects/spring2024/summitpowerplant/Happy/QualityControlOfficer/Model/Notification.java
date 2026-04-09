package cse213projects.spring2024.summitpowerplant.Happy.QualityControlOfficer.Model;

import java.time.LocalDate;

public class Notification {
    private String receiverId;
    private String itemId;
    private String subject;
    private String message;
    private LocalDate date;

    public Notification(String receiverId, String itemId, String subject, String message, LocalDate date) {
        this.receiverId = receiverId;
        this.itemId = itemId;
        this.subject = subject;
        this.message = message;
        this.date = date;
    }

    public String getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(String receiverId) {
        this.receiverId = receiverId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}