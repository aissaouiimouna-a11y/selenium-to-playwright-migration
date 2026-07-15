import { test, expect } from '@playwright/test';
import { LoginPage } from '../pages/LoginPage';

test.describe('Login migre depuis Selenium', () => {
  let loginPage: LoginPage;

  test.beforeEach(async ({ page }) => {
    loginPage = new LoginPage(page);
    await loginPage.goto();
  });

  test('connexion reussie', async ({ page }) => {
    // WAIT A implicit wait global Selenium : supprime, aucun equivalent
    // WAIT B elementToBeClickable avant sendKeys : supprime, absorbe par fill()
    await loginPage.usernameInput.fill('student');
    await loginPage.passwordInput.fill('Password123');
    await loginPage.submitButton.click();

    // WAIT C urlContains : conserve, condition metier reelle
    await page.waitForURL(/logged-in-successfully/);

    // WAIT D visibilityOfElementLocated avant getText : supprime, absorbe par toHaveText
    await expect(loginPage.successHeading).toHaveText('Logged In Successfully');
  });

  test('connexion echoue avec un identifiant invalide', async () => {
    await loginPage.login('wrongUser', 'Password123');

    // WAIT E visibilityOfElementLocated avant assertion : supprime, absorbe par toContainText
    await expect(loginPage.errorMessage).toContainText('Your username is invalid!');
  });
});
