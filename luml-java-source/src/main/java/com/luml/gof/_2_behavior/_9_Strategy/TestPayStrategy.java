package com.luml.gof._2_behavior._9_Strategy;

import com.luml.gof._2_behavior._9_Strategy.common.Goods;
import com.luml.gof._2_behavior._9_Strategy.common.PayType;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

interface PayStrategy {

    /**
     * 支付
     *
     * @param cost 支付金额
     */
    void pay(Float cost);
}

class AliPayStrategy implements PayStrategy {
    @Override
    public void pay(Float cost) {
        System.out.println("通过支付宝支付了" + cost + "元.");
    }
}
class WeChatPayStrategy implements PayStrategy {
    @Override
    public void pay(Float cost) {
        System.out.println("通过微信支付了" + cost + "元.");
    }
}

class UnionPayStrategy implements PayStrategy{
    @Override
    public void pay(Float cost) {
        System.out.println("通过银联支付了" + cost + "元.");
    }
}


class StrategyShoppingCart {
    /**
     * 商品列表
     */
    private List<Goods> goodsList;

    /**
     * 支付策略
     */
    private PayStrategy payStrategy;

    public StrategyShoppingCart() {
        goodsList = new ArrayList<>();
    }

    /**
     * 添加商品
     */
    public StrategyShoppingCart addGoods(Goods goods) {
        goodsList.add(goods);
        return this;
    }

    /**
     * 计算总价
     */
    public float totalCost() {
        return goodsList.stream().map(Goods::getPrice).reduce(Float::sum).orElse(0f);
    }

    /**
     * 选择支付策略
     */
    public StrategyShoppingCart setPayStrategy(PayStrategy payStrategy) {
        this.payStrategy = payStrategy;
        return this;
    }

    /**
     * 支付
     */
    public void pay() {
        if (Objects.isNull(payStrategy)) {
            throw new IllegalStateException("未选择支付策略");
        } else {
            payStrategy.pay(totalCost());
        }
    }
}

@Data
class PayRequest {
    private Float totalMoney;
}
class AliPayRequest extends PayRequest{
}

class PayContext {

    private PayStrategy payStrategy;

    /**
     * 选择支付策略
     */
    public PayContext setPayStrategy(PayStrategy payStrategy) {
        this.payStrategy = payStrategy;
        return this;
    }

    /**
     * 支付
     */
    public void pay(PayRequest request ) {
        if (Objects.isNull(payStrategy)) {
            throw new IllegalStateException("未选择支付策略");
        } else {
            payStrategy.pay(request.getTotalMoney());
        }
    }
}

enum PayStrategyEnum {
    AliPay("支付宝",AliPayStrategy.class),
    WeiXin("微信",WeChatPayStrategy.class);

    PayStrategyEnum(String name, Class<? extends PayStrategy> strategyClass) {
    }

    public PayStrategy getStrategy() {
        return switch (this) {
            case AliPay -> new AliPayStrategy();
            case WeiXin -> new WeChatPayStrategy();
        };
    }
}
public class TestPayStrategy {
    public static void main(String[] args) {
        //购物车(策略模式版本)
        //王五的购物行为
        new StrategyShoppingCart()
                .addGoods(new Goods("一箱牛奶", 34.55f))
                .addGoods(new Goods("一瓶白酒", 250.50f))
                .setPayStrategy(new AliPayStrategy()).pay();

        //赵六的购物行为
        new StrategyShoppingCart()
                .addGoods(new Goods("一箱牛奶", 34.55f))
                .addGoods(new Goods("一瓶啤酒", 3.50f))
                .setPayStrategy(new WeChatPayStrategy()).pay();


        // 获取请求中的支付渠道标识
        Integer code = 101;
        PayStrategy payStrategy = null;
        PayRequest request = null;
        if (PayType.ALI.getCode().equals(code)) {
            //组装为支付宝支付策略
            payStrategy = new AliPayStrategy();
            // 构造支付宝请求参数
            request = new AliPayRequest();
        }
        if (PayType.WECHAT.getCode().equals(code)) {
            //组装为微信支付策略
            payStrategy = new AliPayStrategy();
            // 构造微信支付请求参数
            // request = new WechatPayRequest();
        }

        if (PayType.UNION.getCode().equals(code)) {
            //组装为银联支付策略
            payStrategy = new UnionPayStrategy();
            // 构造银联支付请求参数
            //request = new UnionPayRequest();
        }

        if (Objects.nonNull(payStrategy)) {
            PayContext payContext = new PayContext();
            payContext.setPayStrategy(payStrategy);
            payContext.pay(request);
        }
    }
    //
    public void test(){
        String payMethod = "支付宝"; //传递参数
        PayStrategy payStrategy = PayStrategyEnum.valueOf(payMethod).getStrategy();
        PayContext payContext = new PayContext();
        payContext.setPayStrategy(payStrategy);

        PayRequest request = null;
        payContext.pay(request);
    }
}
