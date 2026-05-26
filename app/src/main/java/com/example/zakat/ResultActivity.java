// ResultActivity.java

package com.example.zakat;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    TextView totalGold, totalGoldValue, view1;
    TextView totalPayable, zakatPayable, view2;
    TextView totalZakat, totalZ, view3;

    Button btnReset;

    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_result);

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
        totalGold = findViewById(R.id.totalGold);
        totalGoldValue = findViewById(R.id.totalGoldValue);
        view1 = findViewById(R.id.view1);

        totalPayable = findViewById(R.id.totalPayable);
        zakatPayable = findViewById(R.id.zakatPayable);
        view2 = findViewById(R.id.view2);

        totalZakat = findViewById(R.id.totalZakat);
        totalZ = findViewById(R.id.totalZ);
        view3 = findViewById(R.id.view3);

        // BUTTON
        btnReset = findViewById(R.id.btnReset);

        // TOOLBAR
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setTitleTextColor(android.graphics.Color.WHITE);
        getSupportActionBar().setTitle("GZAKAT");

        // GET DATA
        double weight =
                getIntent().getDoubleExtra("weight", 0);

        String goldType =
                getIntent().getStringExtra("goldType");

        double goldValue =
                getIntent().getDoubleExtra("goldValue", 0);

        double totalGoldValueResult =
                getIntent().getDoubleExtra("totalGoldValue", 0);

        double zakatPayableResult =
                getIntent().getDoubleExtra("zakatPayable", 0);

        double totalZakatResult =
                getIntent().getDoubleExtra("totalZakat", 0);

        // OUTPUT 1
        totalGold.setText("Total Gold Value");

        totalGoldValue.setText(
                String.format("RM %.2f", totalGoldValueResult));

        view1.setText(
                weight + "g × RM " + goldValue);

    // OUTPUT 2
        totalPayable.setText("Zakat Payable");

        zakatPayable.setText(
                String.format("RM %.2f", zakatPayableResult));

        view2.setText(
                goldType);

    // OUTPUT 3
        totalZ.setText("Total Zakat");

        totalZakat.setText(
                String.format("RM %.2f", totalZakatResult));

        view3.setText(
                "2.5% × Zakat Payable");

        // RESET BUTTON
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent =
                        new Intent(ResultActivity.this,
                                MainActivity.class);

                startActivity(intent);

                finish();
            }
        });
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
            Intent intent = new Intent(ResultActivity.this, aboutActivity.class);
            startActivity(intent);
            return true;

        }

        return super.onOptionsItemSelected(item);
    }
}