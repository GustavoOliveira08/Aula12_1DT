import static java.lang.String.format;
public class exerc02_for
{
	public static void main(String[] args) {
	    for(float i = 1.0f; i <= 5.01; i += 0.01){
	        System.out.printf("%.2f%n", i);
	         i += 0.01;
	}
	    }
}
