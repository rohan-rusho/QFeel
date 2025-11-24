package com.bopbd.bopbd;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputMood;
    private AppCompatButton btnGetQuote, btnCopyQuote, btnShareQuote, btnResetQuote;
    private CardView resultCardQFeel;
    private TextView textQuoteResult;
    private String currentQuote = "";

    private final Random random = new Random();
    private final Map<String, List<String>> quotesByMood = new HashMap<>();
    private final List<String> defaultQuotes = Arrays.asList(
            "Every moment is a fresh beginning.",
            "Light tomorrow with today.",
            "You are capable of amazing things."
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputMood = findViewById(R.id.inputMood);
        btnGetQuote = findViewById(R.id.btnGetQuote);
        btnCopyQuote = findViewById(R.id.btnCopyQuote);
        btnShareQuote = findViewById(R.id.btnShareQuote);
        btnResetQuote = findViewById(R.id.btnResetQuote);
        resultCardQFeel = findViewById(R.id.resultCardQFeel);
        textQuoteResult = findViewById(R.id.textQuoteResult);

        initQuotes();

        btnGetQuote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generateQuote();
            }
        });

        btnCopyQuote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                copyQuote();
            }
        });

        btnShareQuote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                shareQuote();
            }
        });

        btnResetQuote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetAll();
            }
        });
    }

    private void initQuotes() {
        quotesByMood.put("happy", Arrays.asList(
                "Happiness is not by chance, but by choice.",
                "The purpose of our lives is to be happy.",
                "Enjoy every moment, these are the good old days you’ll miss."
        ));
        quotesByMood.put("sad", Arrays.asList(
                "Tough times never last, but tough people do.",
                "Stars can’t shine without darkness.",
                "Out of difficulties grow miracles."
        ));
        quotesByMood.put("tired", Arrays.asList(
                "Rest if you must, but don’t you quit.",
                "Sometimes the most productive thing you can do is rest and let your mind reset.",
                "Taking time to do nothing often brings everything into perspective."
        ));
        quotesByMood.put("motivated", Arrays.asList(
                "Start where you are. Use what you have. Do what you can.",
                "The secret of getting ahead is getting started.",
                "Dream big and dare to fail."
        ));
        quotesByMood.put("angry", Arrays.asList(
                "Holding onto anger is like drinking poison and expecting the other person to die.",
                "For every minute you are angry you lose sixty seconds of happiness.",
                "Anger doesn’t solve anything. It builds nothing, but it can destroy everything."
        ));
        quotesByMood.put("calm", Arrays.asList(
                "Keep calm and carry on.",
                "Peace comes from within. Do not seek it without.",
                "The greatest weapon against stress is our ability to choose one thought over another."
        ));
        quotesByMood.put("confused", Arrays.asList(
                "Sometimes you have to let go of the picture of what you thought life would be like and learn to find joy in the story you are actually living.",
                "Not until we are lost do we begin to understand ourselves.",
                "Confusion is the first step toward clarity."
        ));
    }

    private void generateQuote() {
        String moodInput = inputMood.getText().toString().trim().toLowerCase(Locale.ROOT);
        if (TextUtils.isEmpty(moodInput)) {
            Toast.makeText(this, "Please enter your mood!", Toast.LENGTH_SHORT).show();
            return;
        }

        String key = moodInput;
        // map synonyms to a mood category
        if (key.contains("cheer") || key.contains("joy") || key.contains("delight")) {
            key = "happy";
        } else if (key.contains("depress") || key.contains("unhappy") || key.contains("blue")) {
            key = "sad";
        } else if (key.contains("sleep") || key.contains("exhaust") || key.contains("weary")) {
            key = "tired";
        } else if (key.contains("rage") || key.contains("mad")) {
            key = "angry";
        } else if (key.contains("peace") || key.contains("relax")) {
            key = "calm";
        } else if (key.contains("drive") || key.contains("inspire") || key.contains("goal") || key.contains("pumped")) {
            key = "motivated";
        } else if (key.contains("lost") || key.contains("uncertain")) {
            key = "confused";
        }

        List<String> pool = quotesByMood.get(key);
        if (pool == null || pool.isEmpty()) {
            pool = defaultQuotes;
        }

        currentQuote = pool.get(random.nextInt(pool.size()));
        textQuoteResult.setText('"' + currentQuote + '"');
        resultCardQFeel.setVisibility(View.VISIBLE);
    }

    private void copyQuote() {
        if (TextUtils.isEmpty(currentQuote)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("QFeel Result", currentQuote);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareQuote() {
        if (TextUtils.isEmpty(currentQuote)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, '"' + currentQuote + "\"\n(via QFeel)");
        startActivity(Intent.createChooser(shareIntent, "Share QFeel Quote"));
    }

    private void resetAll() {
        inputMood.setText("");
        currentQuote = "";
        textQuoteResult.setText("Your quote will appear here");
        resultCardQFeel.setVisibility(View.GONE);
    }
}