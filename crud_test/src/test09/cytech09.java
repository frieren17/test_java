package test09;

public class cytech09 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		int [][] scores = {
			{82, 70, 95, 90},
			{78, 80, 55, 69},
			{93, 100, 88, 96},
			{69, 90, 75, 84}
		};
		
		String[] subjects = {"国語", "数学", "理科", "社会"};
		
		for (int i = 0; i < scores.length; i++) {
			System.out.print("学生" + (i + 1) + " ");
			for (int j = 0; j < scores[i].length; j++) {
				System.out.print(subjects[j] + ":" + scores[i][j]);
				if (j < scores[i].length -1) {
					System.out.print(",");
				}
			}
			System.out.println();
		}
	}

}
