package maratonajava.java.javacore.ZZFthreads.test;

import maratonajava.java.javacore.ZZFthreads.dominio.Account;

public class ThreadsAccountTest01 implements Runnable {
    private Account account = new Account();

    public static void main(String[] args) {
     ThreadsAccountTest01 threadsAccountTest01 = new ThreadsAccountTest01();
     Thread t1 = new Thread(threadsAccountTest01, "Guilherme");
     Thread t2 = new Thread(threadsAccountTest01, "Vitoria");
     t1.start();
     t2.start();
    }

    public void run() {
        for(int i = 0; i < 5; i++) {
            withdrawal(10);
            if(account.getBalance() < 0) {
                System.out.println("Oh no!");
            }
        }
    }
    private synchronized void withdrawal(int amount){ //Syncrinuzed faz com que apenas uma thread execute o método por vez
        if(account.getBalance() >= amount) {
            System.out.println(getThreadName() + " is going to withdraw");
            account.withdrawal(amount);
            System.out.println(getThreadName() + " completed the withdrawal" + " Balance: " + account.getBalance());
        } else {
            System.out.println("Not enough money for " + getThreadName() + " to withdraw. Balance: " + account.getBalance());
        }
    }

    private static String getThreadName() {
        return Thread.currentThread().getName();
    }

}
