package com.supdeco.dao;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.supdeco.model.Cours;

/**
 * DAO en mémoire : les données sont perdues à l'arrêt de l'application.
 * Les méthodes sont synchronisées car la servlet est partagée entre les requêtes.
 */
public class CoursDAO {

    private final Map<Integer, Cours> store = new LinkedHashMap<>();
    private int sequence = 0;

    public CoursDAO() {
        // Jeu de données initial (12 cours => 3 pages de 5)
        save(new Cours(0, "INF101", "Algorithmique et structures de données", 6, "Ibrahima Diop"));
        save(new Cours(0, "INF102", "Programmation Java", 6, "Aïssatou Ndiaye"));
        save(new Cours(0, "INF201", "Bases de données relationnelles", 5, "Moussa Fall"));
        save(new Cours(0, "INF202", "Développement web (HTML/CSS/JS)", 4, "Fatou Sow"));
        save(new Cours(0, "INF301", "Architecture MVC avec Jakarta EE", 5, "Cheikh Ba"));
        save(new Cours(0, "RES101", "Réseaux informatiques", 4, "Mamadou Sy"));
        save(new Cours(0, "MGT101", "Management de projet", 3, "Khady Gueye"));
        save(new Cours(0, "MKT101", "Marketing digital", 3, "Awa Thiam"));
        save(new Cours(0, "FIN101", "Comptabilité générale", 4, "Ousmane Kane"));
        save(new Cours(0, "LNG101", "Anglais professionnel", 2, "Mariama Diallo"));
        save(new Cours(0, "SEC201", "Sécurité des systèmes d'information", 4, "Abdoulaye Faye"));
        save(new Cours(0, "IA301", "Introduction à l'intelligence artificielle", 5, "Seynabou Mbaye"));
    }

    public synchronized List<Cours> findAll() {
        List<Cours> copie = new ArrayList<>();
        for (Cours c : store.values()) {
            copie.add(new Cours(c));
        }
        return copie;
    }

    public synchronized Optional<Cours> findById(int id) {
        Cours c = store.get(id);
        return c == null ? Optional.empty() : Optional.of(new Cours(c));
    }

    public synchronized Optional<Cours> findByCode(String code) {
        for (Cours c : store.values()) {
            if (c.getCode().equalsIgnoreCase(code)) {
                return Optional.of(new Cours(c));
            }
        }
        return Optional.empty();
    }

    /** Insère (id = 0 ou inconnu) ou met à jour (id existant). Retourne le cours enregistré. */
    public synchronized Cours save(Cours cours) {
        Cours aStocker = new Cours(cours);
        if (aStocker.getId() == 0 || !store.containsKey(aStocker.getId())) {
            aStocker.setId(++sequence);
        }
        store.put(aStocker.getId(), aStocker);
        cours.setId(aStocker.getId());
        return new Cours(aStocker);
    }

    public synchronized boolean delete(int id) {
        return store.remove(id) != null;
    }

    public synchronized int count() {
        return store.size();
    }
}
