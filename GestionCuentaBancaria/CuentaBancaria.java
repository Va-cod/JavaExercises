import javax.swing.*;

public class CuentaBancaria {
    private String numeroCuenta;
    private String nombreTitular;
    private double saldo;
    private boolean isActiva = true;

    public CuentaBancaria(String numeroCuenta, String nombreTitular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.nombreTitular = nombreTitular;
        setSaldo(saldoInicial);
    }

    public String getNumeroCuenta(){
        return numeroCuenta;
    }

    public String getNombreTitular(){
        return  nombreTitular;
    }

    public double getSaldo(){
        return saldo;
    }

    public boolean isActiva(){
        return  isActiva;
    }

    public void setIsActiva(boolean isActiva){
        this.isActiva = isActiva;
    }

    public void setSaldo(double saldo){
        if (saldo > 0){
            this.saldo = saldo;
        }
    }

    public boolean consignar(double cantidad){
        if (isActiva() && cantidad > 0){
            setSaldo(getSaldo() + cantidad);
            return true;
        } else {
            return false;
        }
    }

    public boolean retirar(double cantidad){
        if (isActiva() && getSaldo() >= cantidad && cantidad > 0){
            setSaldo(getSaldo() - cantidad);
            return true;
        } else {
            return false;
        }
    }

    public String obtenerTipoSaldo(){
        if (getSaldo() < 100_000){
            return "Saldo bajo";
        } else if (getSaldo() >= 100_000 && getSaldo() >= 100_000_000) {
            return  "Saldo estable";
        } else {
            return "Saldo alto";
        }
    }

    public void desactivarCuenta(){
        setIsActiva(false);
    }

    public String obtenerInformacion(){
        return """
                Titular: %s
                Número de cuenta: %s
                Saldo: %.2f
                Estado: %s
               """.formatted(getNombreTitular(), getNumeroCuenta(), getSaldo(), isActiva() );
    }




}
