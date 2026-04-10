public class HistoricoTransacao {
    private String origem;
    private String destino;
    private double valor;

    public HistoricoTransacao(String origem, String destino, double valor) {
        this.origem  = origem;
        this.destino = destino;
        this.valor   = valor;
    }

    public String getOrigem()  { return origem; }
    public String getDestino() { return destino; }
    public double getValor()   { return valor; }
}