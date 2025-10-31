public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("""
        Por favor, vaya introduciendo números. El programa terminará cuando 
        la suma de los números sea mayor que 10000.
        """);

        int num = 0;
        int contador = 0;
        int suma = 0;

        do{
            num = Integer.parseInt(System.console().readLine());
            suma += num;            
            contador++;
        } while(suma <= 10000);

        System.out.printf("Ha introducido un total de %d números.%n", contador);
        System.out.printf("La suma total es %d.%n", suma);
        System.out.printf("La media es %d.", suma/contador);
    }
}
