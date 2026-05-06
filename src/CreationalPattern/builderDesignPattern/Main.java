package CreationalPattern.builderDesignPattern;

import CreationalPattern.builderDesignPattern.Director.HttpRequestDirector;
import CreationalPattern.builderDesignPattern.Simple.HttpRequestBuilder;
import CreationalPattern.builderDesignPattern.Step.HttpRequestStepBuilder;
import CreationalPattern.builderDesignPattern.context.HttpRequest;

public class Main {
    public static void main(String[] args) {
        HttpRequest request = new HttpRequestBuilder()
                .withUrl("https://example.com/api/data")
                .withMethod("POST")
                .withBody("{\"name\":\"John\",\"age\":30}")
                .withHeader("Content-Type", "application/json")
                .withQueryParams("id=123")
                .withTimeOut(5000)
                .build();

        System.out.println(request);

        HttpRequest request2 = HttpRequestDirector.createRequestWithUrl("https://example.com/api/data");
        System.out.println(request2);

        HttpRequest request3 = HttpRequestDirector.createRequestWithUrlAndBody("https://example.com/api/data","{\"name\":\"John\",\"age\":30}");
        System.out.println(request3);

        HttpRequest request4 = HttpRequestDirector.createRequestWithUrlAndQueryParam("https://example.com/api/data","id=123");
        System.out.println(request4);

        HttpRequest request5 =new HttpRequestStepBuilder()
                .withUrl("https://example.com/api/data")
                .withMethod("POST")
                .withTimeOut(30)
                .build();
        System.out.println(request5);
    }
}
