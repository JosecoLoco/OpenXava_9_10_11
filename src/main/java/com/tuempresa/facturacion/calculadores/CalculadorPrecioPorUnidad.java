package com.tuempresa.facturacion.calculadores;

import static org.openxava.jpa.XPersistence.getManager;

import org.openxava.calculators.*;

import com.tuempresa.facturacion.modelo.*;

import lombok.*;

public class CalculadorPrecioPorUnidad implements ICalculator {

    private static final long serialVersionUID = 1L; 

    @Getter @Setter
    private int numeroProducto;

    @Override
    public Object calculate() throws Exception {
        Producto producto = getManager()
            .find(Producto.class, numeroProducto); 
        return producto.getPrecio(); 
    }

}
