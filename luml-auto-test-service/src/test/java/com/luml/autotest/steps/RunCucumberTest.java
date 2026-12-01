// src/test/java/com/luml/autotest/steps/RunCucumberTest.java
package com.luml.autotest.steps;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * 在 Cucumber 与 JUnit 5 集成的场景中，RunCucumberTest 类‌并非绝对必须‌，但它是一个‌强烈推荐的最佳实践‌。
 *   只测试的话可以直接运行feature文件即可
 * 它的作用和必要性取决于你如何运行测试以及项目的复杂程度。以下是详细解析：
 * 它的核心作用
     * RunCucumberTest 是一个‌配置入口点（Entry Point）‌，主要承担以下三个职责：
     * 告诉 JUnit Platform “使用 Cucumber 引擎”‌
     *      通过 @IncludeEngines("cucumber") 注解，明确指示 JUnit 5 平台加载 Cucumber 的 TestEngine 来发现和执行测试，而不是默认的 Jupiter 引擎。
     * 定位 Feature 文件在哪里‌
     *      通过 @SelectClasspathResource("features")，指定 .feature 文件所在的类路径目录。如果没有这个配置，JUnit 可能不知道去哪里扫描 Gherkin 脚本。
     * 全局配置 Cucumber 行为‌
     *      通过 @ConfigurationParameter，集中管理关键配置，例如：
                 *  Glue Code 位置‌：cucumber.glue 指定 Step Definitions 和 Hooks 所在的 Java 包路径。
                 * ‌报告输出‌：cucumber.plugin 定义生成 HTML、JSON 或控制台pretty格式报告。
                 * ‌标签过滤‌：cucumber.filter.tags 决定只运行带有特定标签（如 @smoke）的场景。
 */
@Suite // 指定这是一个测试套件
@IncludeEngines("cucumber")// 指定使用Cucumber引擎
@SelectClasspathResource("features") // 指定 feature 文件所在目录
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.luml.autotest.steps") // 指定 step definitions 包路径
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report.html") // 配置报告输出
public class RunCucumberTest {
    // 这个类作为JUnit 5的入口点，用于触发Cucumber测试执行
    // 无需编写任何方法体
}
