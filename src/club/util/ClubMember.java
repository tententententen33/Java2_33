package club.util;

public class ClubMember {

	String name;
	private static String clubName = "メディア研究会";
	int money;
	private static int clubFund = 0;
	
	void showInfo () {
		System.out.println(name + "さん/" + clubName + "/所持金：" + money + "円");
	}
	
	void shopping(int cost) {
		clubFund -= cost;
		System.out.println(name + "さんがサークル活動のための物品として" + cost + "円分の買い物をしました");
		System.out.println("【" + clubName + "】  部費残額：" + clubFund + "円 ");
	}
	
	void payFee (int fee) {
		money -= fee;
		clubFund += fee;
		System.out.println(name + "さんが部費  " + fee + "円を⽀払いました"); 
		System.out.println("【" + clubName + "】  部費合計：" + clubFund + "円 ");
	}
}
