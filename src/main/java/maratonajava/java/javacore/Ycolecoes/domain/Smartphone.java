package maratonajava.java.javacore.Ycolecoes.domain;

public class Smartphone {
    private String serialNumber;
    private String marca;

    public Smartphone(String serialNumber, String marca) {
        this.serialNumber = serialNumber;
        this.marca = marca;
    }
    //Regras: Ele tem q ser Reflexivo: x.equals(x) tem que ser true para tudo que for diferente de NULL
    //Simétrico: para x e y diferentes de NULL, se x.equals(y) == true, logo y.equals(x) == true
    //Transitividade: para x, y, z diferentes de NULL, se x.equals(z) == true, logo y.equals(x) == true logo, y.equals(z) == true
    //Consistente: x.equals(x) sempre retorna true se x for diferente de NULL
    // para x diferente de NULL, x.equals(null) tem que retornar false
    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(this == obj) return true;
        if(this.getClass() != obj.getClass()) return false;
        Smartphone smartphone = (Smartphone) obj;
        return serialNumber != null && serialNumber.equals(smartphone.serialNumber);
    }

    //se x.equals(y) == true, y.hashcode() == x.hashCode()
    //y.hashCode() == x.hashCode() não necessariamente o equals de y.equals(x) tem q ser true
    //x.equals(y) == false
    //y.hashCode() != x.hashCode() x.equals(y) deverá ser false
    @Override
    public int hashCode() {
        return serialNumber == null ? 0 : this.serialNumber.hashCode();
    }

    @Override
    public String toString() {
        return "Smartphone{" +
                "serialNumber='" + serialNumber + '\'' +
                ", marca='" + marca + '\'' +
                '}';
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
