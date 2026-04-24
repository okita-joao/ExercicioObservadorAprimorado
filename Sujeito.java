package exercicio_Observador;

// Bibliotecas utilizadas
import java.util.List;
import java.util.ArrayList;

public class Sujeito {
    // Atributos da classe Sujeito
    private List<ObservadorTemperatura> observadoresTemperatura = new ArrayList<>();
    private List<ObservadorPH> observadoresPH = new ArrayList<>();
    private List<ObservadorUmidadeAr> observadoresUmidadeAr = new ArrayList<>();
    
    // Construtor sujeito
    public Sujeito() {}

    // Método para adicionar Observadores
    public void addObserverTemperatura(ObservadorTemperatura o){
        this.observadoresTemperatura.add(o);
    }

    public void addObserverPH(ObservadorPH o){
        this.observadoresPH.add(o);
    }

    public void addObserverUmidadeAr(ObservadorUmidadeAr o){
        this.observadoresUmidadeAr.add(o);
    }

    // Método para remover Observadores
    public void removeObserverTemperatura(ObservadorTemperatura o){
        this.observadoresTemperatura.remove(o);
    }

    public void removeObserverPH(ObservadorPH o){
        this.observadoresPH.remove(o);
    }

    public void removeObserverUmidadeAr(ObservadorUmidadeAr o){
        this.observadoresUmidadeAr.remove(o);
    }

    // Método para notificar os Observadores
    protected void notificaObservadoresTemperatura(){
        for (int i = 0; i < this.observadoresTemperatura.size(); i++){
            this.observadoresTemperatura.get(i).updateTemperatura(this);
        }
    }

    protected void notificaObservadoresPH(){
        for (int i = 0; i < this.observadoresPH.size(); i++){
            this.observadoresPH.get(i).updatePH(this);
        }
    }

    protected void notificaObservadoresUmidadeAr(){
        for (int i = 0; i < this.observadoresUmidadeAr.size(); i++){
            this.observadoresUmidadeAr.get(i).updateUmidadeAr(this);
        }
    }

    /*
    Nota: A classe Sujeito deve comportar os métodos de notificação para
    quaisquer tipo de Observadores implementados, ou seja, ela provê ex-
    tensibilidade e customização de acordo do interesse dos Observadores
    aos Eventos/Estados do Sujeito. Isso nos possibilita criar Observers
    que não estudam necessariamente todas as condições climáticas  de um
    determinado Rio, mas apenas sua Umidade Relativa do Ar, ou o seu pH.
    */
}
