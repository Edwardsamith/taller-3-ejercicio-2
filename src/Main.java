public class Main {
    public static void main(String[] args) {
        System.out.println();
        Circulo circulo1 = new Circulo();
        System.out.println("Circulo de radio: "+ circulo1.getRadio()+"\n");


        System.out.printf("El area del circulo es = ");
        System.out.println(circulo1.calcularArea());
        System.out.printf("La circunferencia del circulo es = ");
        System.out.println(circulo1.calcularCircunferencia()+"\n");

        Circulo circulo2 = new Circulo();
        circulo2.setRadio(9);
        System.out.println("Circulo de radio: "+ circulo2.getRadio()+"\n");

        System.out.printf("El area del circulo es = ");
        System.out.println(circulo2.calcularArea());
        System.out.printf("La circunferencia del circulo es = ");
        System.out.println(circulo2.calcularCircunferencia());
    }
}