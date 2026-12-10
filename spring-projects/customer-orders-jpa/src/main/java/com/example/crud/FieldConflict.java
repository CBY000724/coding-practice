package com.example.crud;


public class FieldConflict extends RuntimeException {
    private final String field;
    public FieldConflict(String field, String message) { super(message); this.field=field; }
    public String getField() { return field; }
}
