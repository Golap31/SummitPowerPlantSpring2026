package cse213projects.spring2024.summitpowerplant.ConsultingOfficer;

import java.io.Serializable;

public class Readings implements Serializable {
    private int readingid;
    private int unitid;
    private double generatedpower;

    public Readings(int readingid, int unitid, double generatedpower) {
        this.readingid = readingid;
        this.unitid = unitid;
        this.generatedpower = generatedpower;
    }

    public int getReadingid() {
        return readingid;
    }

    public void setReadingid(int readingid) {
        this.readingid = readingid;
    }

    public int getUnitid() {
        return unitid;
    }

    public void setUnitid(int unitid) {
        this.unitid = unitid;
    }

    public double getGeneratedpower() {
        return generatedpower;
    }

    public void setGeneratedpower(double generatedpower) {
        this.generatedpower = generatedpower;
    }

    @Override
    public String toString() {
        return "Readings{" +
                "readingid=" + readingid +
                ", unitid=" + unitid +
                ", generatedpower=" + generatedpower +
                '}';
    }
}
