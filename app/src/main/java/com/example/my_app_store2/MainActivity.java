package com.example.my_app_store2;

import static com.example.my_app_store2.FBRef.refAuth;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.my_app_store2.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseUser;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    EditText eText, passText;
    Button signInBtn, signUpBtn;
    int a =5;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        eText = findViewById(R.id.eTxt);
        passText = findViewById(R.id.passTxt);
        signInBtn = findViewById(R.id.signInBtn);
        signUpBtn= findViewById(R.id.signUpBtn);

        signUpBtn.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view) {
                createUser();
            }
        });
        signInBtn.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view) {
                signInUser();
            }
        });
    }
    public void createUser() {
        String email = eText.getText().toString();
        String pass = passText.getText().toString();

        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
        } else {
            ProgressDialog pd = new ProgressDialog(this);
            pd.setTitle("Connecting");
            pd.setMessage("Creating user...");
            pd.show();

            refAuth.createUserWithEmailAndPassword(email, pass)
                    .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            pd.dismiss();
                            if (task.isSuccessful()) {
                                Toast.makeText(MainActivity.this, "User created successfully", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(MainActivity.this, HomePage_Activity2.class);
                                startActivity(intent);
                                finish();
                            } else {
                                Exception exp = task.getException();
                                if (exp instanceof FirebaseAuthInvalidUserException) {
                                    Toast.makeText(MainActivity.this, "Invalid email Cid.", Toast.LENGTH_LONG).show();
                                } else if (exp instanceof FirebaseAuthWeakPasswordException) {
                                    Toast.makeText(MainActivity.this, "Password too weak.", Toast.LENGTH_LONG).show();
                                } else if (exp instanceof FirebaseAuthUserCollisionException) {
                                    Toast.makeText(MainActivity.this, "User already exists.", Toast.LENGTH_LONG).show();
                                } else if (exp instanceof FirebaseAuthInvalidCredentialsException) {
                                    Toast.makeText(MainActivity.this, "General authentication failure.", Toast.LENGTH_LONG).show();
                                } else if (exp instanceof FirebaseNetworkException) {
                                    Toast.makeText(MainActivity.this, "Network error. Please check your connection and try again.", Toast.LENGTH_LONG).show();
                                } else {
                                    Toast.makeText(MainActivity.this, "An error occurred. Please try again later.", Toast.LENGTH_LONG).show();
                                }
                            }
                        }
                    });
        }
    }

    private void signInUser() {
        String email = eText.getText().toString().trim();
        String password = passText.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        refAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(MainActivity.this, "Success", Toast.LENGTH_SHORT).show();
                             Intent intent = new Intent(MainActivity.this, HomePage_Activity2.class);
                             startActivity(intent);
                             finish();
                        } else {
                            Toast.makeText(MainActivity.this, "Authentication failed: " + Objects.requireNonNull(task.getException()).getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }
}