package com.test.run;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "./src/main/resources/Online_Banking.feature",
    glue = {"com.test.run"},
    tags = "@Smoke or @Regression or @Functional",
    dryRun=false,
    monochrome = true,
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber.json"
    }
)
public class Runner extends AbstractTestNGCucumberTests {
}