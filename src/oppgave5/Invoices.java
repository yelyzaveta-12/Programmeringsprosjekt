package oppgave5;

import oppgave3.CustomerMain;

public class Invoices {

    public static void processInvoices(Invoice[] invoices) {

        //d flere fakturaer i klassen Invoices
        // som bruker computeAmount-metoden samt printInvoice-metoden
        // til å generere og skrive ut flere fakturaer.
        for(Invoice i : invoices){
            i.computeAmount();
            i.printInvoice();
        }





    }
}

