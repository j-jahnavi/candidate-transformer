package com.eightfold.transformer.model;

//import lombok.Data;

//@Data
public class Education {

    private String degree;
    private String institution;

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    @Override
    public String toString() {
        return degree + " (" + institution + ")";
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }
}