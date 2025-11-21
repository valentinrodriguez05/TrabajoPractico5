package ej4;

public class TarjetaDeCredito {

    private String numero;
    private String fechaVencimiento;

    // Relaciones
    private Cliente cliente;     // bidireccional
    private Banco banco;         // agregación

    public TarjetaDeCredito(String numero, String fechaVencimiento, Banco banco) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
        this.banco = banco; // agregación
    }

    public String getNumero() {
        return numero;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Banco getBanco() {
        return banco;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
        // mantener bidireccionalidad
        if (cliente != null && cliente.getTarjeta() != this) {
            cliente.setTarjeta(this);
        }
    }

    @Override
    public String toString() {
        return "TarjetaDeCredito{" +
                "numero='" + numero + '\'' +
                ", fechaVencimiento='" + fechaVencimiento + '\'' +
                ", banco=" + banco +
                ", cliente=" + (cliente != null ? cliente.getNombre() : "sin cliente") +
                '}';
    }
}

