package org.lessons.java.shop;

import java.math.BigDecimal;

public class Cuffia extends Prodotto {

    private String color;
    private boolean isWireless;

    public Cuffia(String name, String brand, BigDecimal basePrice, String color, boolean isWireless) {

        super(name, brand, basePrice);
        this.color = color;
        this.isWireless = isWireless;

    }

    // #region COLOR

    public String getColor() {

        if (color != null) {

            return this.color;

        } else {
            return null;
        }

    }

    public void setColor(String newColor) {

        this.color = newColor;

    }

    // #endregion

    // #region WIRELESS
    public boolean getIsWireless() {

        return this.isWireless;

    }

    public void setIsWireless(boolean newIsWireless) {

        this.isWireless = newIsWireless;

    }

    // #endregion

    @Override
    public String toString() {

        return String.format("%s %s %s %s", this.getBrand(), this.getName(), this.getColor(),
                this.getIsWireless() ? "Wireless" : "Cablate");

    }
}
