package com.opshub.DTO;

public class LoginResponse {
    private String accessToken;
    private String tokenType;
    private long expiresIn;
    public LoginResponse(String accessToken,String tokenType,Long expiresIn){
        this.accessToken=accessToken;
        this.tokenType=tokenType;
        this.expiresIn=expiresIn;
    }

    //getter's
    public String getAccessToken(){
        return this.accessToken;
    }
    public String getTokenType(){
        return this.tokenType;
    }
    public long getExpiresIn(){
        return this.expiresIn;
    }
}
