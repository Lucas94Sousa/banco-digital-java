package edu.banco;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import edu.banco.cliente.Cliente;
import edu.banco.conta.Conta;
import edu.banco.conta.ContaCorrente;
import edu.banco.conta.ContaPoupanca;

public class App {
    static Scanner scanner = new Scanner(System.in);
    static List <Conta> contas = new ArrayList<>();

    public static void main(String[] args) {
        
        telaInicial();

    }

    static void telaInicial() {
        System.out.println(" === Bem vindo ao Banco === ");
        System.out.println("Digite 1 para Entar na sua Conta");
        System.out.println("Digite 2 para criar sua conta");
        int opcao = scanner.nextInt();

        if (opcao == 1) {
            entarConta();
        } else if (opcao == 2) {
            criarConta();
        } else {
            System.out.println("Opção inválida...!");
            telaInicial();
        }
    }

    static void criarConta() {
        System.out.println(" === Criando Conta ===");
        System.out.println("Informe o seu nome: ");
        scanner.skip("\\R?");
        String nome = scanner.nextLine();

        System.out.println("Informe seu cpf: ");
        int cpf = scanner.nextInt();

        System.out.println("Informe seu endereço: ");
        scanner.skip("\\R?");
        String endereco = scanner.nextLine();
        Cliente cliente = new Cliente(nome, cpf, endereco); 

        System.out.println("Digite 1 para criar conta poupança...!");
        System.out.println("Digite 2 para criar conta corrente...!");
        int opcao = scanner.nextInt();

        if (opcao == 1) {
            System.out.println("Informe a senha");
            int senha = scanner.nextInt();
            Conta conta = new ContaPoupanca(cliente, senha);
            contas.add(conta);
            System.out.println("Conta poupança criada com sucesso..!");
            System.out.println("O número da sua conta poupança é: " + conta.getNumero());
            telaInicial();
        } else if (opcao == 2) {
            System.out.println("Informe a senha");
            int senha = scanner.nextInt();
            Conta conta = new ContaCorrente(cliente, senha);
            contas.add(conta);
            System.out.println("Conta corrente criada com sucesso...!");
            System.out.println("O número da sua conta corrente é: " + conta.getNumero());
            telaInicial();
        } else {
            System.out.println("Opção inválida...!");
            telaInicial();
        }
    }

    public static void entarConta(){
        Map<Integer , Conta> map = new HashMap<>();
        
        System.out.println("===============================================");
        System.out.println("============== Banco ==============");
        System.out.println("Informe a sua conta:");
        int numero = scanner.nextInt();
        for (Conta conta : contas) {
            map.put(conta.getNumero(), conta);
        }
        Conta contaEncontrada = map.get(numero);

        if (contaEncontrada != null) {
            System.out.println("Informe a sua senha:");
            int senha = scanner.nextInt();

            if (contaEncontrada.getSenha() == senha) {
                    menuConta(contaEncontrada);
            } else {
                System.out.println("Senha inválida!");
                entarConta();
            }
        }    
    }

    static void menuConta(Conta conta) {
        
        Map<Integer , Conta> map = new HashMap<>();

        System.out.println("========== Olá " + conta.nomeCliente() + " ==========");
        System.out.println("========== Qual operação deseja fazer? ==========");
        System.out.println("Digite 1 para consultar saldo:");
        System.out.println("Digite 2 para sacar dinheiro:");
        System.out.println("Digite 3 para depositar dinheiro:");
        System.out.println("Digite 4 para tranferir dinheiro:");
        System.out.println("Digite 5 para consultar o extrato:");
        System.out.println("Digite 6 para sair:");
        
        int operacao = scanner.nextInt();
    
        switch (operacao) {
            case 1:
                System.out.println("====================================");
                conta.consultarSaldo();
                voltarMenuInicial(conta);
                break;
            case 2:
                System.out.println("====================================");
                System.out.println("Digite o valor que deseja sacar...!");
                double valor = scanner.nextDouble();
                if (conta.getSaldo() >= valor) {
                    conta.sacar(valor);
                    System.out.println("Saque realizado com sucesso...!");
                    conta.consultarSaldo();
                    voltarMenuInicial(conta);
                } else {
                    System.out.println("Saldo insuficiente...!");
                    voltarMenuInicial(conta);
                }
                
                
                break;
            case 3:
                System.out.println("====================================");
                System.out.println("Digite o valor que deseja depositar!");
                valor = scanner.nextDouble();
                conta.depositar(valor);
                System.out.println("Depósito realizado com sucesso...!");
                conta.consultarSaldo();
                voltarMenuInicial(conta);
                
                break;
            case 4:
                System.out.println("====================================");
                System.out.println("Digite o número da conta para transferência...!");
                int numero = scanner.nextInt();
                for (Conta contaTransferir : contas) {
                    map.put(contaTransferir.getNumero(), contaTransferir);
                }

                Conta contaEncontrada = map.get(numero);

                if (contaEncontrada != null) {
                    System.out.println("Digite o valor que deseja transferir!");
                    valor = scanner.nextDouble();

                    if (conta.getSaldo() >= valor) {
                        System.out.println("Digite a senha...!");
                        int senha = scanner.nextInt();

                        if (senha == conta.getSenha()) {
                        conta.transferir(valor, contaEncontrada);
                        conta.consultarSaldo();
                        voltarMenuInicial(conta);
                        } else {
                            System.out.println("Senha inválida...!");
                            voltarMenuInicial(conta);
                        }
                    } else {
                        System.out.println("Saldo insuficiente...!");
                        voltarMenuInicial(conta);
                    }

                } else {
                    System.out.println("Conta não encontrada...!");
                    voltarMenuInicial(conta);
                }     
                break;
            case 5:
                if (conta instanceof ContaPoupanca) {
                    ((ContaPoupanca)conta).imprimirExtratoPoupanca();
                } else if (conta instanceof ContaCorrente) {
                    ((ContaCorrente)conta).imprimirExtratoCorrente();
                }
                voltarMenuInicial(conta);
                break;
            case 6:
                telaInicial();
                break;
            default:
                System.out.println("Opção inválida!");
                menuConta(conta);
                break;
        }
                 
    }

    static void voltarMenuInicial(Conta conta) {
        System.out.println("Deseja realizar outra operação? 1 = sim / 2 = não");
            int operacao = scanner.nextInt();
            if (operacao == 1) {
                    menuConta(conta);
            } else {
                    telaInicial();
            }
    }

}
