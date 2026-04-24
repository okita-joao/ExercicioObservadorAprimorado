package exercicio_Observador;

public interface ObservadorUmidadeAr {
    /*
    O método  uptadeUmidadeAr()  da classe ObservadorUmidadeAr é  um  callback
    esruturado num tipo pull, ou seja, a maneira como que ele lida com eventos 
    é recebendo como providência o próprio Sujeito, devido a implementação dos
    métodos callback nos Observadores.
    */
    public void updateUmidadeAr(Sujeito s);
}
