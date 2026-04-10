public class ContaPoupanca extends Conta {

    boolean transferido = false;

    void depositar(double valor) {
        saldo += valor;
        System.out.println("Valor depositado em sua Conta Poupança: R$" + valor + "Saldo atual: R$" + saldo);
    }

    void sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            System.out.println("Valor sacado da Conta Poupança: R$"+ valor + "Saldo atual: R$"+ saldo);
        }else {
            System.out.println("Saldo insuficiente para sacar. Saldo atual: R$" + saldo);
        }
    }

    public boolean transferir(double valor, Conta destino) {
        if (saldo <= valor) {
            this.saldo = saldo;
            destino.depositar(valor);
            System.out.println("Valor transferido da conta corrente: R$"+ valor + "Saldo atual: R$"+ saldo);
            return true;
        }else {
            System.out.println("Saldo insuficiente para sacar. Saldo atual: R$" + saldo);
            return false;
        }
    }

    double getSaldo() {
        return saldo;
    }

    String getTitular() {
        return titular;
    }
}
