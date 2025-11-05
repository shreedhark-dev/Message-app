package com.example.zylent;

import android.content.Context;import android.content.Intent;
import android.graphics.Bitmap;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.format.Formatter;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

import java.io.IOException;

// Notice the class is now much larger
public class TransferAccountActivity extends AppCompatActivity {

    private static final String TAG = "TransferActivity";
    private static final int SERVER_PORT = 8080; // The port our server will run on

    private Button buttonTransferFrom;
    private Button buttonTransferTo;

    // --- ✅ NEW: Server instance ---
    private TransferServer server;

    private final ActivityResultLauncher<ScanOptions> barcodeLauncher = registerForActivityResult(new ScanContract(),
            result -> {
                if(result.getContents() == null) {
                    Toast.makeText(this, "Scan cancelled", Toast.LENGTH_LONG).show();
                } else {
                    String scannedData = result.getContents();
                    Toast.makeText(this, "Scanned: " + scannedData, Toast.LENGTH_LONG).show();
                    // TODO: The "old phone" would now connect to this address.
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transfer_account);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Transfer Account");
        }

        buttonTransferFrom = findViewById(R.id.button_transfer_from);
        buttonTransferTo = findViewById(R.id.button_transfer_to);

        buttonTransferFrom.setOnClickListener(v -> {
            // This is the "Old Phone" action
            ScanOptions options = new ScanOptions();
            options.setBeepEnabled(true);
            options.setCaptureActivity(CustomScannerActivity.class); // Use our custom scanner
            barcodeLauncher.launch(options);
        });

        buttonTransferTo.setOnClickListener(v -> {
            // This is the "New Phone" action
            startServerAndShowQrCode();
        });
    }

    // --- ✅ NEW: Method to start the server and generate the QR code ---
    private void startServerAndShowQrCode() {
        // First, get the device's IP address on the local network
        String ipAddress = getWifiIpAddress(this);

        if (ipAddress == null) {
            Toast.makeText(this, "Please connect to a Wi-Fi network", Toast.LENGTH_LONG).show();
            Log.e(TAG, "Device is not connected to Wi-Fi.");
            return;
        }

        // Start the server if it's not already running
        try {
            if (server == null) {
                server = new TransferServer(SERVER_PORT);
            }
        } catch (IOException e) {
            Log.e(TAG, "Failed to start server", e);
            Toast.makeText(this, "Failed to start transfer service", Toast.LENGTH_SHORT).show();
            return;
        }

        // Now, generate the connection info string with the REAL IP address
        // Format: zylent-transfer-v1://<IP_ADDRESS>:<PORT>/<SECRET_KEY>
        String myConnectionInfo = "zylent-transfer-v1://" + ipAddress + ":" + SERVER_PORT + "/A_VERY_SECRET_KEY";
        Log.d(TAG, "Generated QR Code Data: " + myConnectionInfo);

        try {
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitmap = barcodeEncoder.encodeBitmap(myConnectionInfo, BarcodeFormat.QR_CODE, 600, 600);

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Scan this on your old device");
            ImageView imageView = new ImageView(this);
            imageView.setImageBitmap(bitmap);
            builder.setView(imageView);
            builder.setPositiveButton("Done", (dialog, which) -> {
                // When the dialog is closed, we can stop the server.
                stopServer();
                dialog.dismiss();
            });
            // Stop server if dialog is cancelled
            builder.setOnCancelListener(dialog -> stopServer());
            builder.show();

        } catch (WriterException e) {
            Log.e(TAG, "Failed to generate QR code", e);
            Toast.makeText(this, "Could not generate QR code", Toast.LENGTH_SHORT).show();
        }
    }

    // --- ✅ NEW: Utility method to get the local Wi-Fi IP address ---
    private static String getWifiIpAddress(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(WIFI_SERVICE);
        if (wifiManager != null && wifiManager.isWifiEnabled()) {
            // The Formatter class is a handy utility for converting the integer IP to a string
            return Formatter.formatIpAddress(wifiManager.getConnectionInfo().getIpAddress());
        }
        return null;
    }

    // --- ✅ NEW: Method to stop the server ---
    private void stopServer() {
        if (server != null) {
            server.stop();
            server = null;
            Log.d(TAG, "Transfer server stopped.");
        }
    }

    // --- ✅ NEW: Ensure the server is stopped when the activity is destroyed ---
    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopServer();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
