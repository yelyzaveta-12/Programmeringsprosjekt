package oppgave3;

public class Customer {

    String name;
    String email;
    int customer_id;
    PowerAgreementType agreement;

        public Customer(String name, String email, int customer_id, PowerAgreementType agreement) {

            this.name = name;
            this.email = email;
            this.customer_id = customer_id;
            this.agreement = agreement;
        }

        // TODO - getter/setter methods for all objectvariables
    public String getName() {
            return name;
    }
    public String getEmail() {
            return email;
    }
    public int getCustomer_id() {
            return customer_id;
    }
    public PowerAgreementType getAgreement() {
            return agreement;
    }

    public void setName(String name) {
            this.name = name;
    }
    public void setEmail(String email) {
            this.email = email;
    }
    public void setCustomer_id(int customer_id) {
            this.customer_id = customer_id;
    }
    public void setAgreement(PowerAgreementType agreement) {
            this.agreement = agreement;
    }

    // TODO - toString method
    @Override
    public String toString() {
        return "Customer's name = " + name +
                ", email='" + email +
                ", customer_id=" + customer_id +
                ", agreement=" + agreement;
    }

    }

