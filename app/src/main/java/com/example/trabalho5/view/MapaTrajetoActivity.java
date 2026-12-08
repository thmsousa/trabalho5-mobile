package com.example.trabalho5.view;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.trabalho5.R;
import com.example.trabalho5.data.DadosTrajeto;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.Polyline;

import java.util.List;

public class MapaTrajetoActivity extends AppCompatActivity {

    private MapView map;
    private IMapController mapController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().setUserAgentValue("br.edu.ifto.trabalho5.monitoramento/1.0");
        setContentView(R.layout.activity_mapa_trajeto);

        map = findViewById(R.id.map);
        map.setMultiTouchControls(true);
        mapController = map.getController();
        mapController.setZoom(16.0);

        Button btnAtualizar = findViewById(R.id.btnAtualizar);
        btnAtualizar.setOnClickListener(v -> desenharCaminho());

        desenharCaminho();
    }

    private void desenharCaminho() {
        map.getOverlays().clear();
        List<GeoPoint> caminho = DadosTrajeto.getInstance().getPontos();

        if (caminho.isEmpty()) {
            Toast.makeText(this, "Nenhum trajeto registrado ainda.", Toast.LENGTH_SHORT).show();
            mapController.setCenter(new GeoPoint(-10.18444, -48.33361));
            return;
        }

        Polyline linha = new Polyline(map);
        linha.setPoints(caminho);
        linha.getOutlinePaint().setColor(Color.BLUE);
        linha.getOutlinePaint().setStrokeWidth(8f);
        map.getOverlays().add(linha);

        Marker inicio = new Marker(map);
        inicio.setPosition(caminho.get(0));
        inicio.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        inicio.setTitle("Início");
        map.getOverlays().add(inicio);

        GeoPoint ultimaPosicao = caminho.get(caminho.size() - 1);
        Marker fim = new Marker(map);
        fim.setPosition(ultimaPosicao);
        fim.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        fim.setTitle("Última posição (" + caminho.size() + " pontos)");
        map.getOverlays().add(fim);

        mapController.setCenter(ultimaPosicao);
        map.invalidate();
    }

    @Override
    protected void onResume() {
        super.onResume();
        map.onResume();
        desenharCaminho();
    }

    @Override
    protected void onPause() {
        super.onPause();
        map.onPause();
    }
}