package maratonajava.java.introducao;

public class Aula06EstruturaDeRepeticao04 {
    //DADO O VALOR DE UM CARRO, DESCUBRA EM QUANTAS X ELE PODE SER PARCELADO
    // CONDIÇÃO valorParcela >= 1000
    // O continue faz o inverso do break
    public static void main(String[] args) {
        double valorTotal = 30000;

        for (int parcela = (int) valorTotal; parcela >= 1 ; parcela--){
         double valorParcela = valorTotal / parcela;
         if(valorParcela < 1000){
             continue;
         }
            System.out.println("Parcela " + parcela + " R$ " + valorParcela);
        }
    }
}
