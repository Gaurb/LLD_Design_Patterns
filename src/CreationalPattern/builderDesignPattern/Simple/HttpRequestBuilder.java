package CreationalPattern.builderDesignPattern.Simple;

import CreationalPattern.builderDesignPattern.context.HttpRequest;

public class HttpRequestBuilder {
    HttpRequest request;

    public HttpRequestBuilder() {
        this.request = new HttpRequest();
    }

    public HttpRequestBuilder withUrl(String url){
        request.setUrl(url);
        return this;
    }
    public HttpRequestBuilder withHeader(String key,String value){
        request.getHeaders().put(key, value);
        return this;
    }
    public HttpRequestBuilder withMethod(String method){
        request.setMethod(method);
        return this;
    }
    public HttpRequestBuilder withBody(String body){
        request.setBody(body);
        return this;
    }
    public HttpRequestBuilder withQueryParams(String queryParams){
        request.setQueryParams(queryParams);
        return this;
    }
    public HttpRequestBuilder withTimeOut(int timeOut){
        request.setTimeOut(timeOut);
        return this;
    }

    public HttpRequest build(){
        if(request.getUrl().isBlank()) throw new RuntimeException("Url cannot be null");
        return request;
    }
}
