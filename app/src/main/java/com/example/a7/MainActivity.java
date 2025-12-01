package com.example.a7;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
public class MainActivity extends AppCompatActivity {
    AutoCompleteTextView autoProduct;
    EditText editQuantity, editAddress;
    RadioGroup radioGroupPayment;
    Button btnSubmit;
    TextView textResult;
    String[] products = {"Laptop", "Smartphone", "Headphones", "Mouse", "Keyboard", "Tablet"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        autoProduct = findViewById(R.id.autoProduct);
        editQuantity = findViewById(R.id.editQuantity);
        editAddress = findViewById(R.id.editAddress);
        radioGroupPayment = findViewById(R.id.radioGroupPayment);
        btnSubmit = findViewById(R.id.btnSubmit);
        textResult = findViewById(R.id.textResult);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, products);
        autoProduct.setAdapter(adapter);
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                submitOrder();
            }
        });
    }
    private void submitOrder() {
        String product = autoProduct.getText().toString().trim();
        String quantity = editQuantity.getText().toString().trim();
        String address = editAddress.getText().toString().trim();
        int selectedId = radioGroupPayment.getCheckedRadioButtonId();
        if (product.isEmpty() || quantity.isEmpty() || address.isEmpty() || selectedId == -1) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedRadio = findViewById(selectedId);
        String paymentMode = selectedRadio.getText().toString();
        String summary = " Order Summary:\n" +
                "Product: " + product + "\n" +
                "Quantity: " + quantity + "\n" +
                "Address: " + address + "\n" +
                "Payment Mode: " + paymentMode;
        textResult.setText(summary);
    }
}