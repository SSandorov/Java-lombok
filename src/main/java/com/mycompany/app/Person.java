package com.mycompany.app;

import lombok.Data;

//* Anotaciones de Lombok
// @Getter
// @Setter
// @ToString
// @EqualsAndHashCode
// @AllArgsConstructor
//* La anotacion @Data me crea muchas anotaciones en una sola
@Data
//* El @Value nos crea una clase inmutable
//* El @Builder nos permite emplear un patron muy comun para la creacion de instancias de una clase
public class Person {
    private String name;
    private int age;

    //* Lombok permite create anotaciones, tambien llamadas etiquetas o meta-etiquetas
    //* Las anotaciones anaden informacion o funcionalidad a nuestro codigo en tiempo
    //* de compilacion sin modificar la logica de nuestra programa
}
