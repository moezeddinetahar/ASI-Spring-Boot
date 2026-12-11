package tn.esprit.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String ressource, Object id) {
        this(ressource, "l'identifiant", id);
    }

    // n'importe quel attribut (nom, immatriculation...) et n'importe quel type de valeur
    public ResourceNotFoundException(String ressource, String attribut, Object valeur) {
        super(ressource + " introuvable avec " + attribut + " " + valeur);
    }
}
