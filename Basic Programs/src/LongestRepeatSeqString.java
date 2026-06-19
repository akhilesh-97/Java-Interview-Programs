
public class LongestRepeatSeqString {
	
	public static String lrs(String s, String t) {
		
		int min = Math.min(s.length(),t.length());
		
		for(int i=0; i<min; i++) {
			if(s.charAt(i)!=t.charAt(i)) {
				return s.substring(0,i);
			}
		}
		
		return s.substring(0,min);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "abcdfghubcdf";
		String lrs= "";
		int n = str.length();
		
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				String x = lrs(str.substring(i,n),str.substring(j,n)); 
				if(x.length()>lrs.length()) lrs = x;
			}
		}
		System.out.println("LRS is: "+lrs);
	}

}
