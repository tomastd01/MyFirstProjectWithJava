package calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int bubblegum, toffee, iceCream, milkChoc, doughnut, pancake,
                totalIncome, staffExp, otherExp, netIncome;

        bubblegum = 202;
        toffee = 118;
        iceCream = 2250;
        milkChoc = 1680;
        doughnut = 1075;
        pancake = 80;

        totalIncome = bubblegum + toffee + iceCream + milkChoc + doughnut + pancake;

        String earnedMsg = String.format("Earned amount:%nBubblegum: $%d%nToffee: $%d%nIce cream: $%d%nMilk chocolate: $%d%nDoughnut: $%d%nPancake: $%d%n%nIncome: $%d%n",
                bubblegum, toffee,  iceCream, milkChoc, doughnut, pancake, totalIncome);

        System.out.println(earnedMsg);

        Scanner input = new Scanner(System.in);
        System.out.println("Staff expenses:");
        staffExp = input.nextInt();
        System.out.println("Other expenses:");
        otherExp = input.nextInt();

        netIncome = totalIncome - staffExp - otherExp;
        System.out.printf("Net income: $%d%n", netIncome);
    }
}