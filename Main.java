package exercicio_Observador;

public class Main {
    public static void main(String[] args){

        // Adicionando cidades
        Cidade SJC = new Cidade("São José dos Campos");
        Cidade SP = new Cidade("São Paulo");
        Cidade PA = new Cidade("Porto Alegre");

        // Criando os Pontos de Coleta de Dados (PCDs)
        PCD RioSolimoes = new PCD("Solimões");
        PCD RioNegro = new PCD("Negro");
        PCD RioAmazonas = new PCD("Amazonas");

        // Adicionando na lista de Analises das Cidades os Rios
        SJC.addPCD(RioSolimoes);
        SJC.addPCD(RioNegro);
        SP.addPCD(RioNegro);
        PA.addPCD(RioAmazonas);
        PA.addPCD(RioNegro);
        PA.addPCD(RioSolimoes);

        // Adicionando os Observadores na lista dos Rios
        RioSolimoes.addObserverTemperatura(PA);
        RioSolimoes.addObserverPH(SJC);
        RioNegro.addObserverTemperatura(SJC);
        RioNegro.addObserverUmidadeAr(SP);
        RioNegro.addObserverPH(PA);
        RioAmazonas.addObserverPH(PA);

        // Atualizando condições de cada Rio e verificando os Observadores
        RioSolimoes.setTempAgua(30);
        RioNegro.setPHAgua(7);
        RioAmazonas.setUmidadeAr(90);
    }
}
