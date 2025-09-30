import java.util.Scanner;

public class Zadanie3 {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        Scanner n = new Scanner(System.in);
        System.out.println("Сколько положите в банкомат: ");
        long pol = n.nextLong();

        bankAccount.setMoneyAmount(pol);// передайте в банкомат сумму на счету
        System.out.println("Количество денег на счету - " +bankAccount.getMoneyAmount() + " р.");
        System.out.println("Сколько снимете с банкомата: ");
        pol = n.nextLong();

        System.out.println("Со счёта снято "+ pol );
        bankAccount.vivodMoneyAmount(pol);// вызовите метод вывода средств
        System.out.println("Количество денег на счету - " + bankAccount.getMoneyAmount() + " р.");
    }
}