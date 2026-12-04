package tn.esprit.autoloc.io;

import lombok.extern.slf4j.Slf4j;
import tn.esprit.autoloc.domain.Agence;

@Slf4j
public class RapportConsole implements Rapport {
    private final Rapport delegue;

    public RapportConsole(Rapport delegue) {
        this.delegue = delegue;
    }

    @Override
    public void entete(Agence agence) {
        log.info("Agence #{} - {} - Tel : {}",
                agence.getIdAgence(), agence.getNom(), agence.getTelephone());
    }

    @Override
    public void total(double total) {
        delegue.total(total);
    }

    @Override
    public String contenu() {
        return delegue.contenu();
    }
}
