package task2;

import java.io.IOException;
import java.util.*;

import de.tha.prog2.tools.*;

public class TableBundesliega {

	public static List<TableData> berechneTabelle(int bisSpieltag, GameDataProvider provider) {
		Map<String, TableData> vereine = new HashMap<>();

		for (int spieltag = 1; spieltag <= bisSpieltag; spieltag++) {
			List<Game> spiele = provider.getGames(spieltag);
			if (spiele == null)
				continue;

			for (Game game : spiele) {

				if (!(vereine.containsKey(game.awayTeam))) {
					vereine.put(game.awayTeam, new TableData(game.awayTeam));

				}
				if (!(vereine.containsKey(game.homeTeam))) {
					vereine.put(game.homeTeam, new TableData(game.homeTeam));

				}

				TableData home = vereine.get(game.homeTeam);
				TableData away = vereine.get(game.awayTeam);

				home.tore += game.homeGoals;
				home.gegentore += game.awayGoals;
				home.spiele++;

				away.tore += game.awayGoals;
				away.gegentore += game.homeGoals;
				away.spiele++;

				if (game.homeGoals > game.awayGoals) {

					home.punkte += 3;
					home.siege++;
					away.niederlagen++;
				} else if (game.homeGoals < game.awayGoals) {

					away.punkte += 3;
					away.siege++;
					home.niederlagen++;
				} else {

					home.punkte++;
					home.unentschieden++;
					away.punkte++;
					away.unentschieden++;
				}

			}

		}
		List<TableData> tabelle1 = new ArrayList<>(vereine.values());
		tabelle1.sort(new Comparator<TableData>() {

			@Override
			public int compare(TableData o1, TableData o2) {
				if (o2.punkte != o1.punkte) {
					return o2.punkte - o1.punkte;
				} else if (o2.goaldiff() != o1.goaldiff()) {
					return o2.goaldiff() - o1.goaldiff();
				} else {
					return o2.tore - o1.tore;
				}
			}
		});
		return tabelle1;

	}

	public static void main(String[] args) throws IOException {

		System.out.println("Geben Sie den gew¨unschten Spieltag ein:");

		GameDataProvider gdp = new GameDataProvider();
		Scanner scanner = new Scanner(System.in);
		int tag = scanner.nextInt();
		List<TableData> liste = new ArrayList<>();
		liste = berechneTabelle(tag, gdp);
		System.out.println("====== Tabelle nach Spieltag " + tag + " ======");
		System.out.printf("%-5s %-30s %4s %4s %4s %4s %8s %5s %5s%n", "Platz", "Verein", "Sp", "S", "U", "N", "T:GT",
				"TD", "Pkte");
		int place = 1;

		for (TableData tableData : liste) {
			System.out.printf("%-5d %-30s %4d %4d %4d %4d %4d:%-4d %5d %5d%n", place++, tableData.name,
					tableData.spiele, tableData.siege, tableData.unentschieden, tableData.niederlagen, tableData.tore,
					tableData.gegentore, tableData.goaldiff(), tableData.punkte);

		}

	}
}
