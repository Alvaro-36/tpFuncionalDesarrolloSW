package org.example;

import org.example.Ejercicio1.Alumno;
import org.example.Ejercicio2.Producto;
import org.example.Ejercicio3.Libro;
import org.example.Ejercicio4.Empleado;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.joining;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        List<Alumno> alumnos = new ArrayList<Alumno>();

        Alumno alumno1 = Alumno.builder().nombre("Matias Rossello").curso("Programacion").nota(10).build();
        alumnos.add(alumno1);
        Alumno alumno2 = Alumno.builder().nombre("Lucia Fernandez").curso("Matematica").nota(8).build();
        alumnos.add(alumno2);
        Alumno alumno3 = Alumno.builder().nombre("Santiago Lopez").curso("Bases de Datos").nota(9).build();
        alumnos.add(alumno3);
        Alumno alumno4 = Alumno.builder().nombre("Julieta Perez").curso("Programacion").nota(7).build();
        alumnos.add(alumno4);
        Alumno alumno5 = Alumno.builder().nombre("Carlos Dominguez").curso("Redes").nota(6).build();
        alumnos.add(alumno5);
        Alumno alumno6 = Alumno.builder().nombre("Sofia Martinez").curso("Algoritmos").nota(10).build();
        alumnos.add(alumno6);
        Alumno alumno7 = Alumno.builder().nombre("Juan Cruz").curso("Matematica").nota(5).build();
        alumnos.add(alumno7);
        Alumno alumno8 = Alumno.builder().nombre("Camila Suarez").curso("Bases de Datos").nota(9).build();
        alumnos.add(alumno8);
        Alumno alumno9 = Alumno.builder().nombre("Franco Diaz").curso("Programacion").nota(8).build();
        alumnos.add(alumno9);
        Alumno alumno10 = Alumno.builder().nombre("Valentina Herrera").curso("Redes").nota(7).build();
        alumnos.add(alumno10);
        Alumno alumno11 = Alumno.builder().nombre("Lautaro Gimenez").curso("Algoritmos").nota(6).build();
        alumnos.add(alumno11);
        Alumno alumno12 = Alumno.builder().nombre("Micaela Torres").curso("Programacion").nota(9).build();
        alumnos.add(alumno12);
        Alumno alumno13 = Alumno.builder().nombre("Agustin Molina").curso("Matematica").nota(10).build();
        alumnos.add(alumno13);
        Alumno alumno14 = Alumno.builder().nombre("Brenda Castro").curso("Bases de Datos").nota(8).build();
        alumnos.add(alumno14);
        Alumno alumno15 = Alumno.builder().nombre("Tomas Vega").curso("Redes").nota(5).build();
        alumnos.add(alumno15);
        Alumno alumno16 = Alumno.builder().nombre("Florencia Ruiz").curso("Programacion").nota(9).build();
        alumnos.add(alumno16);
        Alumno alumno17 = Alumno.builder().nombre("Nicolas Gutierrez").curso("Algoritmos").nota(7).build();
        alumnos.add(alumno17);
        Alumno alumno18 = Alumno.builder().nombre("Milagros Sanchez").curso("Matematica").nota(10).build();
        alumnos.add(alumno18);
        Alumno alumno19 = Alumno.builder().nombre("Ezequiel Rojas").curso("Redes").nota(8).build();
        alumnos.add(alumno19);
        Alumno alumno20 = Alumno.builder().nombre("Lara Navarro").curso("Programacion").nota(9).build();
        alumnos.add(alumno20);
        Alumno alumno21 = Alumno.builder().nombre("Benjamin Correa").curso("Bases de Datos").nota(6).build();
        alumnos.add(alumno21);
        Alumno alumno22 = Alumno.builder().nombre("Martina Benitez").curso("Algoritmos").nota(10).build();
        alumnos.add(alumno22);
        Alumno alumno23 = Alumno.builder().nombre("Facundo Castro").curso("Matematica").nota(7).build();
        alumnos.add(alumno23);
        Alumno alumno24 = Alumno.builder().nombre("Carolina Gomez").curso("Programacion").nota(8).build();
        alumnos.add(alumno24);
        Alumno alumno25 = Alumno.builder().nombre("Ignacio Herrera").curso("Redes").nota(9).build();
        alumnos.add(alumno25);
        Alumno alumno26 = Alumno.builder().nombre("Rocio Ortiz").curso("Bases de Datos").nota(5).build();
        alumnos.add(alumno26);
        Alumno alumno27 = Alumno.builder().nombre("Lorenzo Diaz").curso("Algoritmos").nota(6).build();
        alumnos.add(alumno27);
        Alumno alumno28 = Alumno.builder().nombre("Belen Cabrera").curso("Programacion").nota(10).build();
        alumnos.add(alumno28);
        Alumno alumno29 = Alumno.builder().nombre("Julian Pereyra").curso("Matematica").nota(9).build();
        alumnos.add(alumno29);
        Alumno alumno30 = Alumno.builder().nombre("Catalina Medina").curso("Redes").nota(8).build();
        alumnos.add(alumno30);
        Alumno alumno31 = Alumno.builder().nombre("Emiliano Ramos").curso("Bases de Datos").nota(7).build();
        alumnos.add(alumno31);
        Alumno alumno32 = Alumno.builder().nombre("Marina Alvarez").curso("Programacion").nota(9).build();
        alumnos.add(alumno32);
        Alumno alumno33 = Alumno.builder().nombre("Lucas Romero").curso("Algoritmos").nota(6).build();
        alumnos.add(alumno33);
        Alumno alumno34 = Alumno.builder().nombre("Bianca Silva").curso("Matematica").nota(10).build();
        alumnos.add(alumno34);
        Alumno alumno35 = Alumno.builder().nombre("Gabriel Torres").curso("Programacion").nota(8).build();
        alumnos.add(alumno35);
        Alumno alumno36 = Alumno.builder().nombre("Valeria Jimenez").curso("Bases de Datos").nota(9).build();
        alumnos.add(alumno36);
        Alumno alumno37 = Alumno.builder().nombre("Diego Herrera").curso("Redes").nota(5).build();
        alumnos.add(alumno37);
        Alumno alumno38 = Alumno.builder().nombre("Luciana Castro").curso("Algoritmos").nota(7).build();
        alumnos.add(alumno38);
        Alumno alumno39 = Alumno.builder().nombre("Esteban Morales").curso("Programacion").nota(8).build();
        alumnos.add(alumno39);
        Alumno alumno40 = Alumno.builder().nombre("Camila Lopez").curso("Matematica").nota(9).build();
        alumnos.add(alumno40);
        Alumno alumno41 = Alumno.builder().nombre("Ramiro Sanchez").curso("Redes").nota(10).build();
        alumnos.add(alumno41);
        Alumno alumno42 = Alumno.builder().nombre("Juliana Molina").curso("Bases de Datos").nota(6).build();
        alumnos.add(alumno42);
        Alumno alumno43 = Alumno.builder().nombre("Federico Ruiz").curso("Programacion").nota(9).build();
        alumnos.add(alumno43);
        Alumno alumno44 = Alumno.builder().nombre("Paula Castro").curso("Algoritmos").nota(7).build();
        alumnos.add(alumno44);
        Alumno alumno45 = Alumno.builder().nombre("Tobias Perez").curso("Matematica").nota(8).build();
        alumnos.add(alumno45);
        Alumno alumno46 = Alumno.builder().nombre("Daniela Rojas").curso("Redes").nota(10).build();
        alumnos.add(alumno46);
        Alumno alumno47 = Alumno.builder().nombre("Agustin Fernandez").curso("Programacion").nota(6).build();
        alumnos.add(alumno47);
        Alumno alumno48 = Alumno.builder().nombre("Renata Diaz").curso("Bases de Datos").nota(9).build();
        alumnos.add(alumno48);
        Alumno alumno49 = Alumno.builder().nombre("Joaquin Gomez").curso("Algoritmos").nota(3).build();
        alumnos.add(alumno49);
        Alumno alumno50 = Alumno.builder().nombre("Malena Romero").curso("Programacion").nota(8).build();
        alumnos.add(alumno50);
        Alumno alumno51 = Alumno.builder().nombre("Nelson Rodriguez").curso("Grillenkurs").nota(10).build();
        alumnos.add(alumno51);

        List<Alumno> alumnosAprobados = alumnos.stream()
                .filter( a -> a.getNota() >= 7)
                .collect(Collectors.toList());
        System.out.println("Alumnos aprobados:");
        for (Alumno alumno : alumnosAprobados) {
             System.out.println(alumno);

        }

        double promedioAlumnos = alumnos.stream()
                .mapToDouble(Alumno :: getNota)
                .average()
                .orElse(0.0);

        System.out.println("Promedio de notas de los alumnos: " + promedioAlumnos);


        Map<String, List<Alumno> > alumnosPorCurso = alumnos.stream().collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("Alumnos por curso:");
        alumnosPorCurso.forEach((curso, lista) -> {
            System.out.println("Curso: " + curso);
            lista.forEach(a -> System.out.println(" - " + a.getNombre()));
        });

        List<Alumno> mejoresAlumnos = alumnos.stream()
                .sorted(Comparator.comparingInt(Alumno::getNota).reversed())
                .limit(3)
                .toList();
        System.out.println("Mejores alumnos:");
        mejoresAlumnos.forEach(a -> System.out.println(a));





        //EJERCICIO 2

        List<Producto> productos = new ArrayList<Producto>();
        Producto producto1 = Producto.builder()
                .nombre("Harina")
                .categoria("Cocina")
                .precio(3000)
                .stock(20000)
                .build();
        productos.add(producto1);
        Producto producto2 = Producto.builder()
                .nombre("Azúcar")
                .categoria("Cocina")
                .precio(2500)
                .stock(15000)
                .build();
        productos.add(producto2);
        Producto producto3 = Producto.builder()
                .nombre("Aceite de Girasol")
                .categoria("Cocina")
                .precio(4200)
                .stock(10000)
                .build();
        productos.add(producto3);
        Producto producto4 = Producto.builder()
                .nombre("Sal Fina")
                .categoria("Cocina")
                .precio(1200)
                .stock(30000)
                .build();
        productos.add(producto4);
        Producto producto5 = Producto.builder()
                .nombre("Arroz Blanco")
                .categoria("Almacén")
                .precio(2800)
                .stock(18000)
                .build();
        productos.add(producto5);
        Producto producto6 = Producto.builder()
                .nombre("Fideos Tirabuzón")
                .categoria("Almacén")
                .precio(2300)
                .stock(22000)
                .build();
        productos.add(producto6);
        Producto producto7 = Producto.builder()
                .nombre("Salsa de Tomate")
                .categoria("Almacén")
                .precio(1800)
                .stock(12000)
                .build();
        productos.add(producto7);
        Producto producto8 = Producto.builder()
                .nombre("Leche Entera")
                .categoria("Lácteos")
                .precio(3100)
                .stock(8000)
                .build();
        productos.add(producto8);
        Producto producto9 = Producto.builder()
                .nombre("Yogur de Frutilla")
                .categoria("Lácteos")
                .precio(1500)
                .stock(5000)
                .build();
        productos.add(producto9);
        Producto producto10 = Producto.builder()
                .nombre("Queso Cremoso")
                .categoria("Lácteos")
                .precio(7500)
                .stock(3000)
                .build();
        productos.add(producto10);
        Producto producto11 = Producto.builder()
                .nombre("Jamón Cocido")
                .categoria("Fiambrería")
                .precio(9000)
                .stock(2500)
                .build();
        productos.add(producto11);
        Producto producto12 = Producto.builder()
                .nombre("Manzanas Rojas (kg)")
                .categoria("Verdulería")
                .precio(3500)
                .stock(4000)
                .build();
        productos.add(producto12);
        Producto producto13 = Producto.builder()
                .nombre("Bananas (kg)")
                .categoria("Verdulería")
                .precio(2900)
                .stock(6000)
                .build();
        productos.add(producto13);
        Producto producto14 = Producto.builder()
                .nombre("Papas (kg)")
                .categoria("Verdulería")
                .precio(1000)
                .stock(10000)
                .build();
        productos.add(producto14);
        Producto producto15 = Producto.builder()
                .nombre("Gaseosa Cola 2.25L")
                .categoria("Bebidas")
                .precio(4500)
                .stock(7000)
                .build();
        productos.add(producto15);
        Producto producto16 = Producto.builder()
                .nombre("Agua Mineral 1.5L")
                .categoria("Bebidas")
                .precio(2000)
                .stock(9000)
                .build();
        productos.add(producto16);
        Producto producto17 = Producto.builder()
                .nombre("Cerveza Rubia 1L")
                .categoria("Bebidas")
                .precio(3800)
                .stock(4500)
                .build();
        productos.add(producto17);
        Producto producto18 = Producto.builder()
                .nombre("Shampoo Anticaspa")
                .categoria("Perfumería")
                .precio(5200)
                .stock(2000)
                .build();
        productos.add(producto18);
        Producto producto19 = Producto.builder()
                .nombre("Jabón de Tocador")
                .categoria("Perfumería")
                .precio(900)
                .stock(11000)
                .build();
        productos.add(producto19);
        Producto producto20 = Producto.builder()
                .nombre("Papel Higiénico (x4)")
                .categoria("Limpieza")
                .precio(3300)
                .stock(6500)
                .build();
        productos.add(producto20);
        Producto producto21 = Producto.builder()
                .nombre("Lavandina 1L")
                .categoria("Limpieza")
                .precio(1600)
                .stock(8500)
                .build();
        productos.add(producto21);

        List<Producto> prodctosPrecioMayorCien = productos.stream().filter(p -> p.getPrecio() > 100.00).collect(Collectors.toUnmodifiableList());
        Map<String, List<Producto>> productosPorCategoria= productos.stream().collect(Collectors.groupingBy(Producto::getCategoria));
        System.out.println("--- Lista de Productos por Categoría ---");

        productosPorCategoria.forEach((categoria, listaDeProductos) -> {
            System.out.println("\n====================================");
            System.out.println("Categoría: " + categoria);
            System.out.println("====================================");

            listaDeProductos.forEach(producto -> {
                System.out.println("  -> " + producto);
            });
        });


        String todosLosProductos = productos.stream().map(producto -> producto.getNombre() + ": " + producto.getPrecio()).collect(joining(";"));
        System.out.println(todosLosProductos);

        double precioPromedio = productos.stream()
                .mapToDouble(Producto :: getPrecio)
                .average()
                .orElse(0.0);

        Map<String, Double> precioPromedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria, Collectors.averagingDouble(Producto::getPrecio)));




        //EJERCICIO 3

        List<Libro> libros = new ArrayList<Libro>();
        Libro libro1 = Libro.builder().titulo("El señor de los anillos").autor("Tolkien").paginas(1200).precio(300000.00).build(); libros.add(libro1);
        Libro libro2 = Libro.builder().titulo("Cien años de soledad").autor("Gabriel García Márquez").paginas(432).precio(150000.00).build(); libros.add(libro2);
        Libro libro3 = Libro.builder().titulo("1984").autor("George Orwell").paginas(328).precio(120000.00).build(); libros.add(libro3);
        Libro libro4 = Libro.builder().titulo("Don Quijote de la Mancha").autor("Miguel de Cervantes").paginas(864).precio(180000.00).build(); libros.add(libro4);
        Libro libro5 = Libro.builder().titulo("El código Da Vinci").autor("Dan Brown").paginas(454).precio(135000.00).build(); libros.add(libro5);
        Libro libro6 = Libro.builder().titulo("Harry Potter y la piedra filosofal").autor("J.K. Rowling").paginas(223).precio(160000.00).build(); libros.add(libro6);
        Libro libro7 = Libro.builder().titulo("El hobbit").autor("Tolkien").paginas(310).precio(140000.00).build(); libros.add(libro7);
        Libro libro8 = Libro.builder().titulo("Matar a un ruiseñor").autor("Harper Lee").paginas(281).precio(110000.00).build(); libros.add(libro8);
        Libro libro9 = Libro.builder().titulo("El gran Gatsby").autor("F. Scott Fitzgerald").paginas(180).precio(90000.00).build(); libros.add(libro9);
        Libro libro10 = Libro.builder().titulo("Orgullo y prejuicio").autor("Jane Austen").paginas(279).precio(95000.00).build(); libros.add(libro10);
        Libro libro11 = Libro.builder().titulo("Crónica de una muerte anunciada").autor("Gabriel García Márquez").paginas(122).precio(80000.00).build(); libros.add(libro11);
        Libro libro12 = Libro.builder().titulo("Fahrenheit 451").autor("Ray Bradbury").paginas(158).precio(105000.00).build(); libros.add(libro12);
        Libro libro13 = Libro.builder().titulo("El alquimista").autor("Paulo Coelho").paginas(163).precio(75000.00).build(); libros.add(libro13);
        Libro libro14 = Libro.builder().titulo("El nombre del viento").autor("Patrick Rothfuss").paginas(662).precio(220000.00).build(); libros.add(libro14);
        Libro libro15 = Libro.builder().titulo("Dune").autor("Frank Herbert").paginas(412).precio(210000.00).build(); libros.add(libro15);
        Libro libro16 = Libro.builder().titulo("Un mundo feliz").autor("Aldous Huxley").paginas(256).precio(115000.00).build(); libros.add(libro16);
        Libro libro17 = Libro.builder().titulo("It (Eso)").autor("Stephen King").paginas(1138).precio(250000.00).build(); libros.add(libro17);
        Libro libro18 = Libro.builder().titulo("La sombra del viento").autor("Carlos Ruiz Zafón").paginas(487).precio(170000.00).build(); libros.add(libro18);
        Libro libro19 = Libro.builder().titulo("Los juegos del hambre").autor("Suzanne Collins").paginas(374).precio(130000.00).build(); libros.add(libro19);
        Libro libro20 = Libro.builder().titulo("El guardián entre el centeno").autor("J.D. Salinger").paginas(224).precio(100000.00).build(); libros.add(libro20);


        List<Libro> librosLargos = libros.stream().filter( l -> l.getPaginas()> 300).sorted( Comparator.comparing(Libro::getPrecio) ).collect(Collectors.toList());
        System.out.println("Libros largos:");
        for (Libro libro : librosLargos) {
            System.out.println(libro);
        }

        double promedioPaginas = libros.stream().mapToDouble(Libro::getPaginas).average().orElse(0.00);
        System.out.println("Promedio de páginas de los libros: " + promedioPaginas);


        Map<String, Integer> cantPaginasPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.summingInt(Libro::getPaginas)
                ));

        Libro libroMasCaro = libros.stream().sorted(Comparator.comparing(Libro :: getPrecio).reversed()).limit(1).toList().get(0);



        //EJERCICIO 4


        List<Empleado> empleados = new ArrayList<>();
        Empleado empleado1 = Empleado.builder().nombre("Diego Armando").departamento("Testeo de narcoticos").edad(66).salario(40000000.00).build();empleados.add(empleado1);
        Empleado empleado2 = Empleado.builder().nombre("Linus Torvalds").departamento("Kernel Development").edad(55).salario(500000.00).build();empleados.add(empleado2);
        Empleado empleado3 = Empleado.builder().nombre("Charly García").departamento("Composición Musical").edad(72).salario(1000000.00).build();empleados.add(empleado3);
        Empleado empleado4 = Empleado.builder().nombre("Maria Lopez").departamento("Recursos Humanos").edad(34).salario(45000.00).build();empleados.add(empleado4);
        Empleado empleado5 = Empleado.builder().nombre("Juan Perez").departamento("Ventas").edad(45).salario(55000.00).build();empleados.add(empleado5);
        Empleado empleado6 = Empleado.builder().nombre("Ana Gomez").departamento("Marketing").edad(29).salario(50000.00).build();empleados.add(empleado6);
        Empleado empleado7 = Empleado.builder().nombre("Carlos Sanchez").departamento("Sistemas").edad(52).salario(90000.00).build();empleados.add(empleado7);
        Empleado empleado8 = Empleado.builder().nombre("Laura Torres").departamento("Contabilidad").edad(41).salario(62000.00).build();empleados.add(empleado8);
        Empleado empleado9 = Empleado.builder().nombre("Miguel Hernandez").departamento("Soporte IT").edad(31).salario(48000.00).build();empleados.add(empleado9);
        Empleado empleado10 = Empleado.builder().nombre("Sofia Ramirez").departamento("Diseño UX/UI").edad(27).salario(70000.00).build();empleados.add(empleado10);
        Empleado empleado11 = Empleado.builder().nombre("David Ruiz").departamento("Operaciones").edad(38).salario(65000.00).build();empleados.add(empleado11);
        Empleado empleado12 = Empleado.builder().nombre("Carmen Vega").departamento("Legal").edad(49).salario(110000.00).build();empleados.add(empleado12);
        Empleado empleado13 = Empleado.builder().nombre("Jorge Castro").departamento("Ventas").edad(33).salario(56000.00).build();empleados.add(empleado13);
        Empleado empleado14 = Empleado.builder().nombre("Patricia Morales").departamento("Recursos Humanos").edad(40).salario(47000.00).build();empleados.add(empleado14);
        Empleado empleado15 = Empleado.builder().nombre("Ricardo Nuñez").departamento("Sistemas").edad(44).salario(95000.00).build();empleados.add(empleado15);
        Empleado empleado16 = Empleado.builder().nombre("Veronica Solis").departamento("Marketing Digital").edad(30).salario(68000.00).build();empleados.add(empleado16);
        Empleado empleado17 = Empleado.builder().nombre("Esteban Mendoza").departamento("Logística").edad(47).salario(61000.00).build();empleados.add(empleado17);
        Empleado empleado18 = Empleado.builder().nombre("Gabriela Rojas").departamento("Calidad").edad(36).salario(59000.00).build();empleados.add(empleado18);
        Empleado empleado19 = Empleado.builder().nombre("Alberto Jimenez").departamento("Mantenimiento").edad(58).salario(42000.00).build();empleados.add(empleado19);
        Empleado empleado20 = Empleado.builder().nombre("Monica Herrera").departamento("Dirección").edad(51).salario(150000.00).build();empleados.add(empleado20);


        List<Empleado> empleadosMejorSueldo = empleados.stream().filter(empleado -> empleado.getSalario() > 2000).sorted(Comparator.comparing(Empleado :: getSalario).reversed()).collect(Collectors.toList());
        System.out.println("Empleados con salario mayor a 2000");
        for (Empleado empleado : empleadosMejorSueldo) {
            System.out.println(empleado);
        }


        double salarioPromedio = empleados.stream().mapToDouble(Empleado :: getSalario)
                .average()
                .orElse(0.0);
        System.out.println("Promedio de salarios de los empleados: " + salarioPromedio);

        Map<String, List<Empleado>> empleadosPorDepartamento = empleados.stream().collect(Collectors.groupingBy(Empleado::getDepartamento));
        System.out.println("Empleados por departamento");
        empleadosPorDepartamento.forEach((departamento, lista) -> System.out.println(departamento + ": " + lista));

        List<String> nombreEmpleadosMasJovenes = empleados.stream()
                .sorted(Comparator.comparing(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .toList();

    }


}
