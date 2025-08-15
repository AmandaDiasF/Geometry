package geometria;
import java.util.Scanner;
public class Main{
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	
	System.out.print("Informe o lado do quadro: ");
	int side = scanner.nextInt();
	Square square = new Square(side);
	
	int area = square.calcArea();
	System.out.println("Área do quadrado: "+ area);
	System.out.println("\n Representação do quadrado: \n");
	square.printSquare();
	
	scanner.close();
	
}
}
