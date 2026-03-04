package application;

import model.entities.Account;
import model.exceptions.BusinessException;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe os dados da conta:");
        System.out.print("Número da conta: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Titular da conta: ");
        String name = sc.nextLine();
        System.out.print("Saldo inicial: ");
        double balance = sc.nextDouble();
        System.out.print("Defina o limite de saque: ");
        double withdrawLimit = sc.nextDouble();
        Account account = new Account(number, name, balance, withdrawLimit);
        System.out.println();

        System.out.print("Informe o valor para saque: ");
        double amount = sc.nextDouble();

        try {
            account.withdraw(amount);
            System.out.printf("Novo salado: %.2f", account.getBalance());
        }
        catch (BusinessException e){
            System.out.println(e.getMessage());
        }
    }
}