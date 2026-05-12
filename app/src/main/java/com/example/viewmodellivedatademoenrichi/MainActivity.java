package com.example.viewmodellivedatademoenrichi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private CounterViewModel viewModel;

    private TextView tvCount;
    private Button btnIncrement;
    private Button btnDecrement;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les composants XML
        tvCount = findViewById(R.id.tvCount);
        btnIncrement = findViewById(R.id.btnIncrement);
        btnDecrement = findViewById(R.id.btnDecrement);
        btnReset = findViewById(R.id.btnReset);

        // Création/Récupération du ViewModel
        // Le ViewModel survit aux rotations d’écran
        viewModel = new ViewModelProvider(this).get(CounterViewModel.class);

        // Observation du LiveData
        // Mise à jour automatique de l’UI
        viewModel.getCount().observe(this, new Observer<Integer>() {
            @Override
            public void onChanged(Integer newCount) {

                tvCount.setText(String.valueOf(newCount));
            }
        });

        // Incrémentation
        btnIncrement.setOnClickListener(v -> {
            viewModel.increment();
        });

        // Décrémentation
        btnDecrement.setOnClickListener(v -> {
            viewModel.decrement();
        });

        // Réinitialisation
        btnReset.setOnClickListener(v -> {
            viewModel.reset();
        });
    }
}