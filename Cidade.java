package exercicio_Observador;

// Bibliotecas utilizadas na implementação da classe
import java.util.List;
import java.util.ArrayList;

public class Cidade implements ObservadorTemperatura, ObservadorPH, ObservadorUmidadeAr{
    // Atributos da classe Cidade
    private String nomeCidade;
    private List<PCD> rios = new ArrayList<>();
    
    // Método Construtor
    public Cidade(String nome){
        this.nomeCidade = nome;
    }

    // Getters e Setters
    public String getNomeCidade(){
        return this.nomeCidade;
    }

    public void setRios(List<PCD> r){
        this.rios = new ArrayList<>(r);
    }

    public List<PCD> getRios(){
        return this.rios;
    }

    // Método para adicionar um rio para análise
    public void addPCD(PCD pcd){
        this.rios.add(pcd);
    }

    // Método para remover um rio da lista de análises
    public void removePCD(PCD pcd){
        this.rios.remove(pcd);
    }

    // Método que consulta os dados atuais de todos os rios observados pela Cidade
    public void consultaRios(){
        PCD temp;
        for (int i = 0; i < this.rios.size(); i++){
            temp = this.rios.get(i);
            System.out.printf("%s - PCD Rio %s\nDados coletados:\nTemperatura da Água: %.2f°C\npH da Água: %.2f\nUmidade Relativa do Ar: %.2f", this.getNomeCidade(), temp.getRio(), temp.getTempAgua(), temp.getPHAgua(), temp.getUmidadeAr());
        }
    }

    // Implementação dos update's (callbacks)
    /* Nesse caso a implementação dos callbacks apenas printa no console o "nome da cidade" +
    "nome do rio" e a condição climática desse rio que foi atualizada. Caso você compare com 
    a primeira versão do programa, essa versão atual atende melhor aos princípios de Segrega-
    ção de Interfaces e o Princípio de Aberto/Fechado, pois caso outras unidades de estudos
    desses rios seja especializada apenas na análise de Temperatura por exemplo, é bem mais 
    simples de criar essa nova classe de Observador. */
    
    public void updateTemperatura(Sujeito s){
        if (s instanceof PCD pcd){
            System.out.printf("\n%s - PCD Rio %s\nDados coletados:\nTemperatura da Água: %.2f°C\n", this.getNomeCidade(), pcd.getRio(), pcd.getTempAgua());
        }
        else {
            throw new IllegalArgumentException("Erro na chamada do método updateTemperatura() da classe Cidade.");
        }
    }

    public void updatePH(Sujeito s){
        if (s instanceof PCD pcd){
            System.out.printf("\n%s - PCD Rio %s\nDados coletados:\npH da Água: %.2f\n", this.getNomeCidade(), pcd.getRio(), pcd.getPHAgua());
        }
        else {
            throw new IllegalArgumentException("Erro na chamada do método updatePH() da classe Cidade.");
        }
    }

    public void updateUmidadeAr(Sujeito s){
        if (s instanceof PCD pcd){
            System.out.printf("\n%s - PCD Rio %s\nDados coletados:\nUmidade Relativa do Ar: %.2f\n", this.getNomeCidade(), pcd.getRio(), pcd.getUmidadeAr());
        }
        else {
            throw new IllegalArgumentException("Erro na chamada do método updateUmidadeAr() da classe Cidade.");
        }
    }
}