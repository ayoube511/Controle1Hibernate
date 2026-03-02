package ma.projet.dao;

import ma.projet.classes.Assurance;

import javax.persistence.NamedQuery;

public class AssuranceDao extends AbstractDao<Assurance, Integer> {
    public AssuranceDao () {
        super(Assurance.class);//passe la classe Produit au parent
    }



    //on pourra ajouter ici des méthodes plus tard
}