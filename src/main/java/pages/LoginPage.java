package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	private Page page;

	// Locators for demowebshop.tricentis.com
	private String emailInput = "#Email";
	private String passwordInput = "#Password";
	private String loginBtn = ".login-button";
	private String errorMessage = ".validation-summary-errors";
	private String emailValidationError = "span[data-valmsg-for='Email']"; // NEW: For inline email errors
	private String forgotPasswordLink = "text=Forgot password?";
	private String rememberMeCheckbox = "#RememberMe";

	public LoginPage(Page page) {
		this.page = page;
	}

	public void navigateToLoginPage() {
		page.navigate("https://demowebshop.tricentis.com/login");
	}

	public void enterCredentials(String email, String password) {
		page.fill(emailInput, email);
		page.fill(passwordInput, password);
	}

	public void clickLogin() {
		page.click(loginBtn);
	}

	public boolean isErrorMessageDisplayed() {
		return page.isVisible(errorMessage);
	}

	public void clickForgotPassword() {
		page.click(forgotPasswordLink);
	}

	public void checkRememberMe() {
		page.check(rememberMeCheckbox);
	}

	public boolean isRememberMeChecked() {
		return page.isChecked(rememberMeCheckbox);
	}

	// NEW: Validates the HTML type attribute for security masking
	public boolean isPasswordMasked() {
		return "password".equals(page.getAttribute(passwordInput, "type"));
	}

	/// Smart method to grab either the summary error or the inline field error
	public String getDisplayedErrorMessage() {
		// Wait up to 3 seconds for either error type to appear on the DOM
		try {
			page.waitForSelector(errorMessage + ", " + emailValidationError,
					new Page.WaitForSelectorOptions().setTimeout(3000));
		} catch (Exception e) {
			// If neither appears within 3 seconds, catch the timeout and continue
		}

		if (page.isVisible(errorMessage)) {
			return page.innerText(errorMessage).trim();
		} else if (page.isVisible(emailValidationError)) {
			return page.innerText(emailValidationError).trim();
		}
		return "No error message displayed";
	}
}