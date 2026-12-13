package estrutura;

import modelos.Carta;
import services.Baralhoservice;

/**
 * Compatibilidade: a implementação das pilhas e dos efeitos fica no serviço.
 */
public class Baralho {
    private final Baralhoservice service;

    public Baralho() {
        this.service = new Baralhoservice();
    }

    public Baralho(long semente) {
        this.service = new Baralhoservice(semente);
    }

    public void montarBaralho(Carta[] cartas) {
        service.montarBaralho(cartas);
    }

    public Carta tirarCarta() {
        return service.tirarCarta();
    }

    public void reabastecer() {
        service.reabastecer();
    }

    public boolean isVazio() {
        return service.isVazio();
    }
}
