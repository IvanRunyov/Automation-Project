package org.example.pages;

import org.springframework.stereotype.Component;

@Component

public class HomePage {
    public final String header = "title";
    public final String addToCard = "/button[@id='add-to-card-sauce-labs-backpack']";
    public final String shoppingCardButton = "/a[@class='shopping_cart_link']";
    public final String checkout = "//buton[@id='checkout']";

}
