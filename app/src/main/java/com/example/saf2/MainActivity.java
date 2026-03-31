package com.example.saf2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText e1,e2,e3,e4,e5,e6;
    Button b1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            e1=(EditText) findViewById(R.id.editTextText);
            e2=(EditText) findViewById(R.id.editTextText2);
            e3=(EditText) findViewById(R.id.editTextText3);
            e4=(EditText) findViewById(R.id.editTextText4);
            e5=(EditText) findViewById(R.id.editTextText9);
            e6=(EditText)findViewById(R.id.editTextText10);
            b1=(Button) findViewById(R.id.button);
            b1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i=new Intent(MainActivity.this,MainActivity2.class);
                    Bundle b = new Bundle();
                    b.putString("Name",e1.getText().toString());
                    b.putString("Roll No",e5.getText().toString());
                    b.putString("Department ",e6.getText().toString());
                    b.putString("Blood Group",e2.getText().toString());
                    b.putString("Age",e3.getText().toString());
                    b.putString("City",e4.getText().toString());
                    i.putExtras(b);
                    startActivity(i);
                }
            });
            return insets;
        });
    }
}
