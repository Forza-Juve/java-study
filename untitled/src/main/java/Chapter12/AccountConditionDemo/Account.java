package Chapter12.AccountConditionDemo;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Account {
    private double balance;
    private ReentrantLock lock;
    private Condition sufficientFunds;

    public Account(double balance) {
        this.balance = balance;
        this.lock = new ReentrantLock();
        this.sufficientFunds = lock.newCondition();
    }

    public void withdraw(double amount) throws InterruptedException {
        lock.lock();
        try{
            while (amount > balance) {
                System.out.println("余额不足");
                sufficientFunds.await();
            }
            this.balance -= amount;
            System.out.println("取款成功，余额："+getBalance());
        } finally {
            lock.unlock();
        }

    }

    public void deposit(double amount){
        lock.lock();
        try {
            this.balance += amount;
            sufficientFunds.signalAll();
            System.out.println("存款成功，余额："+getBalance());
        } finally {
            lock.unlock();
        }
    }

    public boolean hasWaitingThread() {
        lock.lock();
        try {
            return lock.hasWaiters(sufficientFunds);
        } finally {
            lock.unlock();
        }
    }

    public double getBalance() {
        lock.lock();
        try{
            return balance;
        } finally {
            lock.unlock();
        }
    }
}
