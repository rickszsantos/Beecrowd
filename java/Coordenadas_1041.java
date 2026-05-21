import java.util.Scanner;
import java.util.Locale;

public class Coordenadas_1041 {


    public static String Classificar(double x, double y) {
        if(x == 0 && y == 0) return "Origem";
        if(x == 0)           return "Eico Y";
        if(y == 0)           return "Eixo X";
        if(x > 0 && y > 0)   return "Q1";
        if(x < 0 && y > 0)   return "Q2";
        if(x < 0 && y < 0)   return "Q3";
        return "Q4";

    }


    public static void main (String args[]){
        Scanner dados = new Scanner(System.in);
        dados.useLocale(Locale.US);

        double x = dados.nextDouble();
        double y = dados.nextDouble();

        System.out.println(Classificar(x, y));
    }
}
