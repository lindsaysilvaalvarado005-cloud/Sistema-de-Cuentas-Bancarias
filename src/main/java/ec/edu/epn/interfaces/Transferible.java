package ec.edu.epn.interfaces;

import ec.edu.epn.excepciones.SaldoInsuficienteException;

public interface Transferible {
    void transferir(double monto,String cuentaDestino)throws SaldoInsuficienteException;
}
