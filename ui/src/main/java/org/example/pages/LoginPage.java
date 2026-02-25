package org.example.pages;

import org.springframework.stereotype.Component;

@Component

public class LoginPage {
    public final String usernameField = "//input[@id='user-name']";
    public final String passwordField = "//input[@id='password']";
    public final String loginButton = "login-button";
}
