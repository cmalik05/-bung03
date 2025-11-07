package h2;

public class H2_Main {

	public static void main(String[] args) {
		int jahr = 2032;
		boolean schalt = false;
		if (jahr % 4 == 0 & jahr % 100>0 | jahr % 400 == 0) {
			schalt = true;
		} else if (jahr % 4 > 0 || jahr % 100 == 0) {

			schalt = false;
		}

		System.out.println(schalt);
	}

}
