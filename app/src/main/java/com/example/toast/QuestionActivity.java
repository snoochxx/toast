package com.example.toast;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuestionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question);

        TextView docText = findViewById(R.id.docText);
        Typeface dokiFont = ResourcesCompat.getFont(this, R.font.doki);
        docText.setTypeface(dokiFont);
        docText.setText(buildDocumentation(), TextView.BufferType.SPANNABLE);

        TextView backToMain = findViewById(R.id.backToMain);
        backToMain.setOnClickListener(v -> {
            Intent intent = new Intent(QuestionActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private SpannableStringBuilder buildDocumentation() {
        SpannableStringBuilder sb = new SpannableStringBuilder();

        String title = "Документация приложения\n\n";
        sb.append(title);
        sb.setSpan(new RelativeSizeSpan(1.8f), 0, title.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        sb.setSpan(new StyleSpan(Typeface.BOLD), 0, title.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        String section1 = "Что делает приложение:\n";
        sb.append(section1);
        sb.setSpan(new RelativeSizeSpan(1.4f), sb.length() - section1.length(), sb.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        sb.setSpan(new StyleSpan(Typeface.BOLD), sb.length() - section1.length(), sb.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        String content1 =
                "- Кнопка \"Привет, мир!\" на главном экране показывает Toast вверху экрана.\n" +
                        "- Переключатель темы (иконка солнца/луны) переключает светлый/тёмный режим через AppCompatDelegate.setDefaultNightMode(...), показывает уведомление и перезапускает Activity.\n" +
                        "- Кнопка с вопросом (?) открывает этот экран с документацией.\n\n";
        sb.append(content1);

        String section2 = "Где находятся важные файлы:\n";
        sb.append(section2);
        sb.setSpan(new RelativeSizeSpan(1.4f), sb.length() - section2.length(), sb.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        sb.setSpan(new StyleSpan(Typeface.BOLD), sb.length() - section2.length(), sb.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        String content2 =
                "- MainActivity.java — логика главного экрана и метод showTopToast(...).\n" +
                        "- QuestionActivity.java — текущая активность (документация).\n" +
                        "- res/layout/activity_main.xml — разметка главного экрана.\n" +
                        "- res/layout/activity_question.xml — разметка страницы документации.\n" +
                        "- res/font/doki.otf — кастомный шрифт.\n" +
                        "- res/drawable/ic_* — иконки (ic_moon, ic_sun, ic_black, ic_white и т.д.).\n\n";
        sb.append(content2);

        String section3 = "Возврат на главную:\n";
        sb.append(section3);
        sb.setSpan(new RelativeSizeSpan(1.4f), sb.length() - section3.length(), sb.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        sb.setSpan(new StyleSpan(Typeface.BOLD), sb.length() - section3.length(), sb.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        String content3 = "- Нажмите \"На главную\" внизу — это вернёт вас к MainActivity.\n\n";
        sb.append(content3);

        return sb;
    }
}
