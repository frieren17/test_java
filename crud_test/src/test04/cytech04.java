package test04;

import java.time.Instant;

public class cytech04 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		long epochSeconds = Instant.now().getEpochSecond();
        System.out.println("現在の秒数: " + epochSeconds);
        
        int tng = (int)(epochSeconds % 2);

        switch (tng) {
            case 0:
                System.out.println("偶数です");
                break;
            case 1:
                System.out.println("奇数です");
                break;
            default:
                System.out.println("予期しない値です");
        }
	}

}
