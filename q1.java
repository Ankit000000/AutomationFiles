// HealthcareAnalytics questions

package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.htmlunit.HtmlUnitDriver;

import java.util.ArrayList;
import java.util.List;

public class x {

    public List<String> findAmountMismatchedPatients(WebDriver driver, String url) {
        List<String> mismatchedPatients = new ArrayList<>();

        try {
            driver.get(url); // Navigate to the URL

            // Assuming the patient data is in a table, find all rows
            List<WebElement> patientRows = driver.findElements(By.xpath("//table/tbody/tr"));

            for (WebElement row : patientRows) {
                // Extract patient name (assuming it's in the first column)
                String patientName = row.findElement(By.xpath("./td[1]")).getText();

                // Find the "Total Paid Amount" cell and get its text
                WebElement totalPaidAmountCell = row.findElement(By.xpath(".//td[contains(@class, 'total-paid-amount')]")); // Adjust class name if needed
                double declaredTotalPaidAmount = Double.parseDouble(totalPaidAmountCell.getText().replace("$", "").trim());

                // Click on the "Total Paid Amount" cell to drill down (assuming it's Clickable)
                totalPaidAmountCell.click();

                // Wait for the claims details to load (if dynamic content)
                // In a real scenario, you might need explicit waits or more robust handling
                Thread.sleep(1000); // Simple sleep for demonstration

                // Find all claims amounts for the current patient
                List<WebElement> claimAmountElements = driver.findElements(By.xpath("//div[@id='claims-detail-panel']//td[contains(@class, 'claim-amount')]")); // Adjust XPath to find claims amounts
                double calculatedClaimsSum = 0.0;
                for (WebElement claimAmountElement : claimAmountElements) {
                    calculatedClaimsSum += Double.parseDouble(claimAmountElement.getText().replace("$", "").trim());
                }

                // Compare declared total paid amount with the sum of claims
                if (Math.abs(declaredTotalPaidAmount - calculatedClaimsSum) > 0.01) { // Allowing for small floating point discrepancies
                    mismatchedPatients.add(patientName);
                }

                // Navigate back to the main patient list if drilling down opens a new view
                driver.navigate().back();
                Thread.sleep(500); // Allow time to navigate back
            }

        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit(); // Close the driver
        }

        return mismatchedPatients;
    }

    public static void main(String[] args) {
        // Example usage:
        WebDriver driver = new HtmlUnitDriver(true); // Enable JavaScript for HtmlUnitDriver
        String dummyUrl = "http://your-dummy-healthcare-app-url.com"; // Replace with your actual URL

        HealthcareAnalytics analytics = new HealthcareAnalytics();
        List<String> mismatchedPatients = analytics.findAmountMismatchedPatients(driver, dummyUrl);

        if (mismatchedPatients.isEmpty()) {
            System.out.println("All patients' total paid amounts match the sum of their claims.");
        } else {
            System.out.println("Patients with mismatched total paid amounts:");
            for (String patient : mismatchedPatients) {
                System.out.println("- " + patient);
            }
        }
    }
}