


//Clase rectangulo
//Deberemos preguntarle al usuario por la base y la altura de un rectángulo.
//Una vez creado un rectángulo queremos calcular el área de dicho rectángulo y su
//perimetro.
//La clase rectángulo NO puede usar System.out.println()


import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        System.out.println("Indica la base (en notacion decimal)");
        Scanner sc = new Scanner(System.in);
        double baseUsuario = sc.nextDouble();
        System.out.println("Indica la altura ( en notacion decimal)");
        double alturaUsuario = sc.nextDouble();

        Rectangulo rect = new Rectangulo(baseUsuario, alturaUsuario);
        System.out.println("El area del rectangulo es:" + rect.calculateArea());
        System.out.println("El perímetro del rectangulo es:" + rect.calculatePerimetro());

    }
}
