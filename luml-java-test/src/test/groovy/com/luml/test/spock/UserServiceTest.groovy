package com.luml.test.spock

import spock.lang.Specification
import spock.lang.Unroll

class UserServiceTest extends Specification {
    // 测试方法
    def "测试用户名称校验"() {
        given: "准备数据"
        def service = new UserService()
        when: "执行方法"
        def result = service.checkName("test")
        then: "断言结果"
        result == true
    }
    // 数据驱动测试 @Unroll
    @Unroll
    def "名称#name 校验结果:#expect"() {
        given:
        def service = new UserService()
        expect:
        service.checkName(name) == expect
        where: "参数表格"
        name    | expect
        "test"  | true
        ""      | false
        null    | false
    }
}
