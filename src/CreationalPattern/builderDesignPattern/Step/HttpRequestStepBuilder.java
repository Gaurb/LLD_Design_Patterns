package CreationalPattern.builderDesignPattern.Step;

import CreationalPattern.builderDesignPattern.context.HttpRequest;

public class HttpRequestStepBuilder implements MethodStep,TimeOutStep,BuildStep,URLStep{
    HttpRequest request;

    public HttpRequestStepBuilder() {
        request = new HttpRequest();
    }

    @Override
    public HttpRequest build() {
        return request;
    }

    @Override
    public MethodStep withUrl(String url) {
        request.setUrl(url);
        return this;
    }

    @Override
    public TimeOutStep withMethod(String method){
        request.setMethod(method);
        return this;
    }

    @Override
    public HttpRequestStepBuilder withTimeOut(int timeOut) {
        request.setTimeOut(timeOut);
        return this;
    }
}
