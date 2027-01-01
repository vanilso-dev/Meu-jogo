package com.puzzleofballs.game;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView texto = new TextView(this);
        texto.setText("PUZZLE OF BALLS");
        texto.setTextSize(28);
        texto.setGravity(Gravity.CENTER);

        setContentView(texto);
    }
}
