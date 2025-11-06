package maratonajava.java.javacore.Kenum.dominio;

public class Cliente {

    private String nome;
    private TipoCliente tipoCliente;
    private TipoPagamento tipoPagamento;

    public Cliente(String nome, TipoCliente tipoCliente, TipoPagamento tipoPagamento) {
        this.nome = nome;
        this.tipoCliente = tipoCliente;
        this.tipoPagamento = tipoPagamento;
    }

    @Override
    public String toString() {
        return "Nome do Cliente = " + nome +
                ", Tipo Cliente = " + tipoCliente.getNomeRelatorio() +
                ", Tipo Cliente Int = " + tipoCliente.getValor() +
                ", Tipo Pagamento = " + tipoPagamento +
                '}';
    }
}
