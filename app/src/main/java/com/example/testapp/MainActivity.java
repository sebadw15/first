package com.example.testapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText etName,etLastName;
    private Button btn1;
    private ImageView img1;
    private SeekBar sk;


    private RadioButton b1;
    private RadioButton b2;
    private TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
       etName=findViewById(R.id.editTextText);
       etLastName=findViewById(R.id.editTextText2);
       tvWelcome=findViewById(R.id.textView);
       btn1=findViewById(R.id.button);
       btn1.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
            String newLabel="welcome";
            String lastName=etLastName.getText().toString();
            String name=etName.getText().toString();
            if(!(name.isEmpty())&&!(lastName.isEmpty())) {
                newLabel += name;
                newLabel += "" + lastName;
                tvWelcome.setText(newLabel);
            }
            else{
                Toast.makeText(MainActivity.this, "please fill in all feild", Toast.LENGTH_SHORT).show();

            }
       }
       });

       b1=findViewById(R.id.radioButton3);
       b1.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               img1.setImageResource(R.drawable.smiley2);
           }
       });
       b2=findViewById(R.id.radioButton4);
       img1=findViewById(R.id.imageView);

       b2.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               img1.setImageResource(R.drawable.sad);

           }
       });

        sk=findViewById(R.id.seekBar);
        sk.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvWelcome.setTextSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });



     }
}