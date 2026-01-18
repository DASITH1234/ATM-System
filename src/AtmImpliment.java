import java.util.HashMap;
import java.util.Map;

public class AtmImpliment implements ATMInterface{

    ATM atm = new ATM();
    Map<Double,String> ministmt = new HashMap<>();
    @Override
    public void viewBalance() {
        System.out.println("Available Balance is: "+ atm.getBalance());
        System.out.println("");
    }

    @Override
    public void withdrawAmount(double withdrawAmount) {
        if(withdrawAmount<=atm.getBalance()){
            ministmt.put(withdrawAmount, "Withdrawn Amount");
            System.out.println("\nCollect the Cash: "+ withdrawAmount);
            atm.setBalance(atm.getBalance()-withdrawAmount);
            viewBalance();
        }
        else{
            System.out.println("Insufficient Balance!\n");
        }

    }

    @Override
    public void depositAmount(double depositAmount) {
        ministmt.put(depositAmount, "Deposited Amount");
        System.out.println("\nDeposit Amount is: "+ depositAmount);
        System.out.println("Deposited Successfully!!");
        atm.setBalance(atm.getBalance() + depositAmount);
        viewBalance();
    }

    @Override
    public void viewMiniStatement() {
        System.out.println("");
        System.out.println("----------Mini Statement----------");
        for(Map.Entry<Double, String>m : ministmt.entrySet()){
            System.out.println((m.getKey() + ": " + m.getValue()));
        }
        System.out.println("----------------------------------");
    }
}
