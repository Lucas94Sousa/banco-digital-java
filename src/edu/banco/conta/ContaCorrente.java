package edu.banco.conta;

import edu.banco.cliente.Cliente;

public class ContaCorrente extends Conta {

    public ContaCorrente(Cliente cliente , int senha) {
        super(cliente, senha);
    }
    
    public void imprimirExtratoCorrente(){
        System.out.println("=== Extrato Conta Corrente ===");
		super.imprimirInfosComuns();
    }
}
