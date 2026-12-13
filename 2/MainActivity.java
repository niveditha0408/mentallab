package com.example.calculator;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0, bdot, bcl, bplus, bminus, bmulti, bdiv, beql;
    EditText ET_Result;
    float v1, v2;
    boolean add = false, sub = false, multi = false, div = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.btn_one);
        b2 = findViewById(R.id.btn_two);
        b3 = findViewById(R.id.btn_three);
        b4 = findViewById(R.id.btn_four);
        b5 = findViewById(R.id.btn_five);
        b6 = findViewById(R.id.btn_six);
        b7 = findViewById(R.id.btn_seven);
        b8 = findViewById(R.id.btn_eight);
        b9 = findViewById(R.id.btn_nine);
        b0 = findViewById(R.id.btn_zero);
        bdot = findViewById(R.id.btn_dot);
        bcl = findViewById(R.id.btn_clear);
        bplus = findViewById(R.id.btn_plus);
        bminus = findViewById(R.id.btn_minus);
        bmulti = findViewById(R.id.btn_multi);
        bdiv = findViewById(R.id.btn_divide);
        beql = findViewById(R.id.btn_eql);
        ET_Result = findViewById(R.id.ET_Result);

        View.OnClickListener digitListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Button clicked = (Button) view;
                ET_Result.append(clicked.getText().toString());
            }
        };

        b0.setOnClickListener(digitListener);
        b1.setOnClickListener(digitListener);
        b2.setOnClickListener(digitListener);
        b3.setOnClickListener(digitListener);
        b4.setOnClickListener(digitListener);
        b5.setOnClickListener(digitListener);
        b6.setOnClickListener(digitListener);
        b7.setOnClickListener(digitListener);
        b8.setOnClickListener(digitListener);
        b9.setOnClickListener(digitListener);

        bdot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String current = ET_Result.getText().toString();
                if (!current.contains(".")) {
                    ET_Result.setText(current.isEmpty() ? "0." : current + ".");
                }
            }
        });

        bcl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ET_Result.setText("");
                v1 = 0;
                v2 = 0;
                resetOperations();
            }
        });

        bplus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (prepareOperation('+')) {
                    ET_Result.setText("");
                }
            }
        });

        bminus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (prepareOperation('-')) {
                    ET_Result.setText("");
                }
            }
        });

        bmulti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (prepareOperation('*')) {
                    ET_Result.setText("");
                }
            }
        });

        bdiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (prepareOperation('/')) {
                    ET_Result.setText("");
                }
            }
        });

        beql.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input = ET_Result.getText().toString().trim();
                if (TextUtils.isEmpty(input) || input.equals(".")) {
                    return;
                }

                v2 = Float.parseFloat(input);

                if (add) {
                    ET_Result.setText(String.valueOf(v1 + v2));
                } else if (sub) {
                    ET_Result.setText(String.valueOf(v1 - v2));
                } else if (multi) {
                    ET_Result.setText(String.valueOf(v1 * v2));
                } else if (div) {
                    if (v2 == 0f) {
                        Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        ET_Result.setText("");
                    } else {
                        ET_Result.setText(String.valueOf(v1 / v2));
                    }
                }

                resetOperations();
            }
        });
    }

    private boolean prepareOperation(char op) {
        String input = ET_Result.getText().toString().trim();
        if (TextUtils.isEmpty(input) || input.equals(".")) {
            return false;
        }
        v1 = Float.parseFloat(input);
        resetOperations();
        if (op == '+') add = true;
        else if (op == '-') sub = true;
        else if (op == '*') multi = true;
        else if (op == '/') div = true;
        return true;
    }

    private void resetOperations() {
        add = false;
        sub = false;
        multi = false;
        div = false;
    }
}