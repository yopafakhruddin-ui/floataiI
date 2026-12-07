package app.floatai;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("FloatAI Control Center");
        title.setTextSize(22);
        title.setPadding(0, 0, 0, 20);
        layout.addView(title);

        Button btnAccessibility = new Button(this);
        btnAccessibility.setText("Buka Pengaturan Aksesibilitas");
        btnAccessibility.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(intent);
        });
        layout.addView(btnAccessibility);

        Button btnStartService = new Button(this);
        btnStartService.setText("Aktifkan Floating Agent");
        btnStartService.setOnClickListener(v -> {
            Toast.makeText(this, "Fitur Floating Service", Toast.LENGTH_SHORT).show();
        });
        layout.addView(btnStartService);

        setContentView(layout);
    }
}
