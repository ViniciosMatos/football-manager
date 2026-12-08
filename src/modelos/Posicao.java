package modelos;

import interfaces.ITipoCasa;

public class Posicao{
    public ITipoCasa dadoCasa;
    public Posicao anterior;
    public Posicao proxima;

    public Posicao(ITipoCasa dadoCasa) {
        this.dadoCasa = dadoCasa;
    }
}
