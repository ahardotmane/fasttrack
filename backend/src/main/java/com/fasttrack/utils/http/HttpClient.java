package com.fasttrack.utils.http;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import okhttp3.*;
import org.apache.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

import static com.fasttrack.utils.http.APIResponse.FAILED_RESPONSE;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HttpClient {
    public static final MediaType JSON_APPLICATION_MEDIA = MediaType.get("application/json; charset=utf-8");;
    private static final Logger logger = LoggerFactory.getLogger(HttpClient.class);
    private static final OkHttpClient client = new OkHttpClient();
    private String url;
    private Map<String,String> header;
    private AuthenticationMode authenticationMode;
    private String username;
    private String password;
    private String token;

    public <T> APIResponse<T> GET(String url,Map<String,String> params,Class<T> classType){
        return genericCall(url,params,classType,HttpMethod.GET,null);
    }

    public <T> APIResponse<T> GET(String url,Class<T> classType){
        return GET(url,null,classType);
    }

    public <T> APIResponse<T> PATCH(String url, Map<String, String> params, Class<T> classType, Object requestBody,MediaType mediaType) {
        return genericCall(url, params, classType, HttpMethod.PATCH, requestBody,mediaType);
    }

    public <T> APIResponse<T> PATCH(String url, Class<T> classType, Object requestBody,MediaType mediaType) {
        return PATCH(url,null, classType, requestBody,mediaType);
    }

    public <T> APIResponse<T> PATCH(String url, Map<String, String> params, Class<T> classType, Object requestBody) {
        return PATCH(url, params, classType, requestBody,null);
    }

    public <T> APIResponse<T> PATCH(String url, Class<T> classType, Object requestBody) {
        return PATCH(url, null, classType, requestBody,null);
    }

    public <T> APIResponse<T> HEAD(String url, Map<String, String> params, Class<T> classType) {
        return genericCall(url, params, classType, HttpMethod.HEAD, null);
    }

    public <T> APIResponse<T> HEAD(String url, Class<T> classType) {
        return HEAD(url, null, classType);
    }

    public <T> APIResponse<T> DELETE(String url, Map<String, String> params, Class<T> classType) {
        return genericCall(url, params, classType, HttpMethod.DELETE, null);
    }

    public <T> APIResponse<T> DELETE(String url, Class<T> classType) {
        return DELETE(url, null, classType);
    }

    public <T> APIResponse<T> POST(String url, Map<String, String> params, Class<T> classType, Object requestBody,MediaType mediaType) {
        return genericCall(url, params, classType, HttpMethod.POST, requestBody,null);
    }

    public <T> APIResponse<T> POST(String url, Class<T> classType, Object requestBody,MediaType mediaType) {
        return POST(url, null, classType, requestBody,mediaType);
    }

    public <T> APIResponse<T> POST(String url, Map<String, String> params, Class<T> classType, Object requestBody) {
        return POST(url, params, classType, requestBody,null);
    }

    public <T> APIResponse<T> POST(String url, Class<T> classType, Object requestBody) {
        return POST(url, null, classType, requestBody,null);
    }

    public <T> APIResponse<T> PUT(String url, Map<String, String> params, Class<T> classType, Object requestBody,MediaType mediaType) {
        return genericCall(url, params, classType, HttpMethod.PUT, requestBody,mediaType);
    }

    public <T> APIResponse<T> PUT(String url, Class<T> classType, Object requestBody,MediaType mediaType) {
        return PUT(url, null, classType, requestBody,mediaType);
    }

    public <T> APIResponse<T> PUT(String url, Map<String, String> params, Class<T> classType, Object requestBody) {
        return PUT(url, params, classType, requestBody,null);
    }

    public <T> APIResponse<T> PUT(String url, Class<T> classType, Object requestBody) {
        return PUT(url, null, classType, requestBody,null);
    }


    private <T> APIResponse<T> genericCall(String url, Map<String,String> params, Class<T> classType, @NotNull HttpMethod method, Object body){
        return genericCall(url,params,classType,method,body,JSON_APPLICATION_MEDIA);
    }

    private <T> APIResponse<T> genericCall(String url, Map<String,String> params, Class<T> classType, @NotNull HttpMethod method, Object body, MediaType mediaType){
        if(mediaType==null)
            return genericCall(url,params,classType,method,body);
        RequestBody requestBody = null;
        try {
            if(body!=null){
                String bodyAsString = APIResponse.getMapper().writeValueAsString(body);
                requestBody = RequestBody.create(bodyAsString,mediaType);
                logger.info("Building body for model : {}",body.getClass());
                logger.info("Body as : {}",bodyAsString);
            }
        } catch (Throwable e) {
            e.printStackTrace();
            logger.warn("Could build execute body for request {}, because of: {}",url,e.getMessage());
        }
        Request request = prepareRequest(url,params)
                .method(method.getMethodName(),requestBody)
                .build();
        logger.info("Sending request to [{}]",request.url().uri().getPath());
        return executeCall(request,classType);
    }

    private <T> APIResponse<T> executeCall(Request request,Class<T> classType){
        try (Response response = client.newCall(request).execute()) {
            logger.info("Receiving request from [{}]",request.url().uri().getPath());
            return new APIResponse<>(response.body().string(),response.code(),classType);
        } catch (IOException e) {
            if(e.getSuppressed()!=null&&e.getSuppressed().length>0){
                logger.warn("Could not close stream from response");
                for(Throwable ex : e.getSuppressed())
                {
                    ex.printStackTrace();
                }
            }
            logger.warn("Could not send call to URL [{}] because of: {}",request.url().uri().getPath(),e.getMessage());
            return FAILED_RESPONSE;
        }
    }


    private Request.Builder prepareRequest(String url,Map<String,String> params){
        Request.Builder out =  new Request.Builder()
                .url(buildURL(this.url,url,params));
        if(authenticationMode == AuthenticationMode.API_KEY)
            out.addHeader("X-Api-Key",this.token);
        else if(authenticationMode == AuthenticationMode.BASIC)
            out.header("Authorization", Credentials.basic(username, password));
        else if(authenticationMode == AuthenticationMode.BEARER_TOKEN)
            out.addHeader(HttpHeaders.AUTHORIZATION, "Bearer " + this.token);
        return out;
    }


    private String buildURL(String host,String url,Map<String,String> params) {
        if(host == null)
        {
            logger.warn("Could not build url because the host is null");
            return "";
        }
        if(!host.endsWith("/"))
            host = host+"/";
        if(url==null) url="";
        if(url.startsWith("/")) url = url.replaceFirst("/","");
        String paramString = "";
        if(params!=null){
            paramString = "?";
            int i = 0;
            int size = params.entrySet().size();
            for(Map.Entry<String,String> e : params.entrySet()){
                try {
                    paramString+=String.format(
                            "%s=%s",
                            URLEncoder.encode(e.getKey(), "UTF-8"),
                            URLEncoder.encode(e.getValue(), "UTF-8")
                    );
                } catch (UnsupportedEncodingException ex) {
                    logger.warn("Could not bind param to url, key [{}], value [{}]",e.getKey(),e.getValue());
                    continue;
                }
                if(i<(size-1))
                    paramString+="&";
                i++;
            }
        }
        return String.format("%s%s%s",host,url,paramString);
    }
}
