import java.util.Scanner;


public class checkAlcApp {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		DrinkServiceCheck drinkCheck = new DrinkServiceCheck();
		
		String title = drinkCheck.printTitle();
		System.out.println(title);
		
		System.out.println("生まれた西暦を入力してください。");
		int year = sc.nextInt();
		sc.nextLine();
		
		int age = drinkCheck.ageCalc(year);
		System.out.println("今年" + age + "歳になります。");
		
		System.out.println("本日、運転しているか回答してください。");
		System.out.println("はい(Y) または いいえ(N)");
		String driver = sc.nextLine();
		boolean AlcServe = drinkCheck.lastCheck(age,driver);
		
		if(AlcServe) {
			System.out.println("アルコール飲料の提供ができます。");
		}else {
			System.out.println("ソフトドリンクのみ提供ができます。");
		}
		sc.close();
	}
}
