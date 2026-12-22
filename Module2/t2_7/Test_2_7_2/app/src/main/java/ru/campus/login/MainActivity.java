package ru.campus.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {
    private EditText login;
    private EditText password;
    private TextView message;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        login = findViewById(R.id.login);
        password = findViewById(R.id.password);
        message = findViewById(R.id.message);
    }

    public void signIn(View view) {
        if (password.getText().toString().equals("1234")) {
            message.setText(R.string.correct);
        } else {
            message.setText(R.string.incorrect);
            password.setText("");
            Intent intent = new Intent(this, RegistrationActivity.class);
            intent.putExtra("login", login.getText().toString());
            startActivityForResult(intent, 1);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            String name = data.getStringExtra("login");
            login.setText(name);
            message.setText(getString(R.string.registered, name));
        }
    }
}
