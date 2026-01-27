package com.nikhilmaru.carebuddy;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etName, etAge, etGender, etContact;
    private Button btnSave;
    private UserManager userManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        userManager = new UserManager(this);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etGender = findViewById(R.id.etGender);
        etContact = findViewById(R.id.etContact);
        btnSave = findViewById(R.id.btnSaveProfile);

        // Load existing data
        etName.setText(userManager.getName());
        etAge.setText(userManager.getAge().equals("N/A") ? "" : userManager.getAge());
        etGender.setText(userManager.getGender().equals("N/A") ? "" : userManager.getGender());
        etContact.setText(userManager.getContact().equals("N/A") ? "" : userManager.getContact());

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString();
                String age = etAge.getText().toString();
                String gender = etGender.getText().toString();
                String contact = etContact.getText().toString();

                if (name.isEmpty() || age.isEmpty()) {
                    Toast.makeText(EditProfileActivity.this, "Please fill required fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                userManager.saveUser(name, age, gender, contact);
                Toast.makeText(EditProfileActivity.this, "Profile Updated", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
