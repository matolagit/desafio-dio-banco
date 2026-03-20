public class Main {
    public static void main(String[] args) {
        Cliente nome = new Cliente();
        nome.setNome("Nome");
        nome.setDocumento("555.333.103-23");

        Conta cc = new ContaCorrente(nome);
        Conta cp = new ContaPoupanca(nome);

        cc.depositar(100);
        cc.transferir(100, cp);

        cc.imprimirExtrato();
        cp.imprimirExtrato();
    }
}
