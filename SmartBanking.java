
class SmartBanking
{
    double balance;

    // Default constructor
    SmartBanking()
    {
        balance = 0;
    }

    // Parameterized constructor
    SmartBanking(double balance)
    {
        this.balance = balance;
    }

    // Method 1: Bank transfer
    void transferFund(long accountNumber, double amount)
    {
        if(amount <= balance)
        {
            balance = balance - amount;

            System.out.println("Bank Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transferred Amount: " + amount);
            System.out.println("No Transaction Fee");
        }
        else
        {
            System.out.println("Insufficient Balance");
        }
    }

    // Method 2: UPI transfer
    void transferFund(String upiId, double amount)
    {
        if(amount > 100000)
        {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum Limit is Rs.100000");
        }
        else if(amount <= balance)
        {
            balance = balance - amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Transferred Amount: " + amount);
        }
        else
        {
            System.out.println("Insufficient Balance");
        }
    }

    // Method 3: Immediate or Standard transfer
    void transferFund(long accountNumber, double amount,
                      boolean isImmediate)
    {
        if(isImmediate == true)
        {
            System.out.println("Immediate Transfer");
            transferFund(accountNumber, amount);
        }
        else
        {
            double gst = amount * 18 / 100;

            if(amount + gst <= balance)
            {
                balance = balance - gst;

                System.out.println("GST Deducted: " + gst);
                System.out.println("Standard Transfer");

                transferFund(accountNumber, amount);
            }
            else
            {
                System.out.println("Insufficient Balance");
            }
        }
    }

    public static void main(String args[])
    {
        SmartBanking obj = new SmartBanking(200000);

        System.out.println("Initial Balance: " + obj.balance);

        System.out.println("\n--- Bank Transfer ---");
        obj.transferFund(123456789L, 10000);

        System.out.println("\n--- UPI Transfer ---");
        obj.transferFund("anishka@upi", 20000);

        System.out.println("\n--- Immediate Transfer ---");
        obj.transferFund(987654321L, 5000, true);

        System.out.println("\n--- Standard Transfer ---");
        obj.transferFund(987654321L, 5000, false);

        System.out.println("\nFinal Balance: " + obj.balance);
    }
}
