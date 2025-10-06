package oppgave5;

import oppgave3.Customer;
import oppgave2.MonthlyPower;
import java.util.Arrays;

public class Invoice {

        private Customer c; // customer associated with this invoice
        private String month; // month that the invoice covers
        private double[][] usage; // power usage this month (per day and per hour)
        private double[][] prices; // power prices for this month

        private double amount; // power price for this month

        public Invoice(Customer c, String month, double[][] usage, double[][] power_prices) {

            this.c = c;
            this.month = month;
            this.usage = usage;
            this.prices = power_prices;

        }

        public void computeAmount() {

            double total = 0.0;
            for (int i = 0; i < usage.length; i++) {             // loop over days
                for (int j = 0; j < usage[i].length; j++) {      // loop over hours
                    total += usage[i][j] * prices[i][j];         // usage * price
                }
            }
            this.amount = total;
        }

    public void printInvoice() {

        System.out.println("*******************");
        System.out.println("Customer: " + c.getName());
        System.out.println("Month: " + month);
        System.out.printf("Total Amount: " + amount);
        System.out.println("*******************");

    }
}


