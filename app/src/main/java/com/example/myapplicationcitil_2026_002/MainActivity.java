package com.example.myapplicationcitil_2026_002;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtId, txtName, txtEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtId = findViewById(R.id.txtId);
        txtName = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);

    }

    public void cmdLeer_onClick(View v)
    {
        try {
            int id = Integer.parseInt( txtId.getText().toString() );
            User user = ApiCliente.getUser( id );
            if (user != null)
            {
                txtName.setText( user.name );
                txtEmail.setText( user.email );
            }
        } catch (Exception e)
        {
            Toast.makeText(this, "ERROR: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void cmdCrear_onClick(View v)
    {
        try {
            User porCrear = new User();
            porCrear.id = 0;
            porCrear.name = txtName.getText().toString();
            porCrear.email = txtEmail.getText().toString();
            User creado = ApiCliente.createUser(porCrear);
            if(creado!=null)
                Toast.makeText(this, "registro creado ok", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(this, "registro NO creado", Toast.LENGTH_LONG).show();
        } catch (Exception e)
        {
            Toast.makeText(this, "ERROR: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void cmdActualizar_onClick(View v)
    {
        try {
            User porActualizar = new User();
            porActualizar.id = Integer.parseInt( txtId.getText().toString() );
            porActualizar.name = txtName.getText().toString();
            porActualizar.email = txtEmail.getText().toString();
            User actualizado = ApiCliente.updateUser(porActualizar.id, porActualizar);
            if( actualizado != null)
                Toast.makeText(this, "Datos actualizados", Toast.LENGTH_LONG).show();
            else
                Toast.makeText(this, "Datos NO actualizados", Toast.LENGTH_LONG).show();
        } catch (Exception e)
        {
            Toast.makeText(this, "ERROR: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void cmdBorrar_onClick(View v)
    {
        try {
            int id = Integer.parseInt( txtId.getText().toString() );
            ApiCliente.deleteUser(id);
            txtId.setText("");
            txtName.setText("");
            txtEmail.setText("");
        } catch (Exception e){
            Toast.makeText(this, "ERROR: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}