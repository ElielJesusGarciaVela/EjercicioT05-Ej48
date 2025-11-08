public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        long numeroIntroducido = 0;
        while (!correcto) {
            try {
                numeroIntroducido = Long.parseLong(System.console().readLine("Introduzca un número entero positivo: "));
                correcto = (numeroIntroducido > 0)?true:false;
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        String numero = Long.toString(numeroIntroducido);
        int contador = 0;
        String aparecen = "";
        String noAparecen = "";
        String num = "";
        while (contador < 1) {
            int n = 0;
            for (int i = 0; i < 10; i++) {
                num = "" + n;
                if (numero.contains(num)) {
                    aparecen += "" + num + " ";
                } else
                    noAparecen += "" + num + " ";
                n++;
            }
            contador++;
        }
        System.out.println("Dígitos que aparecen en el número: "+aparecen);
        System.out.println("Dígitos que no aparecen: "+noAparecen);
    }
}
