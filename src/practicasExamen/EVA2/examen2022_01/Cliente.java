package practicasExamen.EVA2.examen2022_01;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    // Lista parametrizada de artículos
    private List<Articulo> listaCompra;

    public Cliente() {
        this.listaCompra = new ArrayList<>();
    }

    public void meterEnCarrito(Articulo a) {
        listaCompra.add(a);
    }

    public List<Articulo> getListaCompra() {
        return listaCompra;
    }

    // Función para vaciar el carrito una vez se pasan a la caja
    public void vaciarCarrito() {
        listaCompra.clear();
    }
}
