package org.example;

public class FreteNormal implements EstrategiaFrete {
    @Override
    public double calcular(double distanciaEmKm) {
        return distanciaEmKm * 1.50;
    }
}