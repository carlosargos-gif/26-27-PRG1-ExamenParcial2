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


    }
}
