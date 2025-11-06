package maratonajava.java.javacore.Zgenerics.test;

import maratonajava.java.javacore.Zgenerics.dominio.Barco;
import maratonajava.java.javacore.Zgenerics.dominio.Carro;
import maratonajava.java.javacore.Zgenerics.service.BarcoRentavelService;
import maratonajava.java.javacore.Zgenerics.service.CarroRentavelService;
import maratonajava.java.javacore.Zgenerics.service.RentalService;

import java.util.ArrayList;
import java.util.List;

public class ClasseGenericaTest03 {
    public static void main(String[] args) {
        List<Carro> carrosDisponiveis = new ArrayList<>(List.of(new Carro("BMW"), new Carro("Audi")));
        List<Barco> barcosDisponiveis = new ArrayList<>(List.of(new Barco("Lancha"), new Barco("Iate")));
        RentalService<Carro> rentalServiceCarro = new RentalService<>(carrosDisponiveis);
        CarroRentavelService carroRentavelService = new CarroRentavelService();
        Carro carro = rentalServiceCarro.buscarObjetoDisponivel();
        System.out.println("Usando o carro por um mês...");
        rentalServiceCarro.retornarObjetoAlugado(carro);

        System.out.println("--------------------------------------------------");

        RentalService<Barco> rentalServiceBarco = new RentalService<>(barcosDisponiveis);
        Barco barco = rentalServiceBarco.buscarObjetoDisponivel();
        System.out.println("Usando o carro por um mês...");
        rentalServiceBarco.retornarObjetoAlugado(barco);

    }
}
