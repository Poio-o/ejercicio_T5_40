public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Por favor, introduzca la altura del rombo: "));
        if (altura % 2 != 0 && altura >= 3) {
            int mitad = (int) (altura / 2);
            for (int i = 0; i < altura; i++) {
                for (int j = 0; j < altura; j++) {
                    if (Math.abs(i - mitad) + Math.abs(j - mitad) == mitad) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        } else {
            System.out.println("Datos incorrectos. Debe introducir una altura impar mayor o igual a 3.");
        }
    }
}
