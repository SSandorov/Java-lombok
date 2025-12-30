package com.mycompany.app;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Person person = new Person();

        //* Podemos utilizar los getters y setter sin necesidad de escribirlos gracias a las anotaciones
        //* de lombok
        person.setName("Gabriel");
        person.setAge(10);
    }
}
