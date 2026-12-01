// src/test/java/com/luml/autotest/steps/RunCucumberTest.java
package com.luml.autotest.steps;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/*
@Suite // 指定这是一个测试套件
@IncludeEngines("cucumber")// 指定使用Cucumber引擎
@SelectClasspathResource("features") // 指定 feature 文件所在目录
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.luml.autotest.steps") // 指定 step definitions 包路径
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report.html") // 配置报告输出
public class RunCucumberTest {
    // 这个类作为JUnit 5的入口点，用于触发Cucumber测试执行
    // 无需编写任何方法体
}*/
