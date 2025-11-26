package com.example.my_app_store2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;

public class ProfileActivity extends AppCompatActivity {

    private ImageView profileImageView;
    private ListView profileDetailsListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        profileImageView = findViewById(R.id.profile_image);
        profileDetailsListView = findViewById(R.id.profile_details_list);

        fetchAndDisplayUserProfile();
    }

    private void fetchAndDisplayUserProfile() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            String uid = currentUser.getUid();

            FirebaseFirestore db = FirebaseFirestore.getInstance();
            db.collection("customers").document(uid).get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            Customer customer = documentSnapshot.toObject(Customer.class);
                            if (customer != null) {

                                ArrayList<String> details = new ArrayList<>();
                                details.add("שם: " + customer.getFullName());
                                details.add("אימייל: " + customer.getPhoneNumber());
                                details.add("שם משתשמש: " + customer.getCid()) ;

                                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                        this,
                                        android.R.layout.simple_list_item_1,
                                        details
                                );
                                profileDetailsListView.setAdapter(adapter);

                                profileImageView.setImageResource(R.drawable.profile);
                            }
                        } else {
                            Toast.makeText(this, "פרופיל המשתמש לא נמצא", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "שגיאה באחזור נתונים: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        } else {
            Toast.makeText(this, "משתמש אינו מחובר", Toast.LENGTH_SHORT).show();
        }
    }
}