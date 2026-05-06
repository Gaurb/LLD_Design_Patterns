package CreationalPattern.builderDesignPattern.Step;

import CreationalPattern.builderDesignPattern.context.HttpRequest;

public interface BuildStep {
    HttpRequest build();
}
