package test08;

public class cytech08 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		String result = "";
		
		for (int i = 1; i <= 3; i++) {
			for (int j = 1; j <= i; j++) {
				result += "0";
			}
			
			result += "\n";
				
		}
		System.out.println(result);
	}

}
