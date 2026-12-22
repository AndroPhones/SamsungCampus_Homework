package ru.campus.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class RegistrationActivity extends Activity {
    private EditText login;
    private EditText password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        login = findViewById(R.id.login);
        password = findViewById(R.id.password);
        login.setText(getIntent().getStringExtra("login"));
    }

    public void register(View view) {
        String name = login.getText().toString().trim();
        if (name.isEmpty()) {
            login.setError(getString(R.string.enter_login));
            return;
        }
        if (password.getText().length() == 0) {
            password.setError(getString(R.string.enter_password));
            return;
        }

        Intent result = new Intent();
        result.putExtra("login", name);
        setResult(RESULT_OK, result);
        finish();
    }
}
