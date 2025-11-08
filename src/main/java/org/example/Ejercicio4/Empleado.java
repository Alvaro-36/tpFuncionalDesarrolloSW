package org.example.Ejercicio4;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Empleado {

    private String nombre;
    private String departamento;
    private double salario;
    private int edad;


}
