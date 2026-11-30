package br.edu.armazem.modelo;
import java.io.Serializable;
public interface Fragil extends Serializable {
    double getTaxaEmbalagemEspecial();
    String getInstrucoesManuseio();
}
