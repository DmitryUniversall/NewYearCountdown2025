package com.example.newyearcountdown;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.Random;


public class SnowFallView extends View {
    private static final int SNOWFLAKES_COUNT = 150;

    // "Кисть", которой мы рисуем снежинки
    private final Paint paint = new Paint();

    private final Random random = new Random();

    // Список снежинок
    private final ArrayList<Snowflake> snowflakes = new ArrayList<>();

    private class Snowflake {
        private float x;
        private float y;
        private float size;
        private float speed;

        public Snowflake() {
            reset();
        }

        public float getX() {
            return x;
        }

        public float getY() {
            return y;
        }

        public float getSize() {
            return size;
        }

        public void move() {
            y += speed;  // Двигаем снежинку вниз
            x += (float) (Math.sin(y / 50) * 2);  // Двигаем снежинку вправо-влево

            // Если снежинка опустилась вниз до края экрана - перетаскиваем её наверх
            if (this.y > getHeight()) this.reset();
        }

        public void reset() {
            // Перемещаем снежинку чуть-чуть за верхнюю границу экрана, чтобы она вылетела не сразу (для красоты)
            y = -random.nextFloat() * getHeight() / 8;
            x = random.nextFloat() * getWidth();

            // Случайные размер и скорость
            size = random.nextFloat() * 10 + 10;
            speed = random.nextFloat() * 5 + 2;
        }
    }

    public SnowFallView(Context context, AttributeSet attrs) {
        super(context, attrs);

        // Задаём стиль снежинки
        paint.setColor(Color.WHITE);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(60);

        // Добавляем сколько-то снежинок
        addSnowflakes();
    }

    private void addSnowflakes() {
        // Создаём снежинки не сразу, а с промежутком 100ms (Просто для красоты)
        Runnable addSnowFlake = new Runnable() {
            @Override
            public void run() {
                spawnSnowFlakes(1);
                invalidate();
                if (snowflakes.size() < SNOWFLAKES_COUNT) postDelayed(this, 100);
            }
        };

        postDelayed(addSnowFlake, 100);
    }

    private void moveSnowflakes() {
        for (Snowflake snowflake : snowflakes) snowflake.move();
    }

    private void drawSnowflakes(Canvas canvas) {
        // Пробегаемся по всем снежинкам и рисуем их на экране

        for (Snowflake snowflake : snowflakes) {
            canvas.drawCircle(snowflake.getX(), snowflake.getY(), snowflake.getSize(), paint);
        }
    }

    public void spawnSnowFlakes(int count) {
        // Добавляем count снежинок в список

        for (int i = 0; i < count; i++) snowflakes.add(new Snowflake());
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        // Рисуем и двигаем снежинки
        drawSnowflakes(canvas);
        moveSnowflakes();

        // Обновляем экран
        invalidate();
    }
}
