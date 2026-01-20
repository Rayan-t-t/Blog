package org.blog;

import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private ArrayList<Post> Post;
    public Usuario(String nombre){
        this.nombre=nombre;
       this.Post= new ArrayList<>();
    }
    public ArrayList<Post> getPosts() {
        return Post;
    }

    public void addPost(Post NewPost){
        Post.add(NewPost);

    }
    public String getNombre() {

        return nombre;
    }
    public String toString() {
        if(Post.isEmpty()){
            System.out.println("No tiene posts en el usuario");
            return nombre;
        }
        System.out.println("Creador: "+this.nombre);
        return nombre;
    }
}
