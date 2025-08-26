package ru.netology.service;

public class CashbackHackService {
    private final int boundary = 1000;

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    private int amount;

    public int remain(int amount) {
        return boundary - amount % boundary;
    }
}
