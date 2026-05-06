package org.example;

public class Pedido {
    private double distanciaEmKm;
    private EstrategiaFrete estrategiaFrete;

    public Pedido(double distanciaEmKm, EstrategiaFrete estrategiaFrete) {
        this.distanciaEmKm = distanciaEmKm;
        this.estrategiaFrete = estrategiaFrete;
    }

    public void setEstrategiaFrete(EstrategiaFrete estrategiaFrete) {
        this.estrategiaFrete = estrategiaFrete;
    }

    public double calcularValorFrete() {
        return estrategiaFrete.calcular(this.distanciaEmKm);
    }
}