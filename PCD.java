package exercicio_Observador;

public class PCD extends Sujeito{
    // Atributos importantes fornecidos pelo PCD
    private String rio;
    private double tempAgua;
    private double pHAgua;
    private double umidadeAr;

    // Método Construtor
    public PCD(String rio){
        this.rio = rio;
        this.tempAgua = 28;
        this.pHAgua = 6;
        this.umidadeAr = 85;
    }

    // Getters e Setters
    public String getRio(){
        return this.rio;
    }

    public void setTempAgua(double t){
        this.tempAgua = t;
        this.notificaObservadoresTemperatura();
    }

    public double getTempAgua(){
        return this.tempAgua;
    }

    public void setPHAgua(double ph){
        this.pHAgua = ph;
        this.notificaObservadoresPH();
    }

    public double getPHAgua(){
        return this.pHAgua;
    }

    public void setUmidadeAr(double u){
        this.umidadeAr = u;
        this.notificaObservadoresUmidadeAr();
    }

    public double getUmidadeAr(){
        return this.umidadeAr;
    }
}
