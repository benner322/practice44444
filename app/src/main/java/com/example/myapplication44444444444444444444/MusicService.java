package com.example.myapplication44444444444444444444;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;

public class MusicService extends Service {

    private static final String TAG = "MusicService";
    private MediaPlayer mediaPlayer;

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "onCreate: Сервис создан");
        
        // Инициализация MediaPlayer. 
        // Файл должен лежать в res/raw/music_file.mp3
        mediaPlayer = MediaPlayer.create(this, R.raw.music_file);
        
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(true); // Зацикливание
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand: Сервис запущен");
        
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
        
        // START_STICKY позволяет системе перезапустить сервис, если он будет убит
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Сервис остановлен");
        
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        // Мы не используем привязку (Bound Service), поэтому возвращаем null
        return null;
    }
}
