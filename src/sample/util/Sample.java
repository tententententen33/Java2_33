package sample.util;

public class Sample {

	String instanceField = "インスタンスフィールド";
	static String classField = "クラスフィールド";
	
	void instanceMethod() {
		System.out.println("どうも" + instanceField + "です");
	}
	static void ClassMethod () {
		System.out.println("どうも" + classField + "です");
	}
}
