package tn.esprit.autoloc.io;

public interface IAgenceReporter {
    void putHeader(String msg);
    void putTarif(String msg);
    void putEffectif(String msg);

    // fin de rapport : traitée comme un en-tête par défaut
    default void putFooter(String msg) {
        putHeader(msg);
    }

    String getString();
}