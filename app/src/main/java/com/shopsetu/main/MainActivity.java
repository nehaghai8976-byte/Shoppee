package com.shopsetu.main;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 60, 40, 40);

        TextView title = new TextView(this);
        title.setText("ShopSetu");
        title.setTextSize(30);
        layout.addView(title);

        addButton(layout, "Customer Login");
        addButton(layout, "Shop Owner Login");
        addButton(layout, "Multi-Shop Key");

        setContentView(layout);
    }

    private void addButton(LinearLayout layout, String text) {
        Button button = new Button(this);
        button.setText(text);
        layout.addView(button);
    }
}
