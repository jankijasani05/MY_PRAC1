package com.example.my_prac1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText namebox, wordone, wordtwo;
    TextView txt1;
    Button submitnames, submitbutton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        namebox = findViewById(R.id.namebox);
        wordone = findViewById(R.id.wordone);
        wordtwo = findViewById(R.id.wordtwo);
        txt1 = findViewById(R.id.txt1);
        submitnames = findViewById(R.id.submitnames);
        submitbutton = findViewById(R.id.submitbutton);

        submitnames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = namebox.getText().toString();
                txt1.setText(text);
            }
        });

        submitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text1 = wordone.getText().toString();
                String text2 = wordtwo.getText().toString();
                if (text1.equals(text2)) {
                    txt1.setText("Same");
                } else {
                    txt1.setText("Different");
                }
            }
        });
    }
}