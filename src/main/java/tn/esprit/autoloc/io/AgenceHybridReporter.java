package tn.esprit.autoloc.io;

import lombok.extern.slf4j.Slf4j;

// l'en-tête est journalisé, le reste est accumulé dans la chaîne retournée
@Slf4j
public class AgenceHybridReporter implements IAgenceReporter {
    private final StringBuilder builder = new StringBuilder();

    @Override
    public void putHeader(String msg) {
        log.info(msg);
    }

    @Override
    public void putTarif(String msg) {
        builder.append(msg);
    }

    @Override
    public void putEffectif(String msg) {
        builder.append(msg);
    }

    @Override
    public String getString() {
        return builder.toString();
    }
}
