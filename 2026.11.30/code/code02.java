import java.util.Scanner;

public class code02 {
	public static void main(String[] args) {
		// 2.创建对象，表示现在要准备用Scanner这个类了
		Scanner sc = new Scanner(System.in);
		
		int intNum1 = sc.nextInt();
		int intNum2 = sc.nextInt();
		
		System.out.println(intNum1 + intNum2);
	}
}