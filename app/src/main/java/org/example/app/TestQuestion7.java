package org.example.app;

import java.util.List;

public class TestQuestion7 {
    public static void main(String[] args) {
        Chapitre intro = new Chapitre("Introduction", List.of("p1", "p2"));
        Chapitre partie1 = new Chapitre("Partie 1", List.of("p1", "p2", "p3"));
        Chapitre conclusion = new Chapitre("Conclusion", List.of("p1"));

        Memoire memoire = new Memoire("Mémoire de test", List.of(intro, partie1, conclusion));

        System.out.println("Titre : " + memoire.titre());
        System.out.println("Taille mémoire = " + memoire.taille());
    }
}
