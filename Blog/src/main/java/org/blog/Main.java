package org.blog;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public  static void Menu1(){
        System.out.println("1.-Ingresar usuario");
        System.out.println("2,.¿No tienes usuario? Crea uno");
    }
    public static  void Menu2(){
        System.out.println("1.- Crear post");
        System.out.println("2.- Ver mis posts");
        System.out.println("3.- Volver al menu inicial");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<String, Usuario> usuarios = new HashMap<>();
        int opcion=0;
        int i=0;
while(i==0){
    if(usuarios.isEmpty()){
        System.out.println("No tienes usuarios en el usuario");
        Usuario u = new Usuario(sc.next());
        usuarios.put(u.getNombre(), u);
    }
    Menu1();
    opcion=sc.nextInt();
    switch(opcion){

        case 1:
            System.out.println("Ingresar usuario");
            String a=sc.next();
            usuarios.get(a);
            break;
        case 2:
            System.out.println("Ingresa usuario nuevo");
            Usuario u = new Usuario(sc.next());
            usuarios.put(u.getNombre(), u);
            break;
    }

    i=1;
}



        sc.close();
    }
}