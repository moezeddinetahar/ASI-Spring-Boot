package tn.esprit.autoloc.io;

import java.util.logging.Logger;

public class AgenceHybridReporter implements IAgenceReporter {
    StringBuilder builder = new StringBuilder();
    Logger logger = Logger.getLogger(getClass().getName());
    @Override
    public void putHeader(String header) {
        logger.info(header);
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
