package br.com.infnet.ex01;

public class BancoFuncoes {

    public static double depositar(double saldo, double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("Depósito negativo não permitido");
        }
        return saldo + valor;
    }
}