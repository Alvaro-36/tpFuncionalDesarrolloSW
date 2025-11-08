package org.example.Ejercicio1;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Alumno {

    private String nombre;
    private Integer nota;
    private String curso;
}
