package oppgave5;

import oppgave3.Customer;
import oppgave2.MonthlyPower;
import oppgave3.PowerAgreementType;

import java.sql.SQLOutput;
import java.util.ArrayList;

public class Invoice {

        private Customer c; // customer associated with this invoice
        private String month; // month that the invoice covers
        private String email;
        private double[][] usage; // power usage this month (per day and per hour)
        private double[][] prices; // power prices for this month

        private double amount; // power price for this month


        //a konstruktør
        public Invoice(Customer c, String month, double[][] usage, double[][] power_prices) {

            this.c = c;
            this.month = month;
            this.usage = usage;
            this.prices = power_prices;

        }

        //beregne stømpris
        public void computeAmount() {

            double total = 0.0; //for-løkke
            for (int i = 0; i < usage.length; i++) {             // loop over days
                for (int j = 0; j < usage[i].length; j++) {      // loop over hours
                    total += usage[i][j] * prices[i][j];         // usage * price
                }
            }
            this.amount = total;
        }
    //c generer fakture
    public void printInvoice() {

        System.out.println("*******************");
        System.out.println("Customer: " + c.getName());
        System.out.println("Email: " + c.getEmail());
        System.out.println("Agreement" + c.getAgreement());
        System.out.println("Month: " + month);
        System.out.println();

        System.out.println("Usage: " + usage);
        System.out.printf("Amount: " + amount);
        System.out.println("*******************");

    }
}


