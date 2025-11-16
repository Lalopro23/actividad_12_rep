package com.lalo.act12;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private TextView statusText;
    private Button authenticateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);
        authenticateButton = findViewById(R.id.authenticateButton);

        if (BiometricHelper.isBiometricSupported(this)) {
            authenticateButton.setOnClickListener(v -> showBiometricPrompt());
        } else {
            authenticateButton.setEnabled(false);
            statusText.setText(R.string.biometric_not_supported);
        }
    }

    private void showBiometricPrompt() {
        BiometricHelper.showBiometricPrompt(this, new BiometricHelper.BiometricAuthListener() {
            @Override
            public void onBiometricAuthSuccess(BiometricPrompt.AuthenticationResult result) {
                runOnUiThread(() -> {
                    statusText.setText(R.string.auth_success);
                    statusText.setTextColor(ContextCompat.getColor(MainActivity.this, R.color.success_green));
                    Toast.makeText(MainActivity.this, getString(R.string.auth_success), Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onBiometricAuthError(int errorCode, @NonNull CharSequence errString) {
                runOnUiThread(() -> {
                    statusText.setText(getString(R.string.auth_error_message, errString));
                    statusText.setTextColor(ContextCompat.getColor(MainActivity.this, R.color.error_red));
                    Toast.makeText(MainActivity.this, getString(R.string.auth_error_message, errString), Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onBiometricAuthFailed() {
                runOnUiThread(() -> {
                    statusText.setText(R.string.auth_failed);
                    statusText.setTextColor(ContextCompat.getColor(MainActivity.this, R.color.error_red));
                    Toast.makeText(MainActivity.this, getString(R.string.auth_failed), Toast.LENGTH_SHORT).show();
                });
            }
        });
    }
}
