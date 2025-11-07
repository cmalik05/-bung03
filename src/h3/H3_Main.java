package h3;

public class H3_Main {

	public static void main(String[] args) {
		int max = 5;
		int fix = 2;
		int wartend = 2;
		int fix1 = max - fix;
		boolean istVoll = false;

		if (max == fix) {
			istVoll = true;
		} else if (fix1 > 0 & wartend > 0) {
			if (wartend>fix1) {
				fix +=fix1;
				wartend-=fix1;
			}else {
				fix+=wartend;
				wartend=0;
			}
		}
		
		if(istVoll) {
			System.out.println("Ist die Veranstaltung voll?  JA");
		}else {
			System.out.println("Ist die Veranstaltung voll?  NEIN");
		}
		System.out.println("Maximale anzahl an Plätze: "+max);
		System.out.println("wie viele haben schon einen Fixplatz: "+ fix);
		System.out.println("Wie viele sind noch auf der Warteliste: "+wartend);	}

}
