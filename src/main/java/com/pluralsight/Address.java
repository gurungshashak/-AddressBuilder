package com.pluralsight;

import java.util.Scanner;

public class Address {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        StringBuilder address = new StringBuilder();

        address.append("Full name: \n\n");

        address.append("Billing Street: \n" );

        address.append("Billing City: \n" );

        address.append("Billing State: \n");

        address.append("Billing Zip: \n\n" );

        address.append("Shipping Street: \n" );

        address.append("Shipping City: \n" );

        address.append("Shipping State: \n");

        address.append("Shipping Zip: \n");

        String addressBuilder=address.toString();
        System.out.println(addressBuilder );






    }
}
