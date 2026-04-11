package cse213projects.spring2024.summitpowerplant.PlantManager;

import java.io.Serializable;

public class Instructions implements Serializable {
    private int instructionid;
    private int receiverid;
    private String message;
    private String name;

    public Instructions(int instructionid, int receiverid, String message, String name) {
        this.instructionid = instructionid;
        this.receiverid = receiverid;
        this.message = message;
        this.name = name;
    }

    public int getInstructionid() {
        return instructionid;
    }

    public void setInstructionid(int instructionid) {
        this.instructionid = instructionid;
    }

    public int getReceiverid() {
        return receiverid;
    }

    public void setReceiverid(int receiverid) {
        this.receiverid = receiverid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Instructions{" +
                "instructionid=" + instructionid +
                ", receiverid=" + receiverid +
                ", message='" + message + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
