package com.example.myapplication44444444444444444444;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication44444444444444444444.databinding.ActivityMainBinding;

import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Инициализация ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initServiceButtons();
        initDialogButtons();
    }

    // --- ЛОГИКА СЕРВИСА ---
    private void initServiceButtons() {
        binding.btnStartService.setOnClickListener(v -> {
            Intent intent = new Intent(this, MusicService.class);
            startService(intent);
            Toast.makeText(this, "Сервис запущен", Toast.LENGTH_SHORT).show();
        });

        binding.btnStopService.setOnClickListener(v -> {
            Intent intent = new Intent(this, MusicService.class);
            stopService(intent);
            Toast.makeText(this, "Сервис остановлен", Toast.LENGTH_SHORT).show();
        });
    }

    // --- ЛОГИКА ДИАЛОГОВ ---
    private void initDialogButtons() {
        // 1. AlertDialog
        binding.btnAlertDialog.setOnClickListener(v -> showStandardDialog());

        // 2. DatePickerDialog
        binding.btnDatePicker.setOnClickListener(v -> showDatePicker());

        // 3. TimePickerDialog
        binding.btnTimePicker.setOnClickListener(v -> showTimePicker());

        // 4. Custom Dialog
        binding.btnCustomDialog.setOnClickListener(v -> showCustomDialog());
    }

    private void showStandardDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Подтверждение")
                .setMessage("Вы уверены, что хотите продолжить?")
                .setPositiveButton("Да", (dialog, which) -> 
                        Toast.makeText(this, "Нажато Да", Toast.LENGTH_SHORT).show())
                .setNegativeButton("Нет", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String date = String.format(Locale.getDefault(), "%02d.%02d.%d", dayOfMonth, month + 1, year);
            binding.tvDateValue.setText("Дата: " + date);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showTimePicker() {
        Calendar cal = Calendar.getInstance();
        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            String time = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
            binding.tvTimeValue.setText("Время: " + time);
        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show();
    }

    private void showCustomDialog() {
        // Используем LayoutInflater для кастомной разметки
        View dialogView = LayoutInflater.from(this).inflate(R.layout.custom_dialog, null);
        EditText etInput = dialogView.findViewById(R.id.etCustomInput);

        new AlertDialog.Builder(this)
                .setTitle("Введите текст")
                .setView(dialogView)
                .setPositiveButton("ОК", (dialog, which) -> {
                    String input = etInput.getText().toString();
                    binding.tvCustomValue.setText("Из диалога: " + input);
                })
                .setNegativeButton("Отмена", null)
                .show();
    }
}
