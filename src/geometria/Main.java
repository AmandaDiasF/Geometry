package geometria;
import java.util.Scanner;
public class Main{
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	
	/*
	 * System.out.print("Informe o lado do quadro: ");
	int side = scanner.nextInt();
	Square square = new Square(side);
	
	int area = square.calcArea();
	System.out.println("Área do quadrado: "+ area);
	System.out.println("\n Representação do quadrado: \n");
	square.printSquare();
	*/
	/*
	System.out.print("Informe a base do triângulo: ");
	int base = scanner.nextInt();
	System.out.print("Informe a altura do triângulo: ");
	int height = scanner.nextInt();
	
	Triangle triangle = new Triangle(base, height);
	System.out.println("Triangle area: "+ triangle.calculateArea());
	System.out.println("Triangle representation: ");
	triangle.printTriangle();
	*/
	System.out.print("Digite o raio do circulo");
	 int radius = scanner.nextInt();
	
	 Circle circle = new Circle(radius);
	 
 System.out.printf("Área do circulo: %.2f \n", circle.calculateArea());
	circle.printCircle();
	scanner.close();
	
}
}
