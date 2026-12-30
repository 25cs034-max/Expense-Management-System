

Skip to content
Using Dr.N.G.P. Institute of Technology Mail with screen readers
Enable desktop notifications for Dr.N.G.P. Institute of Technology Mail.
   OK  No thanks

Conversations
 
Program Policies
Powered by Google
Last account activity: 0 minutes ago
Details
	
Pause mobile notifications while you're using this device
To pause Chat mobile notifications while you’re active on this device, allow your browser to detect if you’re active or away. Click Continue and then Allow when prompted by your browser.

Entity.java
100%
import java.io.Serializable;

class Expense implements Serializable {

    private static final long serialVersionUID = 1L;

    private int transactionId;
    private String referenceCode;
    private String description;
    private double amount;

    // Constructor

    public Expense(int transactionId, String referenceCode,
                   String description, double amount) {

        this.transactionId = transactionId;
        this.referenceCode = referenceCode;
        this.description = description;
        this.amount = amount;
    }

    // Getters

    public int getTransactionId() {
        return transactionId;
    }

    public String getReferenceCode() {
        return referenceCode;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    // toString()

    public String toString() {
        return transactionId + "     " +
               referenceCode + "     " +
               description + "     " +
               amount;
    }
}
Displaying Entity.java.