package com.example.shophisab2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    EditText edBuy,edSell;
     Button button;
    TextView tvDisplay;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edBuy = findViewById(R.id.edBuy);
        edSell = findViewById(R.id.edSell);
        button = findViewById(R.id.button);
        tvDisplay = findViewById(R.id.tvDisplay);




        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                float buyPrice,sellPrice;



                String sBUy = edBuy.getText().toString();
                buyPrice = Float.parseFloat(sBUy);



                String sSell = edSell.getText().toString();
                sellPrice = Float.parseFloat(sSell);


                float profit = buyPrice*sellPrice/100;
                float sellProfit = buyPrice+profit;



                tvDisplay.setText("আপনি যদি"+ sellPrice + " % লাভ করতে চান"+"\n তাহলে " + sellProfit +"টাকায় বিক্রি করতে হবে");









            }
        });










    }
}