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
        Random random2 = new Random();
        int num = random2.nextInt(2);
        int number1 = random.nextInt(100);
        int number2 = random.nextInt(100);
        int Answer1;
        if(num==0){
            questions.setText(String.valueOf(number1) + " + " + String.valueOf(number2));
            Answer1 = number1+ number2;
        }
        else{
            questions.setText(String.valueOf(number1) + " - " + String.valueOf(number2));
            Answer1 = number1 - number2;
        }


        int finalAnswer = Answer1;
        button.setOnClickListener(new View.OnClickListener() {
            int correctAnswers = 0;
            int wrongAnswers = 0;
            int i=0;

            int Answer = Answer1;
            @Override
            public void onClick(View v) {


                if(Integer.parseInt(answer.getText().toString()) == Answer){
                    Toast.makeText(MainActivity.this,"correct", Toast.LENGTH_SHORT).show();
                    correctAnswers++;
                    i++;
                }
                else{
                    Toast.makeText(MainActivity.this,"wrong",Toast.LENGTH_SHORT).show();
                    wrongAnswers++;
                    i++;
                }
                System.out.println(answer.getText().toString());
                System.out.println(Answer);
                if(i==5){
                    if(correctAnswers>=3){
                        Toast.makeText(MainActivity.this,"you aced the test! you got" + correctAnswers + " questions right",Toast.LENGTH_SHORT).show();
                        i=0;
                    }
                    else{
                        Toast.makeText(MainActivity.this,"you failed the test! you got " + wrongAnswers + " questions right",Toast.LENGTH_SHORT).show();
                        i=0;
                    }
                }
                answer.setText("");
                Random random = new Random();
                int number1 = random.nextInt(100);
                int number2 = random.nextInt(100);
                Random random2 = new Random();
                int num = random2.nextInt(2);
                if(num==0){
                    questions.setText(String.valueOf(number1) + " + " + String.valueOf(number2));
                    Answer = number1+number2;
                }
                else{
                    questions.setText(String.valueOf(number1) + " - " + String.valueOf(number2));
                    Answer = number1- number2;
                }




            }



        });
    }
}