package exercicio_Observador;

public interface ObservadorPH {
    /*
    O método uptadePH() da classe ObservadorPH é um callback esruturado num 
    tipo pull, ou seja, a maneira como que ele lida com eventos é recebendo
    como providência o próprio Sujeito,  devido a implementação dos métodos
    callback nos Observadores.
    */
    public void updatePH(Sujeito s);
}
