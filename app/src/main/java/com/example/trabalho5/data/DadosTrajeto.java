package com.example.trabalho5.data;

import org.osmdroid.util.GeoPoint;
import java.util.ArrayList;
import java.util.List;

public class DadosTrajeto {
    private static DadosTrajeto instance;
    private final ArrayList<GeoPoint> pontos = new ArrayList<>();

    private DadosTrajeto() {}

    public static synchronized DadosTrajeto getInstance() {
        if (instance == null) {
            instance = new DadosTrajeto();
        }
        return instance;
    }

    public synchronized void adicionarPonto(double latitude, double longitude) {
        pontos.add(new GeoPoint(latitude, longitude));
    }

    public synchronized List<GeoPoint> getPontos() {
        return new ArrayList<>(pontos);
    }

    public synchronized void limpar() {
        pontos.clear();
    }
}