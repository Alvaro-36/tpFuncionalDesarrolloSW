package org.example.Ejercicio2;

import lombok.Data;
import lombok.Builder;
@Data
@Builder
public class Producto {
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
}
