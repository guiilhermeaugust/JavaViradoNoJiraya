package maratonajava.java.javacore.Minterfaces.dominio;

public class DataBaseLoader implements DataLoader, DataRemover {
    //Modificadores de acessos - Mais restritivo para o mais liberal!
    //private -> default -> protected -> public
    @Override
    public void load() {
        System.out.println("Carregando dados do BD!");
    }

    @Override
    public void remove() {
        System.out.println("Removendo do banco de dados");
    }

    @Override
    public void checkPermission() {
        System.out.println("Checando permissões do banco de dados");
    }
    public static void retriveMaxDataSize() {
        System.out.println("Dentro do retriveMaxDataSize da classe DataBaseLoader");
    }
}
