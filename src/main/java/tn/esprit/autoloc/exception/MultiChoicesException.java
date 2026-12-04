package tn.esprit.autoloc.exception;

public class MultiChoicesException extends RuntimeException {
    public MultiChoicesException(String ressource, String id) {
        this(ressource, "identifiant ", id);
    }

    public MultiChoicesException(String ressource, String field, String value) {
        super(ressource + " trouvé plusieur foix avec " + field + "'" + value + "'");
    }
}
