package org.example.Ejercicio3;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Libro {

    private String titulo;
    private String autor;
    private int paginas;
    private double precio;




}
