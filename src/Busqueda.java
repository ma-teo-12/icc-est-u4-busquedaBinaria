public class Busqueda {

    public static void ordenarPorEdad(Persona[] personas) {
        for (int i = 0; i < personas.length - 1; i++) {

            for (int j = 0; j < personas.length - i - 1; j++) {

                if (personas[j].getEdad() > personas[j + 1].getEdad()) {
                    
                    Persona temp = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = temp;
                }
            }
        }
    }

    public static void ejecutarBinaria(Persona[] arreglo, int objetivo) {
        int bajo = 0;
        int alto = arreglo.length - 1;
        boolean encontrado = false;
        Persona personaEncontrada = null;

        while (bajo <= alto) {
            int centro = bajo + (alto - bajo) / 2;
            int valorCentro = arreglo[centro].getEdad();

            imprimirSubarreglo(arreglo, bajo, alto);

            System.out.print("bajo=" + bajo + "      alto=" + alto + "      centro=" + centro + "      valorCentro=" + valorCentro);

            if (valorCentro == objetivo) {

                System.out.println("--> ENCONTRADO\n");
                encontrado = true;
                personaEncontrada = arreglo[centro];
                break; 

            } else if (valorCentro < objetivo) {

                System.out.println("--> DERECHA\n");
                bajo = centro + 1;

            } else {

                System.out.println("--> IZQUIERDA\n");
                alto = centro - 1;
            }
        }

        if (encontrado) {
            System.out.println("La persona con la edad " + objetivo + " es " + personaEncontrada.getNombre());
        } else {
            System.out.println("No se encontró ninguna persona con la edad " + objetivo);
        }
    }

    private static void imprimirSubarreglo(Persona[] arreglo, int bajo, int alto) {
        for (int i = bajo; i <= alto; i++) {
            System.out.print(arreglo[i].getEdad());
            if (i < alto) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }
    
}
