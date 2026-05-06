package CreationalPattern.builderDesignPattern.Director;

import CreationalPattern.builderDesignPattern.Simple.HttpRequestBuilder;
import CreationalPattern.builderDesignPattern.context.HttpRequest;

import java.util.UUID;

public class HttpRequestDirector {
    public static HttpRequest createRequestWithUrl(String url){
        return new HttpRequestBuilder()
                .withUrl(url)
                .withMethod("GET")
                .withTimeOut(30)
                .withHeader("Content-Type","application/json")
                .withHeader("Accept","application/json")
                .withHeader("uuid", UUID.randomUUID().toString())
                .build();
    }

    public static HttpRequest createRequestWithUrlAndBody(String url,String body){
        return new HttpRequestBuilder()
                .withUrl(url)
                .withMethod("POST")
                .withTimeOut(30)
                .withHeader("Content-Type","application/json")
                .withHeader("Accept","application/json")
                .withHeader("uuid", UUID.randomUUID().toString())
                .withBody(body)
                .build();
    }

    public static HttpRequest createRequestWithUrlAndQueryParam(String url,String queryParam){
        return new HttpRequestBuilder()
                .withUrl(url)
                .withQueryParams(queryParam)
                .withMethod("GET")
                .withTimeOut(30)
                .withHeader("Content-Type","application/json")
                .withHeader("Accept","application/json")
                .withHeader("uuid", UUID.randomUUID().toString())
                .build();
    }

}
