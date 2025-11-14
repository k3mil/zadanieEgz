package com.example.grakoscikonsola;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ScrollView;
import android.widget.Toast;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private EditText numberOfDiceInput;
    private TextView consoleOutput;
    private Button throwButton, continueButton;
    private ScrollView scrollView;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        numberOfDiceInput = findViewById(R.id.numberOfDiceInput);
        consoleOutput = findViewById(R.id.consoleOutput);
        throwButton = findViewById(R.id.throwButton);
        continueButton = findViewById(R.id.continueButton);
        scrollView = findViewById(R.id.scrollView);
        random = new Random();

        throwButton.setOnClickListener(v -> playGame());
        continueButton.setOnClickListener(v -> resetGame());
    }

    private void playGame() {
        String input = numberOfDiceInput.getText().toString();

        // Walidacja wprowadzonych danych
        if (input.isEmpty()) {
            Toast.makeText(this, "Proszę wpisać liczbę kostek!", Toast.LENGTH_SHORT).show();
            return;
        }

        int numberOfDice;
        try {
            numberOfDice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nieprawidłowa liczba!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Sprawdzenie zakresu 3-10
        if (numberOfDice < 3 || numberOfDice > 10) {
            Toast.makeText(this, "Liczba kostek musi być od 3 do 10!", Toast.LENGTH_SHORT).show();
            return;
        }

        consoleOutput.setText("");
        appendToConsole("Ile kostek chcesz rzucić? (3 - 10)\n");
        appendToConsole(numberOfDice + "\n\n");

        // Rzucanie kośćmi
        int[] results = new int[numberOfDice];
        for (int i = 0; i < numberOfDice; i++) {
            results[i] = random.nextInt(6) + 1;
            appendToConsole("Kostka " + (i + 1) + ": " + results[i] + "\n");
        }

        // Obliczanie punktów
        int totalPoints = calculatePoints(results);
        appendToConsole("\nLiczba uzyskanych punktów: " + totalPoints + "\n");
        appendToConsole("\nJeszcze raz? (t/n)\n");

        scrollView.post(() -> scrollView.fullScroll(ScrollView.FOCUS_DOWN));
    }

    private int calculatePoints(int[] results) {
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int value : results) {
            frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        }

        int points = 0;
        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            int value = entry.getKey();
            int count = entry.getValue();

            if (count >= 2) {
                points += value * count;
            }
        }

        return points;
    }

    private void appendToConsole(String text) {
        consoleOutput.append(text);
    }

    private void resetGame() {
        numberOfDiceInput.setText("");
        consoleOutput.setText("Program wykonywany w konsoli\n\n");
    }
}
