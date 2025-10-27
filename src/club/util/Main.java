package club.util;

public class Main {

	public static void main(String[] args) {

		ClubMember clubMember1 = new ClubMember();
	
		clubMember1.name = "さとう";
		clubMember1.money = 5000;
		
		ClubMember clubMember2 = new ClubMember();
		clubMember2.name = "すずき";
		clubMember2.money = 30000;
		
		ClubMember clubMember3 = new ClubMember();
		clubMember3.name = "よしだ";
		clubMember3.money = 10000;
		
		ClubMember clubMember4 = new ClubMember();  
		clubMember4.name = "たなか"; 
		clubMember4.money = 100000;

		clubMember1.payFee(3000);
		clubMember2.payFee(3000);
		clubMember3.payFee(3000);
		clubMember4.payFee(3000);
		
		clubMember1.shopping(2000);
		clubMember4.shopping(5000);
	}

}
