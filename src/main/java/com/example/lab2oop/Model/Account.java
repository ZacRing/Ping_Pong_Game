package com.example.lab2oop.Model;

public class Account<T> {
    //<T> is a Generic data Type -> could be any type decided on creation
    T info;
    double balance;

    public Account(T info, double balance) {
        this.info = info;
        this.balance = balance;
    }

    public T getInfo() {
        return info;
    }

    public void setInfo(T info) {
        this.info = info;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
