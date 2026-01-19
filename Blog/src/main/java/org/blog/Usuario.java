package org.blog;

import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private ArrayList<Post> Post;
    public Usuario(String nombre){
        this.nombre=nombre;
        new ArrayList<Post>();
    }
    public ArrayList<Post> getPost() {
        return Post;
    }
    public void addPost(Post NewPost){
        Post.add(NewPost);
    }
    public String getNombre() {
        return nombre;
    }
    public String toString() {
        System.out.println("titulo: "+);
        return nombre;
    }
}
