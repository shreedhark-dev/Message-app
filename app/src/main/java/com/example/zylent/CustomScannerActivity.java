package com.example.zylent;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.journeyapps.barcodescanner.CaptureManager;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;

/**
 * A custom Activity for scanning QR codes, with a custom layout.
 * This gives us full control over the UI, like placing the prompt at the top.
 */
public class CustomScannerActivity extends AppCompatActivity implements DecoratedBarcodeView.TorchListener {

    private CaptureManager capture;
    private DecoratedBarcodeView barcodeScannerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Use our custom layout
        setContentView(R.layout.activity_custom_scanner);

        barcodeScannerView = findViewById(R.id.zxing_barcode_scanner);
        barcodeScannerView.setTorchListener(this);

        // Optional: Handle the back button in our custom layout
        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(v -> finish());

        // The CaptureManager class helps manage the camera lifecycle
        capture = new CaptureManager(this, barcodeScannerView);
        capture.initializeFromIntent(getIntent(), savedInstanceState);
        capture.decode(); // Start decoding
    }

    // --- Standard lifecycle methods required by the scanner ---

    @Override
    protected void onResume() {
        super.onResume();
        capture.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        capture.onPause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        capture.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        capture.onSaveInstanceState(outState);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        capture.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    // --- Torch Listener Methods (for flashlight control) ---

    @Override
    public void onTorchOn() {
        // Optional: Add logic if you want to show a "flashlight on" icon
    }

    @Override
    public void onTorchOff() {
        // Optional: Add logic if you want to show a "flashlight off" icon
    }
}
