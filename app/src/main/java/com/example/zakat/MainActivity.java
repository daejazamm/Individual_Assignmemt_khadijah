// MainActivity.java

package com.example.zakat;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView text1, text2, text3, text4, text5;

    EditText editText1, editText2;

    RadioGroup goldType;

    RadioButton radio1, radio2;

    Button btnCalculate;

    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {

            Insets systemBars =
                    insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom);

            return insets;
        });

        // TEXTVIEW
        text1 = findViewById(R.id.text1);
        text2 = findViewById(R.id.text2);
        text3 = findViewById(R.id.text3);
        text4 = findViewById(R.id.text4);
        text5 = findViewById(R.id.text5);

        // EDITTEXT
        editText1 = findViewById(R.id.editText1);
        editText2 = findViewById(R.id.editText2);

        // NUMBER ONLY
        editText1.setInputType(
                android.text.InputType.TYPE_CLASS_NUMBER |
                        android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);

        editText2.setInputType(
                android.text.InputType.TYPE_CLASS_NUMBER |
                        android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);

        // RADIOGROUP
        goldType = findViewById(R.id.goldType);

        // RADIOBUTTON
        radio1 = findViewById(R.id.radio1);
        radio2 = findViewById(R.id.radio2);

        // BUTTON
        btnCalculate = findViewById(R.id.btnCalculate);

        // BUTTON CLICK
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                calculateGold();
            }
        });

        // TOOLBAR
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitleTextColor(android.graphics.Color.WHITE);
        getSupportActionBar().setTitle("GZAKAT");
    }

    // CALCULATE GOLD
    private void calculateGold() {

        String weightStr =
                editText1.getText().toString().trim();

        String valueStr =
                editText2.getText().toString().trim();

        // EMPTY VALIDATION
        if(weightStr.isEmpty()) {

            Toast.makeText(this,
                    "Please enter Gold Weight",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        if(valueStr.isEmpty()) {

            Toast.makeText(this,
                    "Please enter Current Gold Value",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        try {

            double weight =
                    Double.parseDouble(weightStr);

            double valuePerGram =
                    Double.parseDouble(valueStr);

            // NEGATIVE VALIDATION
            if(weight <= 0){

                Toast.makeText(this,
                        "Weight must be greater than 0",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            if(valuePerGram <= 0){

                Toast.makeText(this,
                        "Gold value must be greater than 0",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            // CHECK RADIO BUTTON
            int selectedId =
                    goldType.getCheckedRadioButtonId();

            if(selectedId == -1){

                Toast.makeText(this,
                        "Please select Gold Type",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            double uruf;

            String goldCategory;

            // KEEP GOLD
            if(selectedId == R.id.radio1){

                uruf = 85;

                goldCategory = "Keep Gold";
            }

            // WEAR GOLD
            else{

                uruf = 200;

                goldCategory = "Wear Gold";
            }

            // TOTAL GOLD VALUE
            double totalGoldValue =
                    weight * valuePerGram;

            // WEIGHT MINUS URUF
            double payableWeight =
                    weight - uruf;

            // IF NEGATIVE
            if(payableWeight < 0){

                payableWeight = 0;
            }

            // ZAKAT PAYABLE
            double zakatPayable =
                    payableWeight * valuePerGram;

            // TOTAL ZAKAT
            double totalZakat =
                    zakatPayable * 0.025;

            // INTENT
            Intent intent =
                    new Intent(MainActivity.this,
                            ResultActivity.class);

            intent.putExtra("weight",
                    weight);

            intent.putExtra("goldType",
                    goldCategory);

            intent.putExtra("goldValue",
                    valuePerGram);

            intent.putExtra("totalGoldValue",
                    totalGoldValue);

            intent.putExtra("zakatPayable",
                    zakatPayable);

            intent.putExtra("totalZakat",
                    totalZakat);

            startActivity(intent);

        }

        catch (NumberFormatException e){

            Toast.makeText(this,
                    "Invalid Input",
                    Toast.LENGTH_SHORT).show();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuShare) {

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Zakat Calculator App - download at ..."
            );

            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        }
        else if (id == R.id.menuAbout) {
            Intent intent = new Intent(MainActivity.this, aboutActivity.class);
            startActivity(intent);
            return true;


        }

        return super.onOptionsItemSelected(item);
    }

}