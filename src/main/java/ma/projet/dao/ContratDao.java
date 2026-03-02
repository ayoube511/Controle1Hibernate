package ma.projet.dao;

import ma.projet.classes.Contrat;
import ma.projet.classes.Contrat;

import javax.persistence.NamedQuery;

public class ContratDao extends AbstractDao<Contrat, Integer> {
    public ContratDao () {
        super(Contrat.class);
    }



    //on pourra ajouter ici des méthodes plus tard
}