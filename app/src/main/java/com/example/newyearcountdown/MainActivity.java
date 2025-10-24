package com.example.newyearcountdown;

import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.Month;


public class MainActivity extends AppCompatActivity {
    // Сохранённые объекты интерфейса
    private TextView myTextView;
    private Button letItSnowBtn;
    private SnowFallView snowFallView;

    // Выполняет задачи в фоне (Рабочий)
    private final Handler handler = new Handler();

    // Обновляет часы на экране (Задача, которую выполняет рабочий)
    private final Updater updater = new Updater();

    private class Updater implements Runnable {
        private String getFormattedDatetime() {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime nextYear = LocalDateTime.of(now.getYear() + 1, Month.JANUARY, 1, 0, 0, 0);

            Duration duration = Duration.between(now, nextYear);

            long days = duration.toDays();
            long hours = duration.minusDays(days).toHours();
            long minutes = duration.minusDays(days).minusHours(hours).toMinutes();
            long seconds = duration.minusDays(days).minusHours(hours).minusMinutes(minutes).getSeconds();

            return String.format(
                    getString(R.string.countdown_format),
                    nextYear.getYear(),
                    days, hours, minutes, seconds
            );
        }

        private void update() {
            myTextView.setText(this.getFormattedDatetime());
        }

        @Override
        public void run() {
            this.update();

            // Вызываем сами себя через секунду (по сути рекурсия)
            handler.postDelayed(this, 1000);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Выводим на экран res/layout/activity_main.xml
        setContentView(R.layout.activity_main);

        // Находим на экране нужные объекты
        myTextView = findViewById(R.id.myTextView);
        letItSnowBtn = findViewById(R.id.letItSnowBtn);
        snowFallView = findViewById(R.id.snowFallView);

        // Привязываем действие к кнопке
        setupLetItSnowButton();

        // Запускаем обновление часов
        handler.post(updater);
    }

    void setupLetItSnowButton() {
        // Создаём 10 снежинок при нажатии на кнопку
        letItSnowBtn.setOnClickListener(view -> snowFallView.spawnSnowFlakes(10));
    }
}
