package Chapter12.UnsafeBankDemo;

import java.util.Arrays;

public class Bank {
    private final double[] account;

    Bank(int accountCount, double initialBalance){
        this.account = new double[accountCount];
        Arrays.fill(account,initialBalance);
    }

    public void transfer(int from, int to, double amount) throws InterruptedException {
        if (amount > account[from]) return;
        account[from] -= amount;
        Thread.sleep(100);
        account[to] += amount;
    }

    public double getTotalBalance(){
        double totalBalance = 0;
        for(double balance : account){
          totalBalance += balance;
        }
        return totalBalance;
    }
}
