package com.Automation.Runner;


import com.Base.BaseTest;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

@CucumberOptions(
        features = "src/test/resources/com/Automation/Features/login.feature",
        glue = {"StepDefinition"},
        tags = "@Sanity",
        plugin = {
                "pretty",
                "html:target/cucumber-report.html"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    BaseTest baseTest = new BaseTest();

    @BeforeClass
    public void setUp() {
        baseTest.setUp();
    }

    @AfterClass
    public void tearDown() {
        baseTest.tearDown();
    }
}
