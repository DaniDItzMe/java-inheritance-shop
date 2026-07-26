package org.lessons.java.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Cuffia extends Prodotto {

    private String color;
    private boolean isWireless;

    public Cuffia(String name, String brand, BigDecimal basePrice, String color, boolean isWireless) {

        super(name, brand, basePrice);
        this.color = color;
        this.isWireless = isWireless;

    }

    public Cuffia(String name, String brand, BigDecimal basePrice, BigDecimal iva, String color, boolean isWireless) {

        super(name, brand, basePrice, iva);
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

    // #region OVERRIDES

    @Override
    public String toString() {

        return String.format("%s %s %s %s", this.getBrand(), this.getName(), this.getColor(),
                this.getIsWireless() ? "Wireless" : "Cablate");

    }

    @Override
    public BigDecimal getDiscountPrice(boolean hasFidelityCard) {

        if (hasFidelityCard) {

            // System.out.println("CARTA FEDELTA: " + hasFidelityCard);

            BigDecimal discountPrice = new BigDecimal(0);

            BigDecimal ivaPrice = this.getIvaPrice();

            if (!this.isWireless) {

                discountPrice = ivaPrice.subtract(ivaPrice.multiply(new BigDecimal(7).divide(new BigDecimal(100))))
                        .setScale(2,
                                RoundingMode.DOWN);
            } else {

                discountPrice = ivaPrice.subtract(ivaPrice.multiply(new BigDecimal(2).divide(new BigDecimal(100))))
                        .setScale(2,
                                RoundingMode.DOWN);

            }

            return discountPrice;
        } else {

            return this.getIvaPrice();

        }

    }

    // #endregion
}
