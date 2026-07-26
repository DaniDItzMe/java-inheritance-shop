package org.lessons.java.shop;

import java.math.BigDecimal;
import java.util.Scanner;

public class Carrello {

    private static Prodotto[] cart = new Prodotto[0];

    // #region MAIN

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean hasFidelityCard = false;

        System.out.println("Possiedi la carta fedeltà?");

        System.out.println("1) Si");
        System.out.println("2) No");
        int fidelityChoice = 0;

        do {

            fidelityChoice = sc.nextInt();
            sc.nextLine();
            if (fidelityChoice < 1 || fidelityChoice > 2) {
                System.out.println("Scelta sbagliata, riprova.");
            } else if (fidelityChoice == 1) {
                hasFidelityCard = true;
            } else if (fidelityChoice == 2) {
                hasFidelityCard = false;
            }

        } while (fidelityChoice < 1 || fidelityChoice > 2);

        int userChoice = 0;

        do {

            System.out.println("Cosa vuoi fare adesso:");

            System.out.println("1) Inserisci un prodotto");
            System.out.println("2) Visualizza carrello");
            System.out.println("3) Esci");

            do {

                userChoice = sc.nextInt();
                sc.nextLine();
                if (userChoice < 1 || userChoice > 3) {
                    System.out.println("Scelta sbagliata, riprova.");
                }

            } while (userChoice < 1 || userChoice > 3);

            switch (userChoice) {
                case 1:
                    System.out.println("Inserisci i dati del prodotto.");
                    System.out.println("Brand:");
                    String brand = sc.nextLine();

                    System.out.println("Nome del prodotto:");
                    String name = sc.nextLine();

                    System.out.println("Prezzo:");
                    BigDecimal basePrice = sc.nextBigDecimal();
                    sc.nextLine();
                    System.out.println("IVA:");
                    BigDecimal iva = sc.nextBigDecimal();
                    sc.nextLine();
                    System.out.println("Che tipo di prodotto è? Smartphone, televisore o cuffia?");

                    String category = "";

                    do {
                        category = sc.nextLine();
                        category = category.toLowerCase();
                        System.out.println(category);
                        if (!category.equals("smartphone") && !category.equals("televisore")
                                && !category.equals("cuffia")) {
                            System.out.println("Scelta sbagliata, riprova.");
                        }
                    } while (!category.equals("smartphone") && !category.equals("televisore")
                            && !category.equals("cuffia"));

                    switch (category) {
                        case "smartphone":
                            System.out.println("Inserisci l IMEI");
                            long imei = sc.nextLong();
                            sc.nextLine();
                            System.out.println("Inserisci il quantitativo di memoria");
                            int memory = sc.nextInt();
                            sc.nextLine();
                            Smartphone sp = new Smartphone(name, brand, basePrice, iva, imei, memory);
                            addToCart(sp);
                            break;

                        case "televisore":
                            System.out.println("Inserisci le dimensioni");
                            System.out.println("Larghezza");
                            int width = sc.nextInt();
                            sc.nextLine();
                            System.out.println("Altezza");
                            int height = sc.nextInt();
                            sc.nextLine();
                            System.out.println("è smart?");
                            boolean isSmart = sc.nextBoolean();
                            sc.nextLine();
                            Televisore tv = new Televisore(name, brand, basePrice, iva, height, width, isSmart);
                            addToCart(tv);
                            break;

                        case "cuffia":
                            System.out.println("Inserisci il colore");
                            String color = sc.nextLine();

                            System.out.println("Sono wireless?");
                            boolean isWireless = sc.nextBoolean();
                            sc.nextLine();
                            Cuffia cuffia = new Cuffia(name, brand, basePrice, iva, color, isWireless);
                            addToCart(cuffia);
                            break;
                    }

                    break;

                case 2:
                    getCart(hasFidelityCard);
                    break;

                case 3:
                    System.out.println("Uscendo dall app...");
                    break;
            }
        } while (userChoice != 3);

        sc.close();

    }

    // #endregion

    // #region CART_METHODS

    private static void addToCart(Prodotto product) {

        Prodotto[] newCart = new Prodotto[cart.length + 1];

        for (int i = 0; i < cart.length; i++) {

            newCart[i] = cart[i];

        }
        newCart[cart.length] = product;

        cart = newCart;

    }

    private static void getCart(boolean hasFidelityCard) {

        BigDecimal cartTotal = new BigDecimal(0);

        for (int i = 0; i < cart.length; i++) {

            if (hasFidelityCard) {

                System.out.println("\t" + cart[i] + " PREZZO CON IVA: " + cart[i].getIvaPrice() + " PREZZO SCONTATO: "
                        + cart[i].getDiscountPrice(hasFidelityCard));
            } else {
                System.out.println("\t" + cart[i] + " PREZZO CON IVA: " + cart[i].getIvaPrice() + " PREZZO FINALE: "
                        + cart[i].getDiscountPrice(hasFidelityCard));
            }

            cartTotal = cartTotal.add(cart[i].getDiscountPrice(hasFidelityCard));

        }

        System.out.println("\n");
        System.out.println("TOTALE CARRELLO: " + cartTotal + " Euro.");
        System.out.println("\n");

    }

    // #endregion

}
