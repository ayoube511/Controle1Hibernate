package ma.projet.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Classe utilitaire pour gérer la SessionFactory Hibernate.
 * On crée UNE SEULE SessionFactory pour toute l'application (pattern Singleton).
 */
public class HibernateUtil {

    // La SessionFactory est créée une seule fois et réutilisée partout
    private static final SessionFactory sessionFactory = buildSessionFactory();

    /**
     * Méthode privée qui construit la SessionFactory à partir de hibernate.cfg.xml
     */
    private static SessionFactory buildSessionFactory() {
        try {
            // Charge le fichier hibernate.cfg.xml depuis le classpath (src/main/resources)
            // .configure() cherche automatiquement le fichier par défaut
            return new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            // En cas d'erreur au démarrage (mauvaise config, driver manquant, etc.)
            System.err.println("Erreur fatale lors de la création de la SessionFactory : " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Méthode publique pour récupérer la SessionFactory unique
     * @return la SessionFactory
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /**
     * Méthode pour fermer proprement la SessionFactory à la fin de l'application
     * (à appeler dans un bloc finally ou shutdown hook si besoin)
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("SessionFactory fermée correctement.");
        }
    }
}
