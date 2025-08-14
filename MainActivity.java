package com.example.timetracker;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private DatePicker datePicker;
    private Button saveButton;
    private TextView ageTextView;
    private TextView lifeTimeTextView;
    private TextView todayProgressTextView;
    private View sandView;

    private Calendar birthDate;
    private Handler handler;
    private Runnable updateRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化UI元素
        datePicker = findViewById(R.id.datePicker);
        saveButton = findViewById(R.id.saveButton);
        ageTextView = findViewById(R.id.ageTextView);
        lifeTimeTextView = findViewById(R.id.lifeTimeTextView);
        todayProgressTextView = findViewById(R.id.todayProgressTextView);
        sandView = findViewById(R.id.sandView);

        // 设置最大日期为今天
        Calendar maxDate = Calendar.getInstance();
        datePicker.setMaxDate(maxDate.getTimeInMillis());

        // 默认选择今天前20年的日期
        Calendar defaultDate = Calendar.getInstance();
        defaultDate.add(Calendar.YEAR, -20);
        datePicker.init(
                defaultDate.get(Calendar.YEAR),
                defaultDate.get(Calendar.MONTH),
                defaultDate.get(Calendar.DAY_OF_MONTH),
                null
        );

        // 保存按钮点击事件
        saveButton.setOnClickListener(v -> {
            // 获取选择的日期
            int year = datePicker.getYear();
            int month = datePicker.getMonth();
            int day = datePicker.getDayOfMonth();

            // 设置出生日期
            birthDate = Calendar.getInstance();
            birthDate.set(year, month, day, 0, 0, 0);

            // 开始更新时间显示
            startUpdating();
        });

        // 初始化Handler
        handler = new Handler();
        updateRunnable = new Runnable() {
            @Override
            public void run() {
                if (birthDate != null) {
                    updateAgeDisplay();
                    updateLifeTimeDisplay();
                }
                updateTodayProgress();
                handler.postDelayed(this, 1000); // 每秒更新一次
            }
        };
    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.post(updateRunnable);
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(updateRunnable);
    }

    private void startUpdating() {
        // 立即更新一次
        updateAgeDisplay();
        updateLifeTimeDisplay();
        updateTodayProgress();
    }

    private void updateAgeDisplay() {
        Calendar today = Calendar.getInstance();
        int years = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR);
        int months = today.get(Calendar.MONTH) - birthDate.get(Calendar.MONTH);
        int days = today.get(Calendar.DAY_OF_MONTH) - birthDate.get(Calendar.DAY_OF_MONTH);

        if (days < 0) {
            months--;
            // 获取上个月的天数
            today.add(Calendar.MONTH, -1);
            days += today.getActualMaximum(Calendar.DAY_OF_MONTH);
            today.add(Calendar.MONTH, 1);
        }

        if (months < 0) {
            years--;
            months += 12;
        }

        ageTextView.setText(getString(R.string.age_display, years, months, days));
    }

    private void updateLifeTimeDisplay() {
        long birthTime = birthDate.getTimeInMillis();
        long now = System.currentTimeMillis();
        long diff = now - birthTime;

        long days = TimeUnit.MILLISECONDS.toDays(diff);
        diff -= TimeUnit.DAYS.toMillis(days);
        long hours = TimeUnit.MILLISECONDS.toHours(diff);
        diff -= TimeUnit.HOURS.toMillis(hours);
        long minutes = TimeUnit.MILLISECONDS.toMinutes(diff);
        diff -= TimeUnit.MINUTES.toMillis(minutes);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(diff);

        lifeTimeTextView.setText(getString(R.string.life_time_display, days, hours, minutes, seconds));
    }

    private void updateTodayProgress() {
        Calendar now = Calendar.getInstance();
        int hour = now.get(Calendar.HOUR_OF_DAY);
        int minute = now.get(Calendar.MINUTE);
        int second = now.get(Calendar.SECOND);

        // 计算今天已过的百分比
        float totalSecondsInDay = 24 * 60 * 60;
        float elapsedSeconds = hour * 60 * 60 + minute * 60 + second;
        float progress = (elapsedSeconds / totalSecondsInDay) * 100;

        // 更新文本显示
        todayProgressTextView.setText(getString(R.string.today_progress, progress));

        // 更新沙漏沙子高度
        int sandViewHeight = (int) (progress / 100 * sandView.getMeasuredHeight());
        sandView.getLayoutParams().height = sandViewHeight;
        sandView.requestLayout();
    }
}