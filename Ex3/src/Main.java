import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		int a,b;
		
		System.out.println("Digite os números para saber se são multiplos");
		
		a = sc.nextInt();
		b = sc.nextInt();
		
		if ( a % b == 0 || b % a == 0 ) {
			System.out.println("MULTIPLOS");
		}else {
			System.out.println("NAO MULTIPLOS");
		}
		
		sc.close();
	}

}
