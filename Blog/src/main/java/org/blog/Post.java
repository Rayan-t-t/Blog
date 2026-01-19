package org.blog;

public class Post {
    private String titulo;
    private Usuario creador;
    private String texto;
    public Post(String titulo,Usuario creador, String texto) {
        this.titulo = titulo;
        this.creador=creador;
        this.texto=texto;
    }
public void mostrar(){
        System.out.println("Titulo: "+this.titulo);
        System.out.println("Autor: "+this.creador);
        System.out.println("\nTexto: "+this.texto);
}
}
