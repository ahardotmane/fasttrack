package com.fasttrack.utils.http;

import java.util.HashMap;
import java.util.Map;


public class HttpClientBuilder {
    private String url;
    private Map<String,String> header = new HashMap<>();
    private AuthenticationMode authenticationMode = AuthenticationMode.ANONYMOUS;
    private String username;
    private String password;
    private String token;

    private HttpClientBuilder(){

    }

    public static HttpClientBuilder builder(){
        return new HttpClientBuilder();
    }

    public HttpClientBuilder url(String url)
    {
        this.url = url;
        return this;
    }

    public HttpClientBuilder header(Map<String,String> header){
        this.header = header;
        return this;
    }

    public HttpClientBuilder addHeader(String key,String value){
        if(header!=null) return this;
        this.header.put(key,value);
        return this;
    }

    public HttpClientBuilder bearer(String token){
        this.token = token;
        this.authenticationMode = AuthenticationMode.BEARER_TOKEN;
        return this;
    }

    public HttpClientBuilder apiKey(String apiKey){
        this.token = apiKey;
        this.authenticationMode = AuthenticationMode.API_KEY;
        return this;
    }

    public HttpClientBuilder basic(String username,String password){
        this.username = username;
        this.password = password;
        this.authenticationMode = AuthenticationMode.BASIC;
        return this;
    }

    public HttpClientBuilder anonymous(){
        this.authenticationMode = AuthenticationMode.ANONYMOUS;
        return this;
    }

    public HttpClient build(){
        return new HttpClient(url,header,authenticationMode,username,password,token);
    }

}
