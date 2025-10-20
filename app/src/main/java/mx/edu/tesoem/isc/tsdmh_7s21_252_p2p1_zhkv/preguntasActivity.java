package mx.edu.tesoem.isc.tsdmh_7s21_252_p2p1_zhkv;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class preguntasActivity extends AppCompatActivity {
    RadioButton p2p1r1,p2p1r2,p2p1r12,p2p1r22,p2p1r32,p2p1r13,p2p1r23,p2p1r14,p2p1r24,p2p1r15,p2p1r25,p2p1r35,p2p1r16,p2p1r26,p2p1r17,p2p1r27;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preguntas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        p2p1r1 = findViewById(R.id.p2p1r1);
        p2p1r2 = findViewById(R.id.p2p1r2);
        p2p1r12 = findViewById(R.id.p2p1r12);
        p2p1r22 = findViewById(R.id.p2p1r22);
        p2p1r32 = findViewById(R.id.p2p1r32);
        p2p1r13 = findViewById(R.id.p2p1r13);
        p2p1r23 = findViewById(R.id.p2p1r23);
        p2p1r14 = findViewById(R.id.p2p1r14);
        p2p1r24 = findViewById(R.id.p2p1r24);
        p2p1r15 = findViewById(R.id.p2p1r15);
        p2p1r25 = findViewById(R.id.p2p1r25);
        p2p1r35 = findViewById(R.id.p2p1r35);
        p2p1r16 = findViewById(R.id.p2p1r16);
        p2p1r26 = findViewById(R.id.p2p1r26);
        p2p1r17 = findViewById(R.id.p2p1r17);
        p2p1r27 = findViewById(R.id.p2p1r27);

        p2p1r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r1.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: a)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r2.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: b)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r12.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: a)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r22.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r22.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: b)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r32.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r32.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: c)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r13.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r13.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: a)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r23.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: b)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r14.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r14.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: a)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r24.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r24.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: b)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r15.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r15.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: a)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r25.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r25.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: b)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r35.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r35.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: c)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r16.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r16.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: a)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r26.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r26.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: b)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r17.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r17.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: a)", Toast.LENGTH_SHORT).show();
            }
        });
        p2p1r27.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2p1r27.isChecked())
                    Toast.makeText(preguntasActivity.this, " selecciono: b)", Toast.LENGTH_SHORT).show();
            }
        });



    }

}