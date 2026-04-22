package com.xy.test;

public class Account {

    private Object lock;
    private int balance;

    private Account(){};

    public Account(Object lock) {
        this.lock = lock;
    }

    void transfer(Account target, int amount) {
        synchronized (lock) {
            if (this.balance > amount){
                this.balance -= amount;
                target.balance += amount;
            }
        }
    }

    void transfer1(Account target, int amount) {
        synchronized (Account.class) {
            if (this.balance > amount){
                this.balance -= amount;
                target.balance += amount;
            }
        }
    }
}
