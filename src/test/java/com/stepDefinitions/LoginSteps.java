package com.stepDefinitions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.pages.LoginPages;
import com.utils.BaseTest;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps extends BaseTest {

    private LoginPages loginPage;

    @Before
    public void setUp() {
        initializeDriver();
        loginPage = new LoginPages(driver);
    }

    @After
    public void tearDown() {
        closeDriver();
    }

    @Given("The Application has been launched")
    public void applicationLaunched() {
        assertTrue("L'application n'est pas lancée ou le titre est incorrect", driver.getTitle().contains("Swag Labs"));
    }

    @When("I enter {string} in Username text box")
    public void enterUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("I enter {string} in Password text box")
    public void enterPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click on login button")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @Then("System should display {string} Error Message")
    public void validateErrorMessage(String expectedError) {
        assertEquals("Le message d'erreur affiché est incorrect", expectedError, loginPage.getErrorMessage());
    }

    @Then("System should display page header 'PRODUCTS'")
    public void validatePageHeader() {
        assertEquals("Le titre de la page doit être 'PRODUCTS'", "Products", loginPage.getPageHeader());
    }
    
    

    @Then("I log in as standard user")
    public void i_log_in_as_standard_user() {
      
    }
    	

    	@Then("I log in as {string} user")
    	public void i_log_in_as_user(String string) {
    	}



    }




