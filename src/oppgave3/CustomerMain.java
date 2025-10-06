package oppgave3;

public class CustomerMain {
    public static void main(String[] args) {


        System.out.println("==============");
        System.out.println("OPPGAVE 3");
        System.out.println("==============");
        System.out.println();

        /*
        TODO

         Write code that creates a Customer object and teste the methods implemented in the class

        */

        Customer customer1 = new Customer("Yelyzaveta", "yelah2703@hvl.no", 123, PowerAgreementType.NORGESPRICE);
        Customer customer2 = new Customer("Lasse", "laaas0000@hvl.no", 456, PowerAgreementType.SPOTPRICE);
        Customer customer3 = new Customer("Marina", "fulerovam@gmail.com", 789, PowerAgreementType.POWERSUPPORT);

        // get id method calling for the object customer 1 - pattern is the same
        customer1.getCustomer_id();
        System.out.println(customer1.getCustomer_id());

        customer2.getEmail();
        System.out.println(customer2.getEmail());

        customer3.getAgreement();
        System.out.println(customer3.getAgreement());

        customer1.setCustomer_id(666);
        System.out.println(customer1.getCustomer_id()); //works


        customer2.setAgreement(PowerAgreementType.NORGESPRICE);
        System.out.println(customer2.getAgreement());

        customer3.setEmail("marinafulerova@gmail.com");
        System.out.println(customer3.getEmail());
    }
}
