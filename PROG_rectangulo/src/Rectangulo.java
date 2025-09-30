
/*Clase rectangulo
Deberemos preguntarle al usuario por la base y la altura de un rectángulo.
Una vez creado un rectángulo queremos calcular el área de dicho rectángulo y su
perimetro.
La clase rectángulo NO puede usar System.out.println()

 */



public class Rectangulo {

    //Atributos (siempre privados y la primera letra en minuscula)
    private double base;
    private double altura;

    //getters y Setters (getter para acceder al dato y Setter para modificarlo)

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }


    //Constructores

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }


    //Funciones (todas las funciones de momento son publicas y poner siempre el this.)

    public double calculateArea(){
        return this.base * this.altura;
    }


    public double calculatePerimetro(){
        return (this.base + this.altura) * 2;

    }

}

