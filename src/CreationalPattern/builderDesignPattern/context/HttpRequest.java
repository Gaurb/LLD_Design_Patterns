package CreationalPattern.builderDesignPattern.context;

import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    private String url;
    private String body;
    private String method;
    private Map<String,String> headers= new HashMap<>();
    private String queryParams;
    private int timeOut;


    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public String getQueryParams() {
        return queryParams;
    }

    public void setQueryParams(String queryParams) {
        this.queryParams = queryParams;
    }

    public int getTimeOut() {
        return timeOut;
    }

    public void setTimeOut(int timeOut) {
        this.timeOut = timeOut;
    }

    @Override
    public String toString() {
        return "HttpRequest{" +
                "url='" + url + '\'' +
                ", body='" + body + '\'' +
                ", method='" + method + '\'' +
                ", headers=" + headers +
                ", queryParams='" + queryParams + '\'' +
                ", timeOut=" + timeOut +
                '}';
    }
}
