package com.eightfold.transformer.model;

//import lombok.Data;

//@Data
public class Provenance {

    private String field;
    private String source;
    private String method;

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    @Override
    public String toString() {
        return field + " ← " + source;
    }
}