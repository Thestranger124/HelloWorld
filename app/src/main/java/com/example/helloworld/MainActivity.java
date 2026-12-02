
package com.example.helloworld;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TextView;
import android.widget.LinearLayout;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.WHITE);

        TextView text = new TextView(this);
        text.setText("Hello World!");
        text.setTextSize(32);
        text.setTextColor(Color.BLACK);
        text.setGravity(Gravity.CENTER);

        layout.addView(text);

        setContentView(layout);
    }
}
