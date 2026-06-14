package pt.estg.poo.inem.dto;

import java.io.Serializable;

public class ContextStatsDTO implements Serializable {
    private int nationalCount;
    private int internationalCount;

    public ContextStatsDTO(int nationalCount, int internationalCount) {
        this.nationalCount = nationalCount;
        this.internationalCount = internationalCount;
    }

    public int getNationalCount() {
        return nationalCount;
    }

    public int getInternationalCount() {
        return internationalCount;
    }

    @Override
    public String toString() {
        return "Estatística [Nacionais: " + nationalCount + " | Internacionais: " + internationalCount + "]";
    }
}