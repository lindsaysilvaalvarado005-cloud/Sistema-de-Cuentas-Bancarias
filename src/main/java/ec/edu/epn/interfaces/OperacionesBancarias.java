package ec.edu.epn.interfaces;

import ec.edu.epn.excepciones.SaldoInsuficienteException;

public interface OperacionesBancarias {
    void depositar(double monto) ;
    void retirar(double monto) throws SaldoInsuficienteException;
    double consultarSaldo();
}
