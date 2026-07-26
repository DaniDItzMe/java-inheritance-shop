package org.lessons.java.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Televisore extends Prodotto {

    private int height;
    private int width;
    private boolean isSmart;

    public Televisore(String name, String brand, BigDecimal basePrice, int height, int width, boolean isSmart) {

        super(name, brand, basePrice);
        this.height = height;
        this.width = width;
        this.isSmart = isSmart;

    }

    public Televisore(String name, String brand, BigDecimal basePrice, BigDecimal iva, int height, int width,
            boolean isSmart) {

        super(name, brand, basePrice, iva);
        this.height = height;
        this.width = width;
        this.isSmart = isSmart;

    }

    // #region RESOLUTION
    public int getWidth() {

        return this.width;

    }

    public int getHeight() {

        return this.height;

    }

    public String getResolution() {

        return String.format("%dx%d", this.width, this.height);

    }

    // #endregion

    // #region SMART
    public boolean getIsSmart() {

        return this.isSmart;

    }

    public void setIsSmart(boolean newIsSmart) {

        this.isSmart = newIsSmart;
    }

    // #endregion

    // #region OVERRIDES

    @Override
    public String toString() {

        return String.format("%s %s %s %s", this.getBrand(), this.getName(), this.getResolution(),
                this.getIsSmart() ? "Smart" : "No smart");

    }

    @Override
    public BigDecimal getDiscountPrice(boolean hasFidelityCard) {

        if (hasFidelityCard) {

            // System.out.println("CARTA FEDELTA: " + hasFidelityCard);

            BigDecimal discountPrice = new BigDecimal(0);

            BigDecimal ivaPrice = this.getIvaPrice();

            if (!this.isSmart) {

                discountPrice = ivaPrice.subtract(ivaPrice.multiply(new BigDecimal(10).divide(new BigDecimal(100))))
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
