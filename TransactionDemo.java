import transaction.Account;
import reports.TransactionReport;

class TransactionDemo
{
    public static void main(String args[])
    {
        Account a = new Account(101, 5000);

        a.display();

        a.deposit(2000);

        a.withdraw(1000);

        TransactionReport r = new TransactionReport();

        r.generateReport(a);
    }
}

