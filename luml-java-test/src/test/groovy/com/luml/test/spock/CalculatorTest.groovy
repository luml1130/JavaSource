package com.luml.test.spock

import spock.lang.Specification

/**
 * Spock 测试类必须继承 spock.lang.Specification 类。
 * 测试方法不需要使用 @Test 注解，而是通过字符串定义方法名，这样可以直接描述测试场景，提高可读性。
 */
class CalculatorTest extends Specification {

    def "两个整数相加应该返回正确结果"() {
        given: "一个计算器实例"
        def calculator = new Calculator()

        when: "执行加法操作"
        def result = calculator.add(1, 2)

        then: "结果应该是3"
        result == 3
    }
}

