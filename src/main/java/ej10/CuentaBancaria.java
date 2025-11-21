package ej10;

public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad claveSeguridad; // composición
    private Titular titular;               // bidireccional

    public CuentaBancaria(String cbu, double saldo, String codigoClave, String fechaModificacion) {
        this.cbu = cbu;
        this.saldo = saldo;

        // composición: la clave se crea dentro de la cuenta
        this.claveSeguridad = new ClaveSeguridad(codigoClave, fechaModificacion);
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
        titular.setCuenta(this);
    }

    public Titular getTitular() {
        return titular;
    }

    public ClaveSeguridad getClaveSeguridad() {
        return claveSeguridad;
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "cbu='" + cbu + '\'' +
                ", saldo=" + saldo +
                ", claveSeguridad=" + claveSeguridad +
                ", titular=" + titular +
                '}';
    }
}
