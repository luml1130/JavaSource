package com.luml.newFeature.jdk8.functional.baseFour.condumer;

import java.util.function.BiConsumer;

class VendorService{
   /* public void vendorHandler(BiConsumer<String, String> consumer){
        consumer.accept("小小水","123456");
    }*/
    public void vendorHandler2(BiConsumer<Handler, String> consumer){
        consumer.accept(new Handler(), "someOption");
    }
}
class Handler{
   public void vendorHandler(String option){
       System.out.println("VendorService2.vendorHandler() called");
   }
}
public class BiConsumerDemo2 {
    public static void main(String[] args) {
        VendorService vendorService = new VendorService();
       /*vendorService.vendorHandler((username,password)->{
            System.out.println("用户名: " + username + ", 密码: " + password);
        });*/

       // VendorService2 vendorService2 = new VendorService2();
        //Handler handler = new Handler();
        vendorService.vendorHandler2(Handler::vendorHandler);
        //等价于下面，hsbc可以将Handler从策略工厂里面取
       // vendorService.vendorHandler2((handler, option) -> handler.vendorHandler(option));
    }
}
