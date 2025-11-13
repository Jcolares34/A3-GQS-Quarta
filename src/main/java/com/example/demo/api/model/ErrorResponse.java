package com.example.demo.api.model;

@SuppressWarnings("unused")
public class ErrorResponse {

    private String error;
    private Integer id;

    public ErrorResponse() {
    }

    public ErrorResponse(String error, Integer id) {
        this.error = error;
        this.id = id;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
