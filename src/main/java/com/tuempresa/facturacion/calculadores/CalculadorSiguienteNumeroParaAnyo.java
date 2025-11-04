package com.tuempresa.facturacion.calculadores;

import javax.persistence.*;

import org.openxava.calculators.*;
import org.openxava.jpa.*;

import lombok.*;

public class CalculadorSiguienteNumeroParaAnyo implements ICalculator { 

    private static final long serialVersionUID = 1L; // <-- Agregado

    @Getter @Setter     
    int anyo; 

    public Object calculate() throws Exception { 
        Query query = XPersistence.getManager() 
                                 .createQuery("select max(f.numero) from DocumentoComercial f where f.anyo = :anyo"); 
        query.setParameter("anyo", anyo); 
        Integer ultimoNumero = (Integer) query.getSingleResult();
        return ultimoNumero == null ? 1 : ultimoNumero + 1; 
    }

}
