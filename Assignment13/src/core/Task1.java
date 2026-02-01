package core;



public class Task1 {
	

	public static int function(String s) {
		int count=0;
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='e'||ch=='a'||ch=='u'||ch=='o'||ch=='i') {
				count++;
				
			}
			
		}
		return count;
	}
	
	
	public static int[] countLowerUpperCase(String s) {
		int upper=0;
		int lower=0;
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='a'&& ch<='z') {
				lower++;
			}
			if(ch>='A'&& ch<='Z') {
				upper++;
			}
		}
		return new int[]{upper, lower};
	}
	public static boolean palindromornot(String s) {
		int left=0;
		int right=s.length()-1;
		
		s.toLowerCase();
		while(left<right) {
			
			if(s.charAt(left)==s.charAt(right)) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		System.out.println(function("hello"));
		int[] result = countLowerUpperCase("HeLLo");
		System.out.println("Uppercase: " + result[0]);
		System.out.println("Lowercase: " + result[1]);
		
		System.out.println(palindromornot("madam"));
			
		
		}
	}

