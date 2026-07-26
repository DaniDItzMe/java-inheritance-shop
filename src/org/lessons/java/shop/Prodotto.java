package org.lessons.java.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class Prodotto {

    private int code;
    private String name;
    private String brand;
    private BigDecimal basePrice;
    private BigDecimal iva;

    // #region CONSTRUCTOR

    Prodotto(String name, String brand, BigDecimal basePrice, BigDecimal iva) {

        Random rand = new Random();

        this.code = rand.nextInt(9999);
        this.name = name;
        this.brand = brand;
        this.basePrice = basePrice;
        this.iva = iva.divide(new BigDecimal(100));

    }

    Prodotto(String name, String brand, BigDecimal basePrice) {

        Random rand = new Random();

        this.code = rand.nextInt(9999);
        this.name = name;
        this.brand = brand;
        this.basePrice = basePrice;
        this.iva = new BigDecimal(0.22);

    }

    // #endregion

    // #region CODE
    public int getCode() {

        return this.code;

    }

    // #endregion

    // #region NAME
    public String getName() {

        if (name != null) {

            return this.name;

        } else {
            return null;
        }

    }

    public void setName(String newName) {

        this.name = newName;

    }

    public String getExtendedName() {

        return this.code + "-" + this.name;

    }

    // #endregion

    // #region BRAND
    public String getBrand() {

        if (brand != null) {

            return this.brand;

        } else {
            return null;
        }

    }

    public void setBrand(String newBrand) {

        this.brand = newBrand;

    }

    // #endregion

    // #region PRICE
    public BigDecimal getBasePrice() {

        return this.basePrice.setScale(2, RoundingMode.DOWN);

    }

    public void setBasePrice(BigDecimal newPrice) {

        this.basePrice = newPrice;

    }

    public BigDecimal getIvaPrice() {

        if (this.basePrice != null && this.iva != null) {

            BigDecimal ivaPrice = this.basePrice.add(this.basePrice.multiply(this.iva)).setScale(2, RoundingMode.DOWN);

            return ivaPrice;
        } else {
            return null;
        }

    }

    // #endregion

    // #region IVA
    public BigDecimal getIva() {

        if (iva != null) {

            return this.iva.setScale(2, RoundingMode.DOWN);

        } else {

            return null;

        }

    }

    public void setIva(BigDecimal newIva) {

        this.iva = newIva;

    }

    // #endregion

    public BigDecimal getDiscountPrice(boolean hasFidelityCard) {

        if (hasFidelityCard) {

            // System.out.println("CARTA FEDELTA: " + hasFidelityCard);

            BigDecimal discountPrice;

            BigDecimal ivaPrice = this.getIvaPrice();

            discountPrice = ivaPrice.subtract(ivaPrice.multiply(new BigDecimal(2).divide(new BigDecimal(100))))
                    .setScale(2,
                            RoundingMode.DOWN);

            return discountPrice;
        } else {

            return this.getIvaPrice();

        }

    }

}
