public class ContaCorrente extends Conta {
    double limite = 500;

    void depositar(double valor) {
        this.saldo += valor;
        System.out.println("Valor depositado em sua Conta Corrente: R$" + valor + "Saldo atual: R$"+ saldo);

    }

    void sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            System.out.println("Valor sacado de Conta Corrente: R$ " + valor + "Saldo atual: R$" + saldo );
        }else if(saldo < valor && saldo + limite >= valor) {
            saldo -= valor;
            System.out.println("Foi utilizado o limite, Saldo atual: R$" + saldo );
        }else {
            System.out.println("Saldo insuficiente para saque. Saldo atual: R$" + saldo);
        }

    }

    public boolean transferir(double valor, Conta destino) {
        if (saldo >= valor) {
            this.saldo = saldo;
            destino.depositar(valor);

            return true;
        }else {
            return false;
        }
    }

    double getSaldo() {
        return saldo;
    }
}
