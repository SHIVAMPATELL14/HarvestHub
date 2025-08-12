package com.example.harvesthub;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

public class Add extends Activity {

TextView tvad;
EditText etname,etut,etst,etpr;
ImageView img;
Button btup,btimgadd;
String ivUrl ="";
Uri imgPath = null;
StorageReference dbStore=null;
DatabaseReference dbRef=null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvad = findViewById(R.id.tvad);
        etname = findViewById(R.id.etname);
        etpr = findViewById(R.id.etpr);
        etst = findViewById(R.id.etst);
        etut = findViewById(R.id.etut);

        img = findViewById(R.id.img);
        btimgadd = findViewById(R.id.btimgadd);
        btup = findViewById(R.id.btup);


        dbRef = FirebaseDatabase.getInstance().getReference("groacry");


        btup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etname.getText().toString();
                String unit = etut.getText().toString();
                int stock = Integer.parseInt(etst.getText().toString());
                int price = Integer.parseInt(etpr.getText().toString());

                dbRef = FirebaseDatabase.getInstance().getReference("grocery");
                dbStore = FirebaseStorage.getInstance().getReferenceFromUrl("gs://harvesthub-ac97b.firebasestorage.app/images");


                dbStore = dbStore.child(name);

                dbStore.putFile(imgPath).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {

                        dbStore.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                            @Override
                            public void onSuccess(Uri uri) {

                                String gid = dbRef.push().getKey();

                                Grocery ur = new Grocery(gid, name, unit , price, stock, uri.toString());

                                dbRef.child(gid).setValue(ur);
                                Toast.makeText(getApplicationContext(),"GROCERY ADDED.....",Toast.LENGTH_LONG).show();

                                etname.setText("");
                                etut.setText("");
                                etst.setText("");
                                etpr.setText("");

                                img.setImageURI(null);


                            }
                        });


                    }
                });



            }
        });

        btimgadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i2 = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivityForResult(i2, 151);

            }
        });
    }

    @Override
    public void onActivityResult ( int req, int res, Intent data)
    {
        super.onActivityResult(req, res, data);

        if (req == 151 && res == RESULT_OK) {
            Toast.makeText(getApplicationContext(), "innnnnn", Toast.LENGTH_SHORT).show();
            try {

                imgPath = data.getData();
                img.setImageURI(imgPath);

            } catch (Exception e) {
                Toast.makeText(getApplicationContext(), "PIC NOT SELECTED....", Toast.LENGTH_LONG).show();
            }
            Toast.makeText(getApplicationContext(), "PIC : " + ivUrl, Toast.LENGTH_LONG).show();
        }

    }
}