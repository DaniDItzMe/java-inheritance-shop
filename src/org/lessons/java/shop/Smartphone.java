package org.lessons.java.shop;

import java.math.BigDecimal;

public class Smartphone extends Prodotto {

    private long imei;
    private int memory;

    public Smartphone(String name, String brand, BigDecimal basePrice, long imei, int memory) {
        super(name, brand, basePrice);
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

    @Override
    public String toString() {

        return String.format("IMEI: %d; memory: %d GB", imei, memory);

    }

}
