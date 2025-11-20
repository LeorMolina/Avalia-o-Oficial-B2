
import java.util.Objects;

public class Veiculo {

    private String chassi;
    private String modelo;
    private int ano;
    

    public Veiculo() {}

    public Veiculo(String chassi, String modelo, int ano) {
        this.chassi = chassi;
        this.modelo = modelo;
        this.ano = ano;
    }

    /**
     * Otimização: Implementação de equals e hashCode usando o chassi como chave.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Veiculo veiculo = (Veiculo) o;
        return Objects.equals(chassi, veiculo.chassi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(chassi);
    }

    @Override
    public String toString() {
        return "\n    Chassi: " + chassi +
               "\n    Modelo: " + modelo +
               "\n    Ano: " + ano;
    }

    // Getters e Setters
    public String getChassi() {
                 chassi;
                 

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
}