public class Cliente {
    private String nome;
    private String cpf;
    private Conta contaPoupanca;
    private Conta contaCorrente;

    public Cliente() {}

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.contaPoupanca = new ContaPoupanca();
        this.contaCorrente = new ContaCorrente();
    }

    public String getNome() { return nome; }
    public String getCpf()  { return cpf; }


    public Conta getContaPoupanca() { return contaPoupanca; }
    public Conta getContaCorrente() { return contaCorrente; }

    public void mostrar() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Tipo de Conta: " + contaPoupanca.getClass().getSimpleName());
        System.out.println("Saldo: R$ " + contaPoupanca.getSaldo());
        System.out.println("Tipo de Conta: " + contaCorrente.getClass().getSimpleName());
        System.out.println("Saldo: R$ " + contaCorrente.getSaldo());
        System.out.println("-----------------------------------------------------------------------");
    }
}