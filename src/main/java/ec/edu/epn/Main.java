package ec.edu.epn;

import ec.edu.epn.excepciones.MontoInvalidoException;
import ec.edu.epn.excepciones.SaldoInsuficienteException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CuentaAhorros ahorro =null;
        CuentaCorriente corriente =null;
        try {
            ahorro =new CuentaAhorros("1234","Karla Valencia",200);
            corriente =new CuentaCorriente("5678","Manuel Lopez",1000);

            System.out.println("==CUENTA DE AHORROS===");
            ahorro.depositar(300);
            ahorro.retirar(450);
            System.out.println("==CUENTA CORRIENTE===");
            corriente.retirar(1200);
            corriente.transferir(300,"9876");

            System.out.println("==SALDOS FINALES==");
            System.out.println("Cuenta de Ahorros:$ "+ ahorro.consultarSaldo());
            System.out.println("Cuenta Corriente :$ "+ corriente.consultarSaldo());
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }catch (MontoInvalidoException m){
            System.out.println(m.getMessage());
        }catch (SaldoInsuficienteException s){
            System.out.println(s.getMessage());
        }

        System.out.println("==PRUEBAS DE EXCEPCIONES==");
        try {
            ahorro =new CuentaAhorros("1234","",120);
        }catch (IllegalArgumentException e){
            System.out.println("[IllegalArgumentException]"+e.getMessage());
        }

        try {
            corriente =new CuentaCorriente("12AB","Juan Aguilar",500);
        }catch (IllegalArgumentException e){
            System.out.println("[IllegalArgumentException]"+e.getMessage());
        }

        try {
            ahorro =new CuentaAhorros("1234","Samuel Yunda",45);
            ahorro.depositar(-50);
        }catch (MontoInvalidoException e){
            System.out.println("[MontoInvalidoException]"+e.getMessage());
        }

        try {
            ahorro =new CuentaAhorros("1234","Jairo Vasquez",45);
            ahorro.retirar(1000);
        }catch (SaldoInsuficienteException e){
            System.out.println("[SaldoInsuficienteException]"+e.getMessage());
        }finally {
            System.out.println("Saldo ahorros sin cambios: $" + ahorro.consultarSaldo());
        }

        try {
            corriente =new CuentaCorriente("1234","Carlos Almeida",650);
            corriente.retirar(1);
        }catch (SaldoInsuficienteException e){
            System.out.println("[SaldoInsuficienteException]"+e.getMessage());
        }

        try {
            corriente =new CuentaCorriente("5678","Franco Salcedo",560);
            corriente.transferir(10,"5678");
        }catch (IllegalArgumentException e){
            System.out.println("[IllegalArgumentException]"+e.getMessage());
        }catch (SaldoInsuficienteException e){
            System.out.println("[SaldoInsuficienteException]"+e.getMessage());
        }

        System.out.println("Fin del programa");
    }
}