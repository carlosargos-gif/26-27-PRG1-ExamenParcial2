
import java.util.Scanner;

public class Examen {

    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "arbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        String[][] mundo = new String[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                mundo[i][j] = mosaicos[0];
            }
        }
             for (int i = 0; i < filas; i++) {

             for (int j = 0; j < columnas; j++) {

            if (i == filaCursor && j == columnaCursor) {
            System.out.print("<0>");
            } else {
            System.out.print(mundo[i][j]);
            }

        }

            System.out.println();
        }
        
            Scanner sc = new Scanner(System.in);

            char tecla = ' ';

            do {

             System.out.print("Introduce una tecla: ");
            tecla = sc.next().toUpperCase().charAt(0);

             if (tecla == 'W') {
          if (filaCursor > 0) {
            filaCursor--;
          }
              } else if (tecla == 'S') {
          if (filaCursor < filas - 1) {
            filaCursor++;
          }
             } else if (tecla == 'A') {
         if (columnaCursor > 0) {
            columnaCursor--;
          }
             } else if (tecla == 'D') {
          if (columnaCursor < columnas - 1) {
            columnaCursor++;
          }
        }

            } while (tecla != 'Q');

        
    int materialElegido = 0;



        if (tecla == '0') {
          materialElegido = 0;
        } else if (tecla == '1') {
            materialElegido = 1;
        } else if (tecla == '2') {
         materialElegido = 2;
            } else if (tecla == '3') {
         materialElegido = 3;
        }

        System.out.println("Material seleccionado: "
        + materiales[materialElegido]);


        if (tecla == 'E') {
         mundo[filaCursor][columnaCursor] =
            mosaicos[materialElegido];
        }

        
            



    }
}
