package ejemplo_07;

import java.io.File;

public class main {
    public static void main(String[] args) {

        File objFile1 = new File("C:\\Users\\danim\\OneDrive\\Desktop\\Programacion\\Descargas Programacion");
        File[] lista = objFile1.listFiles();
        for (int i = 0; i < lista.length; i++) {
            System.out.println(lista[i].getName());
        }

        for(File f : lista){
            System.out.println(f.getName() + "...." + f.getAbsolutePath());
        }

    }
}
