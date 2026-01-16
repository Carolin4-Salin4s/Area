import java.util.Sacanner;

public class area{
    public static void main(String[] args){
        Scanner sc = new Sacanner (System.in);

        final double PI = 3.14;
        double radio, area;

        System.out.println("INGRESA EL RADIO DEL CIRCULO: ");
        radio = new sc.nextDouble();

        area = PI*(radio*radio);

        System.out.println("EL AREA DEL CIRCULO ES: "+radio);



    }
}