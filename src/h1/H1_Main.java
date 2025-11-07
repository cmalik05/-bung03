package h1;

public class H1_Main {

	public static void main(String[] args) {
		double guthaben = -100.0, monEingang = 200.0;
		int rating = -2;
		boolean warnhinweis = false, negativ = false;
		double Bg = guthaben;//Betrag von guthaben
		double BmE = monEingang;//Betrag von monEingang

		if (guthaben < 0) {
			Bg = guthaben * (-1);
		}
		if (monEingang < 0) {
			BmE = monEingang * (-1);
		}

		if (guthaben < 0) {
			negativ = true;
		}

		if (guthaben > 0) {
			rating = 3;

		} else if (guthaben == 0.0) {
			rating = 2;

		} else if (guthaben < 0 && BmE >= Bg) {
			rating += 1;

		} else if (guthaben < 0 && BmE < Bg) {
			rating -= 1;
		} else if (guthaben < 0 && BmE < Bg && rating < 0) {
			warnhinweis = true;
		}
		System.out.println("negativ: " + negativ);
		System.out.println("warnhinweis: " + warnhinweis);
		System.out.println("rating: " + rating);

	}
}
