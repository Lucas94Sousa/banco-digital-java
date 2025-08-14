package edu.banco.conta;

import edu.banco.cliente.Cliente;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(Cliente cliente, int senha) {
        super(cliente, senha);
        
    }

     public void imprimirExtratoPoupanca(){
        System.out.println("=== Extrato Conta Poupança ===");
		super.imprimirInfosComuns();
    }
    
}
