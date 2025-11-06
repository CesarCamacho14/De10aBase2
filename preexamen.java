import java.util.Scanner;
public class preexamen 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int numero;
        String binario = " ";
        System.out.println("Dame un numero entero");
        numero = sc.nextInt();

        if (numero == 0);
        {
            binario = "0";
        } else {
            while (numero > 0)
            {
                int residuo = numero % 2;
                binario = residuo + binario;
                numero = numero / 2;
            }
        }
        System.out.println(binario);
        

    

    }    
}
