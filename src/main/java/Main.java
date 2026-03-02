import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;

/**
 * Classe de test principale pour valider toutes les fonctionnalités
 * Couche Présentation : appelle uniquement les services, affiche les résultats
 */
public class Main {

    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy");

    public static void main(String[] args) {
        // On s'assure que Hibernate est initialisé
        HibernateUtil.getSessionFactory(); // force le chargement

        // Toujours fermer proprement
        HibernateUtil.shutdown();
        }
    }


