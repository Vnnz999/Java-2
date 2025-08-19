
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
		int[] numeros= new int[5];
		numeros[0]=10;
		numeros[1]=20;
		numeros[2]=30;
		numeros[3]=40;
		numeros[4]=50;
		System.out.print("escolha um numero de 0 a 4: ");
		int numero2 = scanner.nextInt();
		
        if (numero2 == 0){
            System.out.println("O numero escolhido é: " + numeros[0]);
        } if(numero2 == 1){
            System.out.println("O numero escolgido é: "+ numeros [1]);
        }
        if(numero2 == 2){
            System.out.println("O numero escolgido é: "+ numeros [2]);
        }
        if(numero2 == 3){
            System.out.println("O numero escolgido é: "+ numeros [3]);
        }
        if(numero2 == 4){
            System.out.println("O numero escolgido é: "+ numeros [4]);
        }
        
         boolean continuar = true;
        while(continuar){
            
             System.out.println("Deseja fazer um operação S/N? ");
             char resposta = scanner.next().charAt(0);
             
             if(resposta =='n'){
                System.out.println("Programa encerrado!");
                scanner.close();
                 continuar= false;
                 break;
             } else if(resposta =='s'){
                 System.out.println(" ");
             } else{
                 System.out.println("Algo deu errado tente novamente");
             }

            
            System.out.println("Digite um numero: ");
            int num1 = scanner.nextInt();
            System.out.println("Digite outro numero: ");
            int num2 = scanner.nextInt();
            
            System.out.println("Escolha uma operação + - / * ");
            char oper = scanner.next().charAt(0);
            
            switch(oper){
                case '+':
                      System.out.println("O resultado da operação é: " +(num1+num2));
                     break;
                
                case '-':
                    System.out.println("O resultado da operação é: " +(num1-num2));
                   break;
                    
                case '*':
                    System.out.println("O resultado da operação é: " +(num1*num2));
                   break;
                   
                case '/':
                     System.out.println("O resultado da operação é: " +(num1/num2));
                   break;
                   
            }
                 System.out.println("Deseja fazer outra operação? S/N");
                 char rep = scanner.next().charAt(0);
                    
                    switch(rep){
                        case 's':
                            break;
                        case 'n':
                        System.out.println("Programa finalizado!");
                         scanner.close();
                            return;
                    }

                   
            }
        
		
	}
}
