package ma.projet.dao;

import java.util.List;

/**
 * Interface générique pour les opérations DAO (Data Access Object)
 * @param <T>  Type de l'entité (ex. Produit, Categorie, Commande, ...)
 * @param <ID> Type de la clé primaire (ex. Integer, Long, ...)
 */
public interface IDao<T, ID> {

    /**
     * Crée une nouvelle entité dans la base
     * @param entity l'entité à persister
     * @return l'entité persistée (avec ID généré)
     */
    T create(T entity);

    /**
     * Met à jour une entité existante
     * @param entity l'entité modifiée
     * @return l'entité mise à jour
     */
    T update(T entity);

    /**
     * Supprime une entité
     * @param entity l'entité à supprimer
     */
    void delete(T entity);

    /**
     * Supprime une entité par son ID
     * @param id la clé primaire
     */
    void deleteById(ID id);

    /**
     * Récupère une entité par son ID
     * @param id la clé primaire
     * @return l'entité trouvée ou null
     */
    T findById(ID id);

    /**
     * Récupère toutes les entités de ce type
     * @return liste complète
     */
    List<T> findAll();
}