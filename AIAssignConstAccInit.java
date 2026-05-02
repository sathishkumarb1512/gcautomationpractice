public class AIAssignConstAccInit extends AIAssignConstBankAcc{
    public void AIAssignConstBankAcc(String AccountHolderName, String AccountNumber, String BankName, int Balance){
        this.AccountHolderName = AccountHolderName;
        this.AccountNumber = AccountNumber;
        this.BankName = BankName;
        this.Balance = Balance;
        System.out.println("Account Details:");
        System.out.println("================");
        System.out.println("Account Holder Name: " + AccountHolderName);
        System.out.println("Account Number: " + AccountNumber);
        System.out.println("Bank Name: " + BankName);
        System.out.println("Balance: " + Balance);
    }

}
