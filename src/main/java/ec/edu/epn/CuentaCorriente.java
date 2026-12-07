package ec.edu.epn;

import ec.edu.epn.excepciones.MontoInvalidoException;
import ec.edu.epn.excepciones.SaldoInsuficienteException;
import ec.edu.epn.interfaces.OperacionesBancarias;
import ec.edu.epn.interfaces.Transferible;

public class CuentaCorriente implements OperacionesBancarias, Transferible {
    private String numeroCuenta;
    private String titular;
    private double saldo;
    private static final double SOBREGIRO= -500;

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {
       setNumeroCuenta(numeroCuenta);
       setTitular(titular);
        if(saldoInicial<0){
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo: " + saldoInicial);
        }
        this.saldo=saldoInicial;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.length() != 4) {
            throw new IllegalArgumentException("El numero de cuenta debe tener 4 digitos: " + numeroCuenta);
        }
        try {
            Integer.parseInt(numeroCuenta);
            this.numeroCuenta = numeroCuenta;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El numero de cuenta debe tener 4 digitos: " + numeroCuenta);
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if(titular==null || titular.isBlank()){
            throw new IllegalArgumentException("El titular no puede estar vacio.");
        }
        this.titular = titular;
    }

    @Override
    public void depositar(double monto) {
        validarMonto(monto);
        saldo+=monto;
        System.out.println("Deposito: $"+monto+"- Saldo: $"+saldo);
    }

    public void validarMonto(double monto){
        if(monto<=0){
            throw new MontoInvalidoException("El monto debe ser mayor que cero:  $"+monto);
        }
    }


    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        validarMonto(monto);
        if(saldo - monto<SOBREGIRO){
            throw new SaldoInsuficienteException("Sobregiro excedido  en cuenta "
                    + numeroCuenta + ": saldo $" + saldo + ", limite  $"
                    + SOBREGIRO);
        }
        saldo -= monto;
        if(saldo<0){
            System.out.println("Retiro: $" + monto + " - Saldo: $" + saldo + " (Sobregiro usado)");
        }

    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }

    @Override
    public void transferir(double monto, String cuentaDestino) throws SaldoInsuficienteException {
        validarMonto(monto);
        if (cuentaDestino == null || cuentaDestino.length() != 4) {
            throw new IllegalArgumentException("El numero de cuenta destino debe tener 4 digitos: " + cuentaDestino);
        }
        try {
            Integer.parseInt(cuentaDestino);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El numero de cuenta destino debe tener 4 digitos: " + cuentaDestino);
        }
        if (cuentaDestino.equals(numeroCuenta)) {
            throw new IllegalArgumentException("No se puede transferir a la misma cuenta");
        }
        if (saldo - monto < SOBREGIRO) {
            throw new SaldoInsuficienteException("Sobregiro excedido en cuenta "
                    + numeroCuenta + ": saldo $" + saldo + ", limite $"
                    + SOBREGIRO);
        }
        saldo -= monto;
        System.out.println("Transferencia: $" + monto + " a cuenta " + cuentaDestino + " - Saldo: $" + saldo);
    }
}
