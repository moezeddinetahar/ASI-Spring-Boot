package tn.esprit.autoloc.exception;

public class MultiChoicesException extends RuntimeException {
    public MultiChoicesException(String ressource, String attribut, Object valeur) {
        super("Plusieurs " + ressource + " trouvés avec " + attribut + " " + valeur);
    }
}
