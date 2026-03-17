import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		int number;
		
		System.out.println("Ditgite um número: ");
		
		number = scanner.nextInt();
		
		if (number > 0) {
			System.out.println("Número Positivo");
		} else {
			System.out.println("Número Negativo");
		}
		
		scanner.close();
	}

}
