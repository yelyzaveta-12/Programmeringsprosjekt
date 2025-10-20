package oppgave5;

import oppgave3.Customer;
import oppgave3.PowerAgreementType;
import oppgave2.MonthPowerData;

public class InvoiceMain {

    public static void main(String[] args) {

        System.out.println("**********");
        System.out.println("OPPGAVE 5");
        System.out.println("**********");
        System.out.println();

        Customer c = new Customer("Yevdokiya Lahniuk", "yevdokiya@gmail.com", 134567, PowerAgreementType.SPOTPRICE);

        double[][] usage = {
                {1.2, 1.5, 1.0},
                {1.3, 0.8, 1.1}
        };

        double[][] prices = {
                {1.0, 1.2, 0.9},
                {1.1, 0.95, 1.0}
        };

                Invoice invoice = new Invoice(c, "Desember", usage, prices);
                invoice.computeAmount();

                invoice.printInvoice();
            }
    }

