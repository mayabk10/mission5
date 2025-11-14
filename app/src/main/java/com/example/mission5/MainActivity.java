package com.example.mission5;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
private TextView questions;
private Button button;
private EditText answer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        questions = findViewById(R.id.questions);
        button = findViewById(R.id.button);
        answer = findViewById(R.id.editTextNumber);
        Random random = new Random();
        int number1 = random.nextInt(100);
        int number2 = random.nextInt(100);
        questions.setText(String.valueOf(number1) + " + " + String.valueOf(number2));
        int Answer = number1 + number2;

        button.setOnClickListener(new View.OnClickListener() {
            int countCorrect= 0;
            int countWrong=0;
            int i = countCorrect + countWrong;
            @Override
            public void onClick(View v) {

                if(i==5){
                    if(countCorrect>=3){
                        Toast.makeText(MainActivity.this,"you aced the test! you got" + countCorrect + " questions right",Toast.LENGTH_SHORT).show();

                    }
                    else{
                        Toast.makeText(MainActivity.this,"you failed the test! you got " + countCorrect + " questions right",Toast.LENGTH_SHORT).show();

                    }
                }
                int answers = Integer.parseInt(answer.getText().toString());
                int Answer = number1 + number2;
                    Random random = new Random();
                    int number1 = random.nextInt(100);
                    int number2 = random.nextInt(100);
                if (answers == Answer) {

                    Toast.makeText(MainActivity.this,"correct",Toast.LENGTH_SHORT).show();
                    countCorrect++;
                }
                else{
                    Toast.makeText(MainActivity.this,"wrong",Toast.LENGTH_SHORT).show();
                    countWrong++;
                }
                    questions.setText(String.valueOf(number1) + " + " + String.valueOf(number2));





            }
        });
    }
}