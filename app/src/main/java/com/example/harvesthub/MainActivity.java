package com.example.harvesthub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    Button btlog, btcann, btshopp;
    EditText etpass, etuse;
    FirebaseAuth fAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FirebaseApp.initializeApp(this);  // ✅ initialize Firebase

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        btcann = findViewById(R.id.btcann);
        btshopp = findViewById(R.id.btshopp);
        btlog = findViewById(R.id.btlog);
        etpass = findViewById(R.id.etpass);
        etuse = findViewById(R.id.etuse);
        fAuth = FirebaseAuth.getInstance();


        btlog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//
//                        String use = etuse.getText().toString();
//                        String pass = etpass.getText().toString();
//
//                        fAuth.signInWithEmailAndPassword(mail,pass).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
//                            @Override
//                            public void onComplete(@NonNull Task<AuthResult> task) {
//
//                                if(task.isSuccessful()) {
//
//                                    Toast.makeText(getApplicationContext(), "WEL-COME AUTHORISED USER", Toast.LENGTH_LONG).show();
//
                Intent i2 = new Intent(getApplicationContext(), Adminzone.class);
                startActivity(i2);

//
//                                }
//                                else {
//                                    Toast.makeText(getApplicationContext(), "UNAUTHORISED USER", Toast.LENGTH_LONG).show();
//                                }
//
//                            }
//
//                        });
//                        etuse.setText("");
//                        etpass.setText("");
            }
        });



        // Cancel button clears inputs
        btcann.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etuse.setText("");
                etpass.setText("");
            }
        });
        btshopp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i3 = new Intent(getApplicationContext(),Shopnow.class);
                startActivity(i3);

            }
        });
    }
}
