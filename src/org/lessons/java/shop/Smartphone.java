package org.lessons.java.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Smartphone extends Prodotto {

    private long imei;
    private int memory;

    public Smartphone(String name, String brand, BigDecimal basePrice, long imei, int memory) {
        super(name, brand, basePrice);
        this.imei = imei;
        this.memory = memory;
    }

    public Smartphone(String name, String brand, BigDecimal basePrice, BigDecimal iva, long imei, int memory) {
        super(name, brand, basePrice, iva);
        this.imei = imei;
        this.memory = memory;
    }

    // #region IMEI

    public long getImei() {

        return this.imei;

    }

    // #endregion

    // #region MEMORY

    public int getMemory() {

        return this.memory;

    }

    public void setMemory(int newMemory) {

        this.memory = newMemory;

    }

    // #endregion

    // #region OVERRIDES

    @Override
    public String toString() {

        return String.format("%s %s; memory: %d GB; IMEI: %d", this.getBrand(), this.getName(), this.getMemory(),
                this.getImei());

    }

    @Override
    public BigDecimal getDiscountPrice(boolean hasFidelityCard) {

        if (hasFidelityCard) {

            // System.out.println("CARTA FEDELTA: " + hasFidelityCard);

            BigDecimal discountPrice = new BigDecimal(0);

            BigDecimal ivaPrice = this.getIvaPrice();

            if (this.memory < 32 && this.memory > 0) {

                discountPrice = ivaPrice.subtract(ivaPrice.multiply(new BigDecimal(5).divide(new BigDecimal(100))))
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
