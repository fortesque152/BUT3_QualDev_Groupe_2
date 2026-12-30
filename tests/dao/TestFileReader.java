package dao;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;

public class TestFileReader {

    @Rule
    public TemporaryFolder dossier = new TemporaryFolder();

    @Test
    public void testLireLesLignesSansLesLignesVides() throws IOException {
        File fichier = dossier.newFile("drone.txt");
        Files.write(fichier.toPath(), Arrays.asList("10 10 5", "", "2 2 N"));

        assertEquals(Arrays.asList("10 10 5", "2 2 N"), new FileReader(fichier.getPath()).readLines());
    }

    @Test(expected = FileNotFoundException.class)
    public void testFichierIntrouvable() throws FileNotFoundException {
        new FileReader("inexistant.txt").readLines();
    }
}
