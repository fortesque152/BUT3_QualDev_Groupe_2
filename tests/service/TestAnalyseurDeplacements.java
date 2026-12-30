package service;

import enumerations.EDeplacement;
import interfaces.IInstruction;
import modele.Case3D;
import modele.Drone;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static enumerations.EDirection.NORTH;
import static org.junit.Assert.*;

public class TestAnalyseurDeplacements {

    private final AnalyseurDeplacements analyseur = new AnalyseurDeplacements();

    @Test
    public void testLireDesCommandes() {
        List<IInstruction> instructions = analyseur.analyser(Collections.singletonList("T  AM"));
        assertEquals(2, instructions.size());
        assertEquals(EDeplacement.T, ((InstructionCommande) instructions.get(0)).getCommande());
        assertEquals(EDeplacement.AM, ((InstructionCommande) instructions.get(1)).getCommande());
    }

    @Test
    public void testLesInstructionsPilotentLeDrone() throws Exception {
        Drone drone = new Drone(10, 10, 5, 2, 2, NORTH);
        for (IInstruction instruction : analyseur.analyser(Arrays.asList("T M", "ALLER 7 5 2"))) {
            instruction.executer(drone);
        }
        assertEquals(new Case3D(7, 5, 2), drone.getCaseFinale());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCommandeInconnue() {
        analyseur.analyser(Collections.singletonList("T Z"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCibleIncomplete() {
        analyseur.analyser(Collections.singletonList("ALLER 1 2"));
    }
}
