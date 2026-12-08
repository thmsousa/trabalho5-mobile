package com.example.trabalho5.view;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.trabalho5.R;
import com.example.trabalho5.data.DadosTrajeto;
import com.example.trabalho5.service.TrajetoService;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int CODIGO_PERMISSOES = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnIniciar = findViewById(R.id.btnIniciarServico);
        Button btnParar = findViewById(R.id.btnPararServico);
        Button btnMapa = findViewById(R.id.btnAbrirMapa);

        pedirPermissoes();

        btnIniciar.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    != PackageManager.PERMISSION_GRANTED) {
                pedirPermissoes();
                return;
            }

            DadosTrajeto.getInstance().limpar();

            Intent intent = new Intent(this, TrajetoService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(intent);
            } else {
                startService(intent);
            }
            Toast.makeText(this, "Foreground Service iniciado", Toast.LENGTH_SHORT).show();
        });

        btnParar.setOnClickListener(v -> {
            Intent intent = new Intent(this, TrajetoService.class);
            stopService(intent);
            Toast.makeText(this, "Serviço parado", Toast.LENGTH_SHORT).show();
        });

        btnMapa.setOnClickListener(v -> {
            Intent intent = new Intent(this, MapaTrajetoActivity.class);
            startActivity(intent);
        });
    }

    private void pedirPermissoes() {
        List<String> lista = new ArrayList<>();

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            lista.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                lista.add(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

        if (!lista.isEmpty()) {
            requestPermissions(lista.toArray(new String[0]), CODIGO_PERMISSOES);
        }
    }
}