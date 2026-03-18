package StepDef;

import Drivers.DriverManager;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CalculatorPage;

import java.net.MalformedURLException;

public class calculatorStepDef {
    CalculatorPage calculatorPage;

    @Given("I open calculator app")
    public void iOpenCalculatorApp() throws MalformedURLException {
        calculatorPage = new CalculatorPage(DriverManager.getDriver());
    }

    @And("I click number delapan")
    public void iClickNumberDelapan() {
        calculatorPage.numberEight.click();
    }

    @And("I click plus")
    public void iClickPlus() {
        calculatorPage.butPlus.click();
    }

    @And("I clik number sembilan")
    public void iClikNumberSembilan() {
      calculatorPage.numberNine.click();
    }

    @When("I click equal")
    public void iClickEqual() {
        calculatorPage.buttEqual.click();
    }

    @Then("I should see {string} di layar")
    public void iShouldSeeDiLayar(String expected) {
        String actual = calculatorPage.result.getText();
        System.out.println("Hasil yang keluar di HP: " + actual);
        Assert.assertTrue("Hasil Salah! Harusnya hasilnya adalah: " + expected + "tapi muncul: " +
               actual, actual.contains(expected) );
        DriverManager.closeDriver();
    }
}
