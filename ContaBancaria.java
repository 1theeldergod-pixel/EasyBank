public class ContaBancaria {

    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void exibirExtrato(){
        System.out.println("Titular: " + titular + " | Saldo: R$ "+ saldo);
    }
}