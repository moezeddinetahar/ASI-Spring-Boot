package tn.esprit.autoloc.io;

import lombok.extern.slf4j.Slf4j;

// tout est journalisé, rien n'est retourné
@Slf4j
public class AgenceLoggerReporter implements IAgenceReporter {
    @Override
    public void putHeader(String msg) {
        log.info(msg);
    }

    @Override
    public void putTarif(String msg) {
        log.info(msg);
    }

    @Override
    public void putEffectif(String msg) {
        log.warn(msg);
    }

    @Override
    public String getString() {
        return "";
    }
}
