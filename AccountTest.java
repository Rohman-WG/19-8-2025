public class AccountTest {
     public static void main(String[] args) {
  SavingAccount sa0001 = new SavingAccount();
       sa0001.balance = 1000;
        sa0001.name = "Rohman";
        sa0001.displayCustomer();

        System.out.println("");

        SavingAccount sa0002 = new SavingAccount();
        sa0002.balance = 2000;
        sa0002.name = "Billy";
        sa0002.displayCustomer();

        System.out.println("");

        SavingAccount sa0003 = new SavingAccount();
        sa0003.balance = 3000;
        sa0003.name = "Ryu";
        sa0003.displayCustomer();
}
}