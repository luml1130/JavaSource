package com.luml.gof._2_behavior._10_TemplateMethod;

interface RequestStreamHandler {
    void handleRequest();
}

abstract class ApiLambda implements RequestStreamHandler{
    @Override
    public void handleRequest() {
        this.readInput();
        this.setupTransactionId();
        this.handleRequest("test"); //再调用自己的 abstract tryToHandler()方法
        this.writeResponse();
    }
    protected void readInput(){
        //。。。。
    }
    protected void setupTransactionId(){
        //。。。。
    }
    protected void handleRequest(String request){
        this.tryToHandler();
    }
    protected void writeResponse(){
        //。。。。
    }
    protected abstract void tryToHandler();
}

abstract class CognitoAuthApiLambda extends ApiLambda{
    @Override
    protected void tryToHandler() {
        setTenant();
        tryToHandlerAUth();
    }
    protected void setTenant(){
        //。。。。
    }
    protected abstract void tryToHandlerAUth();

}

class GetSdkConfigurationLambda extends CognitoAuthApiLambda{
    @Override
    protected void tryToHandlerAUth() {
        System.out.println("Handling SDK configuration request");
    }
}

public class HbcDemo{
    public static void main(String[] args) {
        GetSdkConfigurationLambda getSdkConfigurationLambda = new GetSdkConfigurationLambda();
        getSdkConfigurationLambda.handleRequest();
    }
}
