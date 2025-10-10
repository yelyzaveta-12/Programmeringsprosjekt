package oppgave4;

import oppgave3.Customer;

public class Customers {

    // Objektvariabel - array Customer of customers
    private Customer[] customers; // aka, table of my customers from oppgave3

    // a) Complete constructor (konstruktør)
    public Customers(int size) {

        customers = new Customer[size];
    }

    // b) count number of non-null references
    // (telle antall kunder)
    public int countNonNull() {

        int count = 0;
        for(int i = 0; i < customers.length; i++) {
            if(customers[i] != null) { //if cusromers i ikke null then increment count
                count++; // i count non-nulls and that's why != (good)
            }
        }

        // eller

        // Utvidet før-løkke
        for(Customer c : customers){
            if(c != null) {
                count++;
            }
        }
        return count;
    }

    // c) return reference to customer with given id (if exists)
    // (hente kunde)
    public Customer getCustomer(int customer_id) {

        // Utvidet før-løkke
        for(Customer c : customers) {
            if(c != null && c.getCustomer_id() == customer_id) {
                return c;
            }
        }
        return null;
    }

    // d) add a customer to the reference table
    // (Sette inn kunde - add a customer)
    public boolean addCustomer(Customer c) {

       //boolean variable noted
        for (int i = 0; i < customers.length; i++) {
            if(customers[i] == null) {
                customers[i] = c;
                return true;
            }
        }
        return false;
    }

    // e) remove customer with given id from reference table
    // (Slette kunde - like "delete" customer)
    public Customer removeCustomer(int customer_id) {

        //boolean again
        for(int i = 0; i < customers.length; i++) {
            Customer c = customers[i];
            if( c != null && c.getCustomer_id() == customer_id) {
                customers[i] = null;
                return c;
            }
        }
        return null;
    }

    // f) return reference table with all customers
    // (Kunde referanstabell)
    public Customer[] getCustomers() {

        Customer[] referance = new Customer[customers.length];
        for(int i = 0; i < customers.length; i++) {
            referance[i] = customers[i];
        }

        return customers;
    }
}

