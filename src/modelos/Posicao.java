package modelos;

import interfaces.ITipoCasa;

public class Posicao{
    ITipoCasa dadoCasa;
    Posicao anterior;
    Posicao proxima;

    public Posicao(ITipoCasa dadoCasa) {
        this.dadoCasa = dadoCasa;
    }
}
