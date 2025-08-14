package edu.banco.conta;

import edu.banco.cliente.Cliente;

public class Conta {
    
    private static int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL_CONTA = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected int senha;
    protected Cliente cliente;

    public Conta(Cliente cliente, int senha) {
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL_CONTA ++;
        this.cliente = cliente;
        this.senha = senha;
    }

    public void sacar(double valor) {
        saldo -= valor;    
    }

     public  void depositar(double valor){
        saldo += valor;
    }

    public void transferir(double valor, Conta contaDestino){
        this.sacar(valor);
        contaDestino.depositar(valor);
        System.out.println("Transferência realizada com sucesso para! " + contaDestino.cliente.getNome());
    
    }

    public  void consultarSaldo(){
        System.out.println("Saldo atual: R$" + this.saldo);
    }

    public String nomeCliente() {
        return this.cliente.getNome();
    }

    protected void imprimirInfosComuns() {
		System.out.println(String.format("Titular: %s", this.cliente.getNome()));
		System.out.println(String.format("Agencia: %d", this.agencia));
		System.out.println(String.format("Numero: %d", this.numero));
		System.out.println(String.format("Saldo: %.2f", this.saldo));
	}

    public int getSenha() {
        return senha;
    }

    public void setSenha(int senha) {
        this.senha = senha;
    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }
    
}
