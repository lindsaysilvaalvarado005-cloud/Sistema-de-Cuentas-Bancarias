package ec.edu.epn;

import ec.edu.epn.excepciones.MontoInvalidoException;
import ec.edu.epn.excepciones.SaldoInsuficienteException;
import ec.edu.epn.interfaces.OperacionesBancarias;

public class CuentaAhorros implements OperacionesBancarias {
    private static final double SALDO_MINIMO_SIN_COMISION = 100;
    private static final double COMISION = 5;
    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaAhorros(String numeroCuenta, String titular, double saldoInicial) {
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
        if (numeroCuenta == null || numeroCuenta.length() != 4 ) {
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
            throw new MontoInvalidoException("Monto invalido.Debe ser mayor a cero: $"+monto);
        }
    }
    @Override
    public void retirar(double monto) throws SaldoInsuficienteException {
        validarMonto(monto); // lanza MontoInvalidoException si monto <= 0
        double comision = (saldo - monto < SALDO_MINIMO_SIN_COMISION)
                ? COMISION : 0;
        if (saldo - monto - comision < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente en cuenta "
                    + numeroCuenta + ": saldo $" + saldo + ", se requieren $"
                    + (monto + comision) + " (incluye comision)");
        }
        saldo -= monto;

        System.out.println("Retiro: $"+monto+"- Saldo: $"+saldo);
        if(comision>0){
            saldo-=comision;
            System.out.println("Comision aplicada: $"+comision+"- Saldo:$"+saldo);
        }

    }
    @Override
    public double consultarSaldo() {
        return saldo;
    }
}
