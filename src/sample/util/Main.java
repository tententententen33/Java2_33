package sample.util;

public class Main {
	public static void main(String[] args) {
		System.out.println(Sample.classField);
		Sample.ClassMethod();
		
		Sample s1 = new Sample();
		
		System.out.println(s1.instanceField);
		s1.instanceMethod();
		
	}

}
