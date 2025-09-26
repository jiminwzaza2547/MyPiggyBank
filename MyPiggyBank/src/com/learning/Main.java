package com.learning;

public class Main {
    public static void main(String[] args) {
        PiggyBank nongPorjai = new PiggyBank("น้องพอใจ");
        nongPorjai.showMoney();
        nongPorjai.addMoney(20);
        nongPorjai.addMoney(50);
        nongPorjai.showMoney();
    }
}
