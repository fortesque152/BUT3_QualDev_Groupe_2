package dao;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FileReader {

	private static final String FICHIER_PAR_DEFAUT = "src/tondeuse.txt";

	private final String chemin;

	public FileReader() {
		this(FICHIER_PAR_DEFAUT);
	}

	public FileReader(String chemin) {
		this.chemin = chemin;
	}

	/** @return tout le contenu du fichier, les lignes étant mises bout à bout. */
	public String read() throws FileNotFoundException {
		return String.join("", readLines());
	}

	/** @return les lignes du fichier, sans les lignes vides. */
	public List<String> readLines() throws FileNotFoundException {
		List<String> lignes = new ArrayList<>();
		try (Scanner scanner = new Scanner(new File(chemin), "UTF-8")) {
			while (scanner.hasNextLine()) {
				String ligne = scanner.nextLine();
				if (!ligne.trim().isEmpty()) {
					lignes.add(ligne);
				}
			}
		}
		return lignes;
	}
}
