package core;

public class Task2 {
	//reverse string 
	public static String reverseString(String s) {
		char arr[]= s.toCharArray();
		int len=arr.length-1;
		String b="";
		for(int i=len;i>=0;i--) {
			b+=arr[i];
			
		}
		
	
		return b;
	}
	//check palindrom or not 
	public static boolean checkPalindromIgnorcase(String s) {
		int left=0;
		int right=s.length();
		
		s.toLowerCase();
		
		while(left<right) {
			
			if(s.charAt(left)!=s.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}
	//check palindrom or not ignore special charcter
	public static boolean checkPalindromIgnorSpecialchar(String s) {
		int left=0;
		int right=s.length();
		
		s.toLowerCase();
		
		
		while(left<right) {
			   while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
		            left++;
		        }

		        while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
		            right--;
		        }
			
			if(s.charAt(left)!=s.charAt(right)) {
				return false;
			}
			left++;
			right--;
			
		}
		return true;
	}
	
	public static void main(String[] args) {
		System.out.println(reverseString("hello"));
		
		checkPalindromIgnorcase("madam");
		checkPalindromIgnorSpecialchar("mada@m");
		
	}

}
