package com.hisabat.calculator;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {

    TextView display;
    String current = "0";
    String operator = "";
    double first = 0;
    boolean fresh = true;

    int gold = Color.rgb(218, 174, 75);
    int black = Color.rgb(12, 12, 12);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(black);
        getWindow().setNavigationBarColor(black);
        buildUI();
    }

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(24);
        return d;
    }

    void buildUI() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(18, 24, 18, 18);
        root.setBackgroundColor(black);

        TextView title = new TextView(this);
        title.setText("حسابات");
        title.setTextColor(gold);
        title.setTextSize(30);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, 90));

        display = new TextView(this);
        display.setText("0");
        display.setTextColor(Color.WHITE);
        display.setTextSize(42);
        display.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        display.setPadding(15, 15, 15, 15);
        root.addView(display, new LinearLayout.LayoutParams(-1, 130));

        String[][] keys = {
            {"AC", "⌫", "%", "÷"},
            {"7", "8", "9", "×"},
            {"4", "5", "6", "−"},
            {"1", "2", "3", "+"},
            {"±", "0", ".", "="}
        };

        for (String[] row : keys) {
            LinearLayout line = new LinearLayout(this);
            line.setOrientation(0);
            for (String key : row) {
                Button btn = new Button(this);
                btn.setText(key);
                btn.setTextSize(23);
                btn.setTextColor(
                    key.matches("[÷×−+=%]") || key.equals("=")
                    ? black : gold
                );
                btn.setAllCaps(false);
                btn.setBackground(shape(
                    key.matches("[÷×−+=%]") || key.equals("=")
                    ? gold : Color.rgb(35, 35, 35)
                ));

                LinearLayout.LayoutParams p =
                    new LinearLayout.LayoutParams(0, -1, 1);
                p.height = 0;
                p.weight = 1;
                p.setMargins(5, 5, 5, 5);
                line.addView(btn, p);

                btn.setOnClickListener(v -> press(key));
            }

            root.addView(line,
                new LinearLayout.LayoutParams(-1, 0, 1));
        }

        setContentView(root);
    }

    void press(String k) {
        if (k.matches("[0-9]")) {
            if (fresh || current.equals("0")) current = k;
            else current += k;
            fresh = false;
        } else if (k.equals(".")) {
            if (fresh) current = "0";
            if (!current.contains(".")) current += ".";
            fresh = false;
        } else if (k.equals("AC")) {
            current = "0";
            operator = "";
            first = 0;
            fresh = true;
        } else if (k.equals("⌫")) {
            if (current.length() > 1)
                current = current.substring(0, current.length()-1);
            else current = "0";
        } else if (k.equals("±")) {
            current = String.valueOf(-Double.parseDouble(current));
        } else if (k.equals("%")) {
            current = String.valueOf(Double.parseDouble(current)/100);
        } else if (k.equals("=")) {
            calculate();
        } else {
            first = Double.parseDouble(current);
            operator = k;
            fresh = true;
        }

        display.setText(current);
    }

    void calculate() {
        if (operator.isEmpty()) return;
        double second = Double.parseDouble(current);
        double result = 0;

        switch (operator) {
            case "+": result = first + second; break;
            case "−": result = first - second; break;
            case "×": result = first * second; break;
            case "÷":
                if (second == 0) {
                    current = "خطأ";
                    operator = "";
                    display.setText(current);
                    return;
                }
                result = first / second;
                break;
        }

        current = String.valueOf(result);
        operator = "";
        fresh = true;
    }
}
