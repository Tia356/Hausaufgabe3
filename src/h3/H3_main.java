package h3;

public class H3_main {

	public static void main(String[] args) {
		int max = 5;
		int fix = 2;
		int wartend = 2;
		boolean istVoll = false;
		
		int nochzuhaben = max - fix; 

        if (nochzuhaben > 0 && wartend > 0) {
            if (wartend >= nochzuhaben) {
                fix += nochzuhaben;
                wartend -= nochzuhaben;
            } else {
                fix += wartend;
                wartend = 0;
            }
        }
        istVoll = (fix == max);
        System.out.println( fix );
        System.out.println( wartend );
        System.out.println( istVoll );

	}

}
