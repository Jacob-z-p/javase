// 1.导包，找到Scanner这个类在哪里
import java.util.Scanner;

public class code01 {
	public static void main(String[] args) {
		// 2.创建对象，表示现在要准备用Scanner这个类了
		Scanner sc = new Scanner(System.in);
		
		// 3.接收数据
		int inputIntData = sc.nextInt();
		
		System.out.println(inputIntData);
	}
}