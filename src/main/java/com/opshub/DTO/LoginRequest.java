package com.opshub.DTO;

public class LoginRequest {
    private String email;
    private String password;
    public LoginRequest(){

    }
    public LoginRequest(String email,String password){
        this.email=email;
        this.password=password;
    }

    //getter's
    public String getEmail(){
        return this.email;
    }
    public String getPassword(){
        return this.password;
    }

    //setter's
    public void setEmail(String email){
        this.email = email;
    }
    public void setPassword(String password){
        this.password = password;
    }
}
