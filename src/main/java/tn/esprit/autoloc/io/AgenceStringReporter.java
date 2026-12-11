package tn.esprit.autoloc.io;

// tout est accumulé dans la chaîne retournée
public class AgenceStringReporter implements IAgenceReporter {
    private final StringBuilder builder = new StringBuilder();

    @Override
    public void putHeader(String msg) {
        builder.append(msg);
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
