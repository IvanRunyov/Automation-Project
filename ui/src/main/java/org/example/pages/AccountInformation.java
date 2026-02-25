package org.example.pages;

import org.springframework.stereotype.Component;

@Component

public class AccountInformation {
    public final String lastName = "//input[@id='first-name']";
    public final String firstName = "//input[@id='last-name']";
    public final String postCode = "//input[@id='postal-code']";
    public final String continueButton = "//input[@id='continue']";
}
