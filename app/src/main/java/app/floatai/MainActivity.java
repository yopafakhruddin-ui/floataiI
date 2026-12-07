package app.floatai;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Menggunakan layout interaktif yang lengkap
        setContentView(createCustomLayout());
    }

    private View createCustomLayout() {
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        android.widget.TextView title = new android.widget.TextView(this);
        title.setText("FloatAI Control Center");
        title.setTextSize(22);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        title.setPadding(0, 0, 0, 20);
        layout.addView(title);

        // Tombol Pengaturan Aksesibilitas
        Button btnAccessibility = new Button(this);
        btnAccessibility.setText("Buka Pengaturan Aksesibilitas");
        btnAccessibility.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(intent);
        });
        layout.addView(btnAccessibility);

        // Tombol Mulai Layanan Floating
        Button btnStartService = new Button(this);
        btnStartService.setText("Aktifkan Floating Agent");
        btnStartService.setOnClickListener(v -> {
            Intent serviceIntent = new Intent(this, FloatService.class);
            startService(serviceIntent);
            Toast.makeText(this, "FloatAI Service Diaktifkan", Toast.LENGTH_SHORT).show();
        });
        layout.addView(btnStartService);

        return layout;
    }
}
