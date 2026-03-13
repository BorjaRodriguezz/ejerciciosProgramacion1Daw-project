package examenes.EVA2.examen20260313.ej01_TiendaOnline;

public class Pedido {

    public int idPedido;
    public String cliente;
    public String producto;
    public int cantidad;
    public double precioUnitario;
    public double precioTotal;

    public Pedido(int idPedido, String cliente, String producto, int cantidad, double precioUnitario) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    @Override
    public String toString() {
        return "Pedido " +
                "ID=" + idPedido +
                "| Cliente='" + cliente + '\'' +
                "| Producto='" + producto + '\'' +
                "| Cantidad=" + cantidad +
                "| Precio Unitario=" + precioUnitario;
    }
}
