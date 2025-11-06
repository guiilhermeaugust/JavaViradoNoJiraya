package maratonajava.java.javacore.ZZFthreads.test;

import maratonajava.java.javacore.ZZFthreads.dominio.Members;
import maratonajava.java.javacore.ZZFthreads.service.EmailDeliveryService;

import javax.swing.*;

public class EmailDeliveryTest01 {
    public static void main(String[] args) {
        Members members = new Members();
        Thread jiraya = new Thread(new EmailDeliveryService(members), "jiraya");
        Thread goku = new Thread(new EmailDeliveryService(members), "goku");
        jiraya.start();
        goku.start();
        while (true) {
            String email = JOptionPane.showInputDialog("Entre com seu Email:");
            if (email == null || email.isEmpty()) {
                members.close();
                break;
            }
            members.addMemberEmail(email);
        }
    }
}
