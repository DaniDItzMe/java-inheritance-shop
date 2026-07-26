package org.lessons.java.shop;

import java.math.BigDecimal;

public class Main {

        public static void main(String[] args) {

                // #region OBJECTS
                Prodotto computer = new Prodotto("Computer", "ASUS", new BigDecimal(249.99),
                                new BigDecimal(22));

                Smartphone s24 = new Smartphone("Galaxy s24", "Samsung", new BigDecimal(799), 123456789012345L, 256);
                Televisore qled = new Televisore("QLED", "Samsung", new BigDecimal(499), 2160, 3840, true);
                Cuffia razer = new Cuffia("Barracuda v2", "Razer", new BigDecimal(99), "Black", true);

                // #endregion

                // #region OUT_PRODOTTO

                System.out.println(computer.getCode());
                System.out.println(computer.getBrand());
                System.out.println(computer.getBasePrice());
                System.out.println(computer.getIva());

                System.out.println("Prezzo base: " + computer.getBasePrice() + " euro");
                System.out.println("Marca: " + computer.getBrand());
                System.out.println("Prezzo comprensivo di IVA: " + computer.getIvaPrice() +
                                "euro");
                System.out.println("Nome esteso: " + computer.getExtendedName());

                System.out.println("");

                computer.setBrand("MSI");
                computer.setBasePrice(new BigDecimal(300));
                computer.setIva(new BigDecimal(0.10));
                computer.setName("Computer da gaming");

                System.out.println("Prezzo base: " + computer.getBasePrice() + " euro");
                System.out.println("Marca: " + computer.getBrand());
                System.out.println("Prezzo comprensivo di IVA: " + computer.getIvaPrice() +
                                "euro");
                System.out.println("Nome esteso: " + computer.getExtendedName());
                System.out.println("");

                // #endregion

                // #region OUT_SMARTPHONE

                System.out.println(s24);
                System.out.println(s24.getName());
                System.out.println(s24.getExtendedName());
                System.out.println(s24.getBrand());
                System.out.println(s24.getBasePrice());
                System.out.println(s24.getIvaPrice());
                System.out.println(s24.getImei());
                System.out.println(s24.getMemory());
                s24.setMemory(128);
                System.out.println(s24.getMemory());
                System.out.println("");

                // #endregion

                // #region OUT_TELEVISORE
                System.out.println(qled);
                System.out.println(qled.getName());
                System.out.println(qled.getExtendedName());
                System.out.println(qled.getBrand());
                System.out.println(qled.getBasePrice());
                System.out.println(qled.getIvaPrice());
                System.out.println(qled.getResolution());
                System.out.println(qled.getWidth());
                System.out.println(qled.getHeight());
                qled.setIsSmart(false);
                System.out.println(qled.getIsSmart());
                System.out.println("");

                // #endregion

                // #region OUT_CUFFIA
                System.out.println(razer);
                System.out.println(razer.getName());
                System.out.println(razer.getExtendedName());
                System.out.println(razer.getBrand());
                System.out.println(razer.getBasePrice());
                System.out.println(razer.getIvaPrice());
                System.out.println(razer.getColor());
                System.out.println(razer.getIsWireless());
                razer.setIsWireless(false);
                System.out.println(razer.getIsWireless());
                System.out.println(razer);
                // #endregion

        }

}
