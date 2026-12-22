import java.util.regex.*;
public class PivoteIndex
{
	public static void main(String[] args) {
	    
	    String t="text...123test23";
	    Pattern p=Pattern.compile("[^0-9a-zA-Z\\s]");
	    Matcher m=p.matcher(t);
	    int c=0;
	    while(m.find()){
	        c++;
	    }
	    System.out.print(c);
	}
}