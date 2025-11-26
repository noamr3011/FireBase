package com.example.my_app_store2;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    private RecyclerView ordersRecyclerView;
    private OrdersAdapter ordersAdapter;
    private List<Order> ordersList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        ordersRecyclerView = findViewById(R.id.orders_recycler_view);
        ordersRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        ordersAdapter = new OrdersAdapter(ordersList);
        ordersRecyclerView.setAdapter(ordersAdapter);

        fetchUserOrders();
    }

    private void fetchUserOrders() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            String uid = currentUser.getUid();
            FirebaseFirestore db = FirebaseFirestore.getInstance();

            db.collection("customers").document(uid).get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            Customer customer = documentSnapshot.toObject(Customer.class);
                            if (customer != null && customer.getOrders() != null) {
                                ordersList.clear();
                                ordersList.addAll(customer.getOrders());

                                ordersAdapter.notifyDataSetChanged();
                            } else {
                                Toast.makeText(this, "אין הזמנות קיימות.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "שגיאה באחזור נתונים: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        }
    }
}