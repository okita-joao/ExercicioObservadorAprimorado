package exercicio_Observador;

public interface ObservadorTemperatura{
    /*
    O método uptadeTemperatura() da classe Observadortemperatura é um callback
    esruturado num tipo pull, ou seja, a maneira como que ele lida com eventos 
    é recebendo como providência o próprio Sujeito, devido a implementação dos
    métodos callback nos Observadores.
    */
    public void updateTemperatura(Sujeito s);
}
