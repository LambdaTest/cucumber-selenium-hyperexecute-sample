package Steps;

import Runner.TestRunner;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class ToDoSteps extends TestRunner {
    public RemoteWebDriver driver = this.connection;

    @Given("^user is on home Page$")
    public void user_already_on_home_page() {
        System.out.println(driver.getCapabilities());
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.testmuai.com/selenium-playground/todo-app/");

        // The ToDo app is server-rendered and then hydrated by React. driver.get() can return
        // before hydration, and clicking "Add" at that point submits the plain HTML form and
        // reloads the page, so the new item never appears. Wait until React owns the form.
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> (Boolean) ((JavascriptExecutor) d).executeScript(
                "var b = document.getElementById('addbutton');"
                        + "return document.readyState === 'complete' && !!b"
                        + " && Object.keys(b).some(function (k) { return k.indexOf('__reactProps') === 0; });"));
    }

    @When("^select First Item$")
    public void select_first_item() {
        driver.findElement(By.name("li1")).click();
    }

    @Then("^select second item$")
    public void select_second_item() {
        driver.findElement(By.name("li2")).click();
    }

    @Then("^add new item$")
    public void add_new_item() {
        driver.findElement(By.id("sampletodotext")).clear();
        driver.findElement(By.id("sampletodotext")).sendKeys("Yey, Let's add it to list");
        driver.findElement(By.id("addbutton")).click();
    }

    @Then("^verify added item$")
    public void verify_added_item() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By addedItemLocator = By.xpath("//input[@name='li6']/following-sibling::span");
        WebElement itemElement = wait.until(ExpectedConditions.visibilityOfElementLocated(addedItemLocator));

        String item = itemElement.getText();
        Assert.assertTrue(item.contains("Yey, Let's add it to list"));
    }
}
