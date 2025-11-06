package maratonajava.java.javacore.ZZFthreads.dominio;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Members {
    private final Queue<String> emails = new ArrayBlockingQueue<>(10);//Queue é uma interface para filas, ArrayBlockingQueue é uma implementação de Queue
    private boolean open = true;

    public boolean isOpen() {
        return open;
    }

    public int pendingEmails() {
        synchronized (emails) {
            return emails.size();
        }
    }

    public void addMemberEmail(String email) {
        synchronized (emails) {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " adicionou email para a lista!");
            this.emails.add(email);
            this.emails.notifyAll();
            //TODO voltar quando a thread estiver esperando
        }
    }

    public String retrieveEmail() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " está checando se há emails.");
        synchronized (this.emails) {
            while (this.emails.size() == 0) {
                if (!open) break;
                System.out.println(Thread.currentThread().getName() + " não tem emails disponiveis na lista, entrando em modo de espera.");
                this.emails.wait(); //wait faz a thread entrar em modo de espera
            }
            return this.emails.poll();
        }
    }

    public void close() {
        open = false;
        synchronized (this.emails) {
            System.out.println(Thread.currentThread().getName() + " notificando todas as threads que a lista de emails está fechada!");
            this.emails.notifyAll();
        }
    }
}
