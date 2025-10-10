package oppgave4;

import oppgave3.Customer;
import oppgave3.PowerAgreementType;

public class CustomersMain {

    public static void main(String[] args) {

        System.out.println("==============");
        System.out.println("OPPGAVE 4");
        System.out.println("==============");
        System.out.println();

        /*
        TODO

        Write code that uses and tests the methods implemented in the Customers class

        */
        // Completing constructor for Customers + adding customers from costumer

        Customers customers = new Customers(3);

        Customer c1 = new Customer("Yelyzaveta", "yelah2703@hvl.no", 123, PowerAgreementType.NORGESPRICE);
        Customer c2 = new Customer("Lasse", "laaas0000@hvl.no", 456, PowerAgreementType.SPOTPRICE);
        Customer c3 = new Customer("Marina", "fulerovam@gmail.com", 789, PowerAgreementType.POWERSUPPORT);

        customers.addCustomer(c1);
        customers.addCustomer(c2);
        customers.addCustomer(c3);

        //b
        System.out.println(customers.countNonNull());
        System.out.println();

        //c id customer
       Customer funnet = customers.getCustomer(123);
        if(funnet != null){
            System.out.println(funnet);
        } else {
            System.out.println("Ikke funnet");
        }

        //d sette in kunde - no way to implement
        // unless I create a new customer c4
        Customer c4 = new Customer("Dunya", "yevdokiya@gmail.com", 789, PowerAgreementType.SPOTPRICE);
        customers.addCustomer(c4);
        System.out.println(customers.addCustomer(c4));
        System.out.println();


        //e
        Customer removed = customers.removeCustomer(456);
        if(removed != null){
            System.out.println(removed);
        }


        //f
        Customer[] alle = customers.getCustomers();
        for(Customer c : alle) {
            if( c != null ) {
                System.out.println(c);
            }
        }




    }
}
